package agency.voice

import agency.voice.agency.AgencyLeadDatabase
import agency.voice.agency.AgencyPipelineReporter
import agency.voice.agency.ContactChannel
import agency.voice.agency.ProspectRecord
import agency.voice.agency.ProspectStage
import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import java.util.UUID

/**
 * First local lead dashboard. It records manually entered prospects only.
 * It does not scrape websites, send messages, place calls or process payments.
 */
class MainActivity : Activity() {
    private lateinit var database: AgencyLeadDatabase
    private lateinit var summary: TextView
    private lateinit var leads: TextView
    private lateinit var businessName: EditText
    private lateinit var countryCode: EditText
    private lateinit var website: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        database = AgencyLeadDatabase(applicationContext)
        buildScreen()
        refresh()
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 28, 32, 28)
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        scroll.addView(content)

        content.addView(TextView(this).apply {
            text = "Abbasgulagency"
            textSize = 26f
            setTypeface(null, Typeface.BOLD)
        })
        content.addView(TextView(this).apply {
            text = "Local lead manager • €0 build"
            textSize = 14f
        })

        summary = TextView(this).apply {
            textSize = 16f
            setPadding(0, 24, 0, 24)
        }
        content.addView(summary)

        content.addView(TextView(this).apply {
            text = "Add a prospect manually"
            textSize = 19f
            setTypeface(null, Typeface.BOLD)
        })
        businessName = field("Business name")
        countryCode = field("Country code (e.g. IT, GB, US)")
        website = field("Website URL (optional)")
        content.addView(businessName)
        content.addView(countryCode)
        content.addView(website)

        content.addView(Button(this).apply {
            text = "Save prospect"
            setOnClickListener { saveProspect() }
        })

        content.addView(TextView(this).apply {
            text = "Saved prospects"
            textSize = 19f
            setTypeface(null, Typeface.BOLD)
            setPadding(0, 28, 0, 8)
        })
        leads = TextView(this).apply {
            textSize = 15f
            setPadding(0, 8, 0, 8)
        }
        content.addView(leads)

        root.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        ))
        setContentView(root)
    }

    private fun field(hintText: String) = EditText(this).apply {
        hint = hintText
        textSize = 16f
        isSingleLine = true
    }

    private fun saveProspect() {
        val name = businessName.text.toString().trim()
        val country = countryCode.text.toString().trim().uppercase()
        val url = website.text.toString().trim().ifBlank { null }
        if (name.isBlank() || country.isBlank()) {
            Toast.makeText(this, "Enter business name and country code.", Toast.LENGTH_SHORT).show()
            return
        }

        val record = ProspectRecord(
            id = UUID.randomUUID().toString(),
            businessName = name,
            countryCode = country,
            websiteUrl = url,
            publicContactChannel = null,
            identityVerified = false,
            operatingStatusVerified = false,
            websiteNeedEvidence = null,
            contactPermissionOrLawfulBasisDocumented = false,
            destinationRulesChecked = false,
            doNotContactChecked = false,
            optedOut = false,
            stage = ProspectStage.RESEARCH
        )
        database.saveProspect(record)
        businessName.text.clear()
        countryCode.text.clear()
        website.text.clear()
        Toast.makeText(this, "Prospect saved on this phone.", Toast.LENGTH_SHORT).show()
        refresh()
    }

    private fun refresh() {
        val counts = AgencyPipelineReporter(database).snapshot()
        summary.text = buildString {
            append("Paying clients: ")
            append(counts.confirmedPayingClients)
            append(" / 50\n")
            append("Remaining: ")
            append(counts.remainingTo50PayingClients)
            append("\nProspects saved: ")
            append(counts.totalProspects)
            append("\nVerified businesses: ")
            append(counts.verified)
            append("\nSuppressed: ")
            append(counts.suppressed)
        }

        val stages = ProspectStage.entries
            .filter { it !in setOf(ProspectStage.SUPPRESSED, ProspectStage.DISQUALIFIED) }
        val rows = stages.flatMap { database.listByStage(it, 100) }
        leads.text = if (rows.isEmpty()) {
            "No prospects saved yet. Add a business above to begin."
        } else {
            rows.joinToString("\n\n") { record ->
                "• ${record.businessName} (${record.countryCode})\n" +
                    "Stage: ${record.stage.name}\n" +
                    "Website: ${record.websiteUrl ?: "Not recorded"}"
            }
        }
    }

    override fun onDestroy() {
        database.close()
        super.onDestroy()
    }
}
