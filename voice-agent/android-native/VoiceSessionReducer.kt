package agency.voice

/**
 * Pure Kotlin session state machine.
 *
 * No Android APIs, microphone access, networking or paid dependencies.
 * The Android layer must perform the side effects only after validating
 * the transition returned by this controller.
 */
enum class VoiceSessionState {
    IDLE,
    LISTENING,
    THINKING,
    SPEAKING,
    INTERRUPTED,
    ERROR
}

enum class VoiceSessionEvent {
    USER_STARTED,
    USER_TURN_FINISHED,
    RESPONSE_READY,
    PLAYBACK_FINISHED,
    USER_SPOKE_DURING_PLAYBACK,
    INTERRUPTED_TURN_FINISHED,
    FAILURE,
    USER_STOPPED,
    RECOVER
}

data class VoiceSessionSnapshot(
    val state: VoiceSessionState = VoiceSessionState.IDLE,
    val sessionActive: Boolean = false,
    val lastError: String? = null
) {
    /** Microphone capture is expected only during an active session. */
    val shouldCaptureMicrophone: Boolean
        get() = sessionActive &&
            (state == VoiceSessionState.LISTENING ||
             state == VoiceSessionState.SPEAKING)

    /** Audio output is expected only while speaking. */
    val shouldPlayAssistantAudio: Boolean
        get() = sessionActive && state == VoiceSessionState.SPEAKING
}

object VoiceSessionReducer {
    fun reduce(
        current: VoiceSessionSnapshot,
        event: VoiceSessionEvent,
        errorMessage: String? = null
    ): VoiceSessionSnapshot {
        return when (event) {
            VoiceSessionEvent.USER_STARTED ->
                if (current.state == VoiceSessionState.IDLE ||
                    current.state == VoiceSessionState.ERROR
                ) {
                    VoiceSessionSnapshot(
                        state = VoiceSessionState.LISTENING,
                        sessionActive = true
                    )
                } else current

            VoiceSessionEvent.USER_TURN_FINISHED ->
                if (current.sessionActive &&
                    current.state == VoiceSessionState.LISTENING
                ) current.copy(state = VoiceSessionState.THINKING) else current

            VoiceSessionEvent.RESPONSE_READY ->
                if (current.sessionActive &&
                    current.state == VoiceSessionState.THINKING
                ) current.copy(state = VoiceSessionState.SPEAKING) else current

            VoiceSessionEvent.PLAYBACK_FINISHED ->
                if (current.sessionActive &&
                    current.state == VoiceSessionState.SPEAKING
                ) current.copy(state = VoiceSessionState.LISTENING) else current

            VoiceSessionEvent.USER_SPOKE_DURING_PLAYBACK ->
                if (current.sessionActive &&
                    current.state == VoiceSessionState.SPEAKING
                ) current.copy(state = VoiceSessionState.INTERRUPTED) else current

            VoiceSessionEvent.INTERRUPTED_TURN_FINISHED ->
                if (current.sessionActive &&
                    current.state == VoiceSessionState.INTERRUPTED
                ) current.copy(state = VoiceSessionState.THINKING) else current

            VoiceSessionEvent.FAILURE ->
                if (current.sessionActive) {
                    VoiceSessionSnapshot(
                        state = VoiceSessionState.ERROR,
                        sessionActive = false,
                        lastError = errorMessage ?: "Unknown voice session error"
                    )
                } else current

            VoiceSessionEvent.USER_STOPPED ->
                VoiceSessionSnapshot()

            VoiceSessionEvent.RECOVER ->
                if (current.state == VoiceSessionState.ERROR) {
                    VoiceSessionSnapshot()
                } else current
        }
    }
}
