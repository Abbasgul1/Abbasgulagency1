package agency.voice.agency

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * On-device SQLite storage for agency prospects.
 *
 * Stores only business pipeline fields. Do not store call recordings, raw
 * transcripts, passwords, payment-card data or unnecessary personal data here.
 * This class is not yet wired into the voice service or UI.
 */
class AgencyLeadDatabase(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE prospects (
                id TEXT PRIMARY KEY NOT NULL,
                business_name TEXT NOT NULL,
                country_code TEXT NOT NULL,
                website_url TEXT,
                contact_channel TEXT,
                identity_verified INTEGER NOT NULL DEFAULT 0,
                operating_status_verified INTEGER NOT NULL DEFAULT 0,
                website_need_evidence TEXT,
                contact_permission_documented INTEGER NOT NULL DEFAULT 0,
                destination_rules_checked INTEGER NOT NULL DEFAULT 0,
                do_not_contact_checked INTEGER NOT NULL DEFAULT 0,
                opted_out INTEGER NOT NULL DEFAULT 0,
                stage TEXT NOT NULL,
                payment_reference TEXT,
                created_at INTEGER NOT NULL,
                updated_at INTEGER NOT NULL
            )
            """.trimIndent()
        )
        db.execSQL("CREATE INDEX idx_prospects_stage ON prospects(stage)")
        db.execSQL("CREATE INDEX idx_prospects_country ON prospects(country_code)")
        db.execSQL(
            """
            CREATE TABLE contact_suppressions (
                business_key TEXT PRIMARY KEY NOT NULL,
                reason TEXT NOT NULL,
                created_at INTEGER NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // No destructive migrations. Add explicit versioned migrations here.
        if (oldVersion < 2) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS contact_suppressions (
                    business_key TEXT PRIMARY KEY NOT NULL,
                    reason TEXT NOT NULL,
                    created_at INTEGER NOT NULL
                )
                """.trimIndent()
            )
        }
    }

    @Synchronized
    fun saveProspect(record: ProspectRecord, nowMillis: Long = System.currentTimeMillis()) {
        require(record.id.isNotBlank())
        require(record.businessName.isNotBlank())
        require(record.countryCode.isNotBlank())

        val values = ContentValues().apply {
            put("id", record.id)
            put("business_name", record.businessName)
            put("country_code", record.countryCode)
            put("website_url", record.websiteUrl)
            put("contact_channel", record.publicContactChannel?.name)
            put("identity_verified", record.identityVerified.toInt())
            put("operating_status_verified", record.operatingStatusVerified.toInt())
            put("website_need_evidence", record.websiteNeedEvidence)
            put("contact_permission_documented", record.contactPermissionOrLawfulBasisDocumented.toInt())
            put("destination_rules_checked", record.destinationRulesChecked.toInt())
            put("do_not_contact_checked", record.doNotContactChecked.toInt())
            put("opted_out", record.optedOut.toInt())
            put("stage", record.stage.name)
            put("payment_reference", record.paymentReference)
            put("created_at", nowMillis)
            put("updated_at", nowMillis)
        }

        val existing = readableDatabase.query(
            "prospects", arrayOf("id"), "id = ?", arrayOf(record.id),
            null, null, null, "1"
        ).use { it.moveToFirst() }

        if (existing) {
            values.remove("created_at")
            writableDatabase.update(
                "prospects",
                values,
                "id = ?",
                arrayOf(record.id)
            )
        } else {
            writableDatabase.insertOrThrow("prospects", null, values)
        }

        if (record.optedOut) {
            suppressBusiness(record.id, "Explicit opt-out", nowMillis)
        }
    }

    @Synchronized
    fun getProspect(id: String): ProspectRecord? =
        readableDatabase.query(
            "prospects",
            null,
            "id = ?",
            arrayOf(id),
            null,
            null,
            null,
            "1"
        ).use { cursor ->
            if (cursor.moveToFirst()) cursor.toProspect() else null
        }

    @Synchronized
    fun listByStage(stage: ProspectStage, limit: Int = 100): List<ProspectRecord> {
        val safeLimit = limit.coerceIn(1, 500)
        val results = mutableListOf<ProspectRecord>()
        readableDatabase.query(
            "prospects",
            null,
            "stage = ?",
            arrayOf(stage.name),
            null,
            null,
            "updated_at DESC",
            safeLimit.toString()
        ).use { cursor ->
            while (cursor.moveToNext()) results += cursor.toProspect()
        }
        return results
    }

    @Synchronized
    fun suppressBusiness(businessKey: String, reason: String, nowMillis: Long = System.currentTimeMillis()) {
        require(businessKey.isNotBlank())
        require(reason.isNotBlank())
        val values = ContentValues().apply {
            put("business_key", businessKey)
            put("reason", reason)
            put("created_at", nowMillis)
        }
        writableDatabase.insertWithOnConflict(
            "contact_suppressions",
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
        writableDatabase.update(
            "prospects",
            ContentValues().apply {
                put("opted_out", 1)
                put("stage", ProspectStage.SUPPRESSED.name)
                put("updated_at", nowMillis)
            },
            "id = ?",
            arrayOf(businessKey)
        )
    }

    @Synchronized
    fun isSuppressed(businessKey: String): Boolean =
        readableDatabase.query(
            "contact_suppressions",
            arrayOf("business_key"),
            "business_key = ?",
            arrayOf(businessKey),
            null,
            null,
            null,
            "1"
        ).use { it.moveToFirst() }

    private fun Cursor.toProspect(): ProspectRecord {
        val channel = getString(getColumnIndexOrThrow("contact_channel"))
        return ProspectRecord(
            id = getString(getColumnIndexOrThrow("id")),
            businessName = getString(getColumnIndexOrThrow("business_name")),
            countryCode = getString(getColumnIndexOrThrow("country_code")),
            websiteUrl = getNullableString("website_url"),
            publicContactChannel = channel?.let { ContactChannel.valueOf(it) },
            identityVerified = getInt(getColumnIndexOrThrow("identity_verified")) == 1,
            operatingStatusVerified = getInt(getColumnIndexOrThrow("operating_status_verified")) == 1,
            websiteNeedEvidence = getNullableString("website_need_evidence"),
            contactPermissionOrLawfulBasisDocumented =
                getInt(getColumnIndexOrThrow("contact_permission_documented")) == 1,
            destinationRulesChecked = getInt(getColumnIndexOrThrow("destination_rules_checked")) == 1,
            doNotContactChecked = getInt(getColumnIndexOrThrow("do_not_contact_checked")) == 1,
            optedOut = getInt(getColumnIndexOrThrow("opted_out")) == 1,
            stage = ProspectStage.valueOf(getString(getColumnIndexOrThrow("stage"))),
            paymentReference = getNullableString("payment_reference")
        )
    }

    private fun Cursor.getNullableString(column: String): String? =
        getString(getColumnIndexOrThrow(column))

    private fun Boolean.toInt(): Int = if (this) 1 else 0

    companion object {
        private const val DATABASE_NAME = "abbasgulagency_leads.db"
        private const val DATABASE_VERSION = 2
    }
}
