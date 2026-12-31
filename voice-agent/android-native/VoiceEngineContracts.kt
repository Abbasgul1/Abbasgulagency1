package agency.voice

/**
 * Contracts between the platform-independent session controller and Android
 * implementations. These interfaces intentionally contain no Android classes,
 * so the state machine can be compiled and tested without an Android SDK.
 *
 * Implementations must be local-first. No remote speech or model endpoint may
 * be selected implicitly.
 */
interface MicrophoneInput {
    /**
     * Start microphone capture for the already user-authorised session.
     * Implementations must stop immediately when stop() is called.
     */
    fun start(
        onAudioFrame: (ByteArray) -> Unit,
        onSpeechStarted: () -> Unit,
        onSpeechEnded: (ByteArray) -> Unit,
        onFailure: (String) -> Unit
    )

    fun stop()
}

interface SpeechToTextEngine {
    /**
     * Accept one completed audio turn and return its transcript.
     * The implementation must disclose whether processing is on-device.
     */
    fun transcribe(
        audio: ByteArray,
        onTranscript: (String) -> Unit,
        onFailure: (String) -> Unit
    )

    val isOnDevice: Boolean
}

interface ConversationEngine {
    /**
     * Process text against the local conversation backend.
     * Do not pass credentials or private customer data to an unapproved host.
     */
    fun respond(
        transcript: String,
        context: List<String>,
        onReply: (String) -> Unit,
        onFailure: (String) -> Unit
    )
}

interface TextToSpeechEngine {
    /** Speak the supplied reply. Completion and failure must be reported once. */
    fun speak(
        text: String,
        onFinished: () -> Unit,
        onFailure: (String) -> Unit
    )

    /** Cancel queued and currently playing assistant speech immediately. */
    fun stop()
}

interface VoiceSessionObserver {
    fun onStateChanged(snapshot: VoiceSessionSnapshot)
    fun onTranscript(text: String)
    fun onAssistantReply(text: String)
}
