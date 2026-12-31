package agency.voice.agency

import android.database.sqlite.SQLiteDatabase

data class AgencyPipelineCounts(
    val totalProspects: Int,
    val verified: Int,
    val qualified: Int,
    val contactEligible: Int,
    val contacted: Int,
    val interested: Int,
    val proposalsSent: Int,
    val invoicesIssued: Int,
    val confirmedPayingClients: Int,
    val suppressed: Int,
    val completed: Int,
    val remainingTo50PayingClients: Int
)

/**
 * Evidence-conscious reporting. Paying-client count is based only on records
 * at PAYMENT_CONFIRMED or later with a nonblank payment reference.
 */
class AgencyPipelineReporter(private val database: AgencyLeadDatabase) {

    fun snapshot(): AgencyPipelineCounts {
        val db = database.readableDatabase
        fun count(where: String, args: Array<String> = emptyArray()): Int =
            db.rawQuery("SELECT COUNT(*) FROM prospects WHERE $where", args).use { cursor ->
                if (cursor.moveToFirst()) cursor.getInt(0) else 0
            }

        val paid = count(
            "payment_reference IS NOT NULL AND TRIM(payment_reference) != '' " +
                "AND stage IN (?, ?, ?)",
            arrayOf(
                ProspectStage.PAYMENT_CONFIRMED.name,
                ProspectStage.DELIVERY.name,
                ProspectStage.COMPLETED.name
            )
        )

        return AgencyPipelineCounts(
            totalProspects = count("1 = 1"),
            verified = count("identity_verified = 1 AND operating_status_verified = 1"),
            qualified = count("stage IN (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", arrayOf(
                ProspectStage.QUALIFIED.name,
                ProspectStage.CONTACT_ELIGIBLE.name,
                ProspectStage.CONTACTED.name,
                ProspectStage.INTERESTED.name,
                ProspectStage.DEMO_PREPARED.name,
                ProspectStage.PROPOSAL_SENT.name,
                ProspectStage.ACCEPTED.name,
                ProspectStage.INVOICED.name,
                ProspectStage.PAYMENT_CONFIRMED.name,
                ProspectStage.DELIVERY.name
            )),
            contactEligible = count("stage = ?", arrayOf(ProspectStage.CONTACT_ELIGIBLE.name)),
            contacted = count("stage IN (?, ?, ?, ?, ?, ?, ?, ?)", arrayOf(
                ProspectStage.CONTACTED.name,
                ProspectStage.INTERESTED.name,
                ProspectStage.DEMO_PREPARED.name,
                ProspectStage.PROPOSAL_SENT.name,
                ProspectStage.ACCEPTED.name,
                ProspectStage.INVOICED.name,
                ProspectStage.PAYMENT_CONFIRMED.name,
                ProspectStage.DELIVERY.name
            )),
            interested = count("stage IN (?, ?, ?, ?, ?, ?, ?)", arrayOf(
                ProspectStage.INTERESTED.name,
                ProspectStage.DEMO_PREPARED.name,
                ProspectStage.PROPOSAL_SENT.name,
                ProspectStage.ACCEPTED.name,
                ProspectStage.INVOICED.name,
                ProspectStage.PAYMENT_CONFIRMED.name,
                ProspectStage.DELIVERY.name
            )),
            proposalsSent = count("stage IN (?, ?, ?, ?, ?, ?)", arrayOf(
                ProspectStage.PROPOSAL_SENT.name,
                ProspectStage.ACCEPTED.name,
                ProspectStage.INVOICED.name,
                ProspectStage.PAYMENT_CONFIRMED.name,
                ProspectStage.DELIVERY.name,
                ProspectStage.COMPLETED.name
            )),
            invoicesIssued = count("stage IN (?, ?, ?, ?, ?)", arrayOf(
                ProspectStage.INVOICED.name,
                ProspectStage.PAYMENT_CONFIRMED.name,
                ProspectStage.DELIVERY.name,
                ProspectStage.COMPLETED.name,
                ProspectStage.ACCEPTED.name
            )),
            confirmedPayingClients = paid,
            suppressed = count("opted_out = 1"),
            completed = count("stage = ?", arrayOf(ProspectStage.COMPLETED.name)),
            remainingTo50PayingClients = (50 - paid).coerceAtLeast(0)
        )
    }
}
