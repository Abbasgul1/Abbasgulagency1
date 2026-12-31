package agency.voice.agency

/**
 * Local domain model for a prospect in the Abbasgulagency pipeline.
 * This is not a CRM integration and contains no real prospect data.
 */
enum class ProspectStage {
    RESEARCH,
    NEEDS_VERIFICATION,
    VERIFIED,
    QUALIFIED,
    CONTACT_ELIGIBLE,
    CONTACTED,
    INTERESTED,
    DEMO_PREPARED,
    PROPOSAL_SENT,
    ACCEPTED,
    INVOICED,
    PAYMENT_CONFIRMED,
    DELIVERY,
    COMPLETED,
    SUPPRESSED,
    DISQUALIFIED
}

enum class ContactChannel {
    INBOUND_ENQUIRY,
    WEBSITE_CONTACT_FORM,
    BUSINESS_EMAIL,
    TELEPHONE,
    OTHER
}

data class ProspectRecord(
    val id: String,
    val businessName: String,
    val countryCode: String,
    val websiteUrl: String?,
    val publicContactChannel: ContactChannel?,
    val identityVerified: Boolean,
    val operatingStatusVerified: Boolean,
    val websiteNeedEvidence: String?,
    val contactPermissionOrLawfulBasisDocumented: Boolean,
    val destinationRulesChecked: Boolean,
    val doNotContactChecked: Boolean,
    val optedOut: Boolean,
    val stage: ProspectStage,
    val paymentReference: String? = null
)

sealed class PipelineDecision {
    data class Allowed(val nextStage: ProspectStage) : PipelineDecision()
    data class Blocked(val reasons: List<String>) : PipelineDecision()
}

object ProspectPipelinePolicy {
    fun evaluate(record: ProspectRecord, requested: ProspectStage): PipelineDecision {
        val reasons = mutableListOf<String>()

        if (record.id.isBlank()) reasons += "Prospect ID is missing."
        if (record.businessName.isBlank()) reasons += "Business name is missing."

        if (requested != ProspectStage.RESEARCH &&
            requested != ProspectStage.NEEDS_VERIFICATION &&
            requested != ProspectStage.SUPPRESSED &&
            requested != ProspectStage.DISQUALIFIED
        ) {
            if (!record.identityVerified) reasons += "Business identity is not verified."
            if (!record.operatingStatusVerified) reasons += "Operating status is not verified."
        }

        if (requested in setOf(
                ProspectStage.QUALIFIED,
                ProspectStage.CONTACT_ELIGIBLE,
                ProspectStage.CONTACTED,
                ProspectStage.INTERESTED,
                ProspectStage.DEMO_PREPARED,
                ProspectStage.PROPOSAL_SENT,
                ProspectStage.ACCEPTED,
                ProspectStage.INVOICED,
                ProspectStage.PAYMENT_CONFIRMED,
                ProspectStage.DELIVERY,
                ProspectStage.COMPLETED
            ) && record.websiteNeedEvidence.isNullOrBlank()
        ) reasons += "Evidence of website need is missing."

        if (requested in setOf(
                ProspectStage.CONTACT_ELIGIBLE,
                ProspectStage.CONTACTED,
                ProspectStage.INTERESTED,
                ProspectStage.DEMO_PREPARED,
                ProspectStage.PROPOSAL_SENT,
                ProspectStage.ACCEPTED,
                ProspectStage.INVOICED,
                ProspectStage.PAYMENT_CONFIRMED,
                ProspectStage.DELIVERY,
                ProspectStage.COMPLETED
            )
        ) {
            if (record.optedOut) reasons += "Prospect has opted out."
            if (!record.contactPermissionOrLawfulBasisDocumented) {
                reasons += "No documented permission or lawful basis for this contact."
            }
            if (!record.destinationRulesChecked) {
                reasons += "Destination-country contact rules have not been checked."
            }
            if (!record.doNotContactChecked) {
                reasons += "Do-not-contact screening has not passed."
            }
            if (record.publicContactChannel == null) {
                reasons += "No verified contact channel is recorded."
            }
        }

        if (requested == ProspectStage.PAYMENT_CONFIRMED &&
            record.paymentReference.isNullOrBlank()
        ) reasons += "Payment confirmation reference is missing."

        if (requested == ProspectStage.SUPPRESSED && !record.optedOut) {
            reasons += "Suppression requires an explicit opt-out or verified suppression reason."
        }

        return if (reasons.isEmpty()) {
            PipelineDecision.Allowed(requested)
        } else {
            PipelineDecision.Blocked(reasons)
        }
    }
}
