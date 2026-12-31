package agency.voice

/**
 * Dependency-free smoke tests. Run from a Kotlin/JVM test harness by invoking
 * main(), or copy into the Android module's local test source set.
 */
fun runVoiceSessionReducerSmokeTest() {
    var session = VoiceSessionSnapshot()

    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.USER_STARTED)
    check(session.state == VoiceSessionState.LISTENING)
    check(session.shouldCaptureMicrophone)

    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.USER_TURN_FINISHED)
    check(session.state == VoiceSessionState.THINKING)
    check(!session.shouldCaptureMicrophone)

    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.RESPONSE_READY)
    check(session.state == VoiceSessionState.SPEAKING)
    check(session.shouldPlayAssistantAudio)
    check(session.shouldCaptureMicrophone) // barge-in monitoring remains available

    session = VoiceSessionReducer.reduce(
        session,
        VoiceSessionEvent.USER_SPOKE_DURING_PLAYBACK
    )
    check(session.state == VoiceSessionState.INTERRUPTED)
    check(!session.shouldPlayAssistantAudio)

    session = VoiceSessionReducer.reduce(
        session,
        VoiceSessionEvent.INTERRUPTED_TURN_FINISHED
    )
    check(session.state == VoiceSessionState.THINKING)

    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.RESPONSE_READY)
    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.PLAYBACK_FINISHED)
    check(session.state == VoiceSessionState.LISTENING)
    check(session.sessionActive)

    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.USER_STOPPED)
    check(session.state == VoiceSessionState.IDLE)
    check(!session.sessionActive)
    check(!session.shouldCaptureMicrophone)

    // A failure must stop capture; it must never silently resume.
    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.USER_STARTED)
    session = VoiceSessionReducer.reduce(
        session,
        VoiceSessionEvent.FAILURE,
        "microphone unavailable"
    )
    check(session.state == VoiceSessionState.ERROR)
    check(!session.sessionActive)
    check(!session.shouldCaptureMicrophone)
    check(session.lastError == "microphone unavailable")

    session = VoiceSessionReducer.reduce(session, VoiceSessionEvent.RECOVER)
    check(session.state == VoiceSessionState.IDLE)

    println("PASS: voice session reducer smoke tests")
}
