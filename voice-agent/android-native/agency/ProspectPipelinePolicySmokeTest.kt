package agency.voice.agency

fun runProspectPipelinePolicySmokeTests() {
    val eligible = ProspectRecord(
        id = "demo-001",
        businessName = "Example Bakery",
        countryCode = "IT",
        websiteUrl = null,
        publicContactChannel = ContactChannel.INBOUND_ENQUIRY,
        identityVerified = true,
        operatingStatusVerified = true,
        websiteNeedEvidence = "No official website found in the verified business profile.",
        contactPermissionOrLawfulBasisDocumented = true,
        destinationRulesChecked = true,
        doNotContactChecked = true,
        optedOut = false,
        stage = ProspectStage.QUALIFIED
    )

    check(
        ProspectPipelinePolicy.evaluate(eligible, ProspectStage.CONTACT_ELIGIBLE)
            is PipelineDecision.Allowed
    )

    val missingPermission = eligible.copy(
        contactPermissionOrLawfulBasisDocumented = false
    )
    val blocked = ProspectPipelinePolicy.evaluate(
        missingPermission,
        ProspectStage.CONTACT_ELIGIBLE
    )
    check(blocked is PipelineDecision.Blocked)

    val optedOut = eligible.copy(optedOut = true)
    val optedOutDecision = ProspectPipelinePolicy.evaluate(
        optedOut,
        ProspectStage.CONTACT_ELIGIBLE
    )
    check(optedOutDecision is PipelineDecision.Blocked)

    val noPaymentProof = eligible.copy()
    val paymentDecision = ProspectPipelinePolicy.evaluate(
        noPaymentProof,
        ProspectStage.PAYMENT_CONFIRMED
    )
    check(paymentDecision is PipelineDecision.Blocked)

    val paid = eligible.copy(paymentReference = "verified-payment-reference")
    check(
        ProspectPipelinePolicy.evaluate(paid, ProspectStage.PAYMENT_CONFIRMED)
            is PipelineDecision.Allowed
    )

    println("PASS: prospect pipeline policy smoke tests")
}
