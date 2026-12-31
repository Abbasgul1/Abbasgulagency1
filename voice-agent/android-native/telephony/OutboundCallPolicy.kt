package agency.voice.telephony

/**
 * Local-only outbound call authorisation model.
 * This is a policy gate for a future telephony adapter, not a dialler.
 * It cannot place calls and deliberately has no phone/network dependency.
 */
data class OutboundCallRequest(
    val recipientNumber: String,
    val recipientCountryCode: String,
    val recipientType: RecipientType,
    val businessIdentityVerified: Boolean,
    val purpose: String,
    val lawfulBasisDocumented: Boolean,
    val countryRulesChecked: Boolean,
    val doNotCallChecksPassed: Boolean,
    val internalSuppressionChecked: Boolean,
    val localCallingTimePermitted: Boolean,
    val automatedCallDisclosurePrepared: Boolean,
    val explicitHumanApproval: Boolean
)

enum class RecipientType {
    BUSINESS_ENTITY,
    SOLE_TRADER,
    CONSUMER,
    UNKNOWN
}

sealed class CallDecision {
    data class Denied(val reasons: List<String>) : CallDecision()
    data class ApprovedForManualReview(val summary: String) : CallDecision()
}

object OutboundCallPolicy {
    fun evaluate(request: OutboundCallRequest): CallDecision {
        val reasons = mutableListOf<String>()

        if (request.recipientNumber.isBlank()) reasons += "Recipient number is missing."
        if (request.recipientCountryCode.isBlank()) reasons += "Recipient country is unknown."
        if (request.recipientType == RecipientType.UNKNOWN) reasons += "Recipient type is unknown."
        if (!request.businessIdentityVerified) reasons += "Recipient/business identity is not verified."
        if (request.purpose.isBlank()) reasons += "Call purpose is missing."
        if (!request.lawfulBasisDocumented) reasons += "No documented lawful basis or required consent."
        if (!request.countryRulesChecked) reasons += "Destination-country calling rules have not been checked."
        if (!request.doNotCallChecksPassed) reasons += "Do-not-call checks have not passed."
        if (!request.internalSuppressionChecked) reasons += "Internal opt-out/suppression check has not passed."
        if (!request.localCallingTimePermitted) reasons += "Recipient local calling time is not permitted."
        if (!request.automatedCallDisclosurePrepared) reasons += "Automated-agent disclosure is not prepared."
        if (!request.explicitHumanApproval) reasons += "No explicit human approval for this call."

        if (reasons.isNotEmpty()) return CallDecision.Denied(reasons)

        return CallDecision.ApprovedForManualReview(
            "All supplied policy fields passed. A human must still review the recipient and call details; this decision does not initiate a call."
        )
    }
}
