package agency.voice

/**
 * Coordinates the voice turn lifecycle. Platform adapters provide microphone,
 * STT, conversation and TTS implementations. This class does not create an
 * Android service or request permissions; the Android UI/service must obtain
 * explicit user consent before calling start().
 */
class VoiceSessionCoordinator(
    private val microphone: MicrophoneInput,
    private val stt: SpeechToTextEngine,
    private val conversation: ConversationEngine,
    private val tts: TextToSpeechEngine,
    private val observer: VoiceSessionObserver
) {
    private val lock = Any()
    private var snapshot = VoiceSessionSnapshot()
    private val context = ArrayDeque<String>()

    fun currentSnapshot(): VoiceSessionSnapshot = synchronized(lock) { snapshot }

    fun start() {
        val shouldStart = synchronized(lock) {
            if (snapshot.sessionActive) {
                false
            } else {
                snapshot = VoiceSessionReducer.reduce(snapshot, VoiceSessionEvent.USER_STARTED)
                snapshot.sessionActive
            }
        }
        if (shouldStart) {
            observer.onStateChanged(currentSnapshot())
            startMicrophone()
        }
    }

    fun stop() {
        microphone.stop()
        tts.stop()
        val next = synchronized(lock) {
            snapshot = VoiceSessionReducer.reduce(snapshot, VoiceSessionEvent.USER_STOPPED)
            snapshot
        }
        observer.onStateChanged(next)
    }

    /** Called by VAD when the user starts speaking, including during TTS. */
    fun onSpeechStarted() {
        val wasSpeaking = synchronized(lock) {
            snapshot.state == VoiceSessionState.SPEAKING && snapshot.sessionActive
        }
        if (wasSpeaking) {
            tts.stop()
            val next = synchronized(lock) {
                snapshot = VoiceSessionReducer.reduce(
                    snapshot,
                    VoiceSessionEvent.USER_SPOKE_DURING_PLAYBACK
                )
                snapshot
            }
            observer.onStateChanged(next)
        }
    }

    /** Supply one completed utterance from the microphone adapter. */
    fun onSpeechTurn(audio: ByteArray) {
        val allowed = synchronized(lock) {
            snapshot.sessionActive &&
                (snapshot.state == VoiceSessionState.LISTENING ||
                 snapshot.state == VoiceSessionState.INTERRUPTED)
        }
        if (!allowed || audio.isEmpty()) return

        val event = if (currentSnapshot().state == VoiceSessionState.INTERRUPTED) {
            VoiceSessionEvent.INTERRUPTED_TURN_FINISHED
        } else {
            VoiceSessionEvent.USER_TURN_FINISHED
        }
        transition(event)

        stt.transcribe(audio, onTranscript = { transcript ->
            val clean = transcript.trim()
            if (clean.isEmpty()) {
                returnToListening()
            } else {
                observer.onTranscript(clean)
                conversation.respond(
                    clean,
                    synchronized(lock) { context.toList() },
                    onReply = { reply ->
                        val answer = reply.trim()
                        if (answer.isEmpty()) {
                            returnToListening()
                        } else {
                            remember("User: $clean")
                            remember("Assistant: $answer")
                            observer.onAssistantReply(answer)
                            transition(VoiceSessionEvent.RESPONSE_READY)
                            tts.speak(
                                answer,
                                onFinished = { transition(VoiceSessionEvent.PLAYBACK_FINISHED) },
                                onFailure = { fail(it) }
                            )
                        }
                    },
                    onFailure = { fail(it) }
                )
            }
        }, onFailure = { fail(it) })
    }

    private fun startMicrophone() {
        microphone.start(
            onAudioFrame = { /* Frame buffering/VAD belongs in the Android adapter. */ },
            onSpeechStarted = { onSpeechStarted() },
            onSpeechEnded = { audio -> onSpeechTurn(audio) },
            onFailure = { fail(it) }
        )
    }

    private fun returnToListening() {
        val next = synchronized(lock) {
            if (snapshot.state == VoiceSessionState.THINKING) {
                snapshot = VoiceSessionReducer.reduce(snapshot, VoiceSessionEvent.RESPONSE_READY)
                snapshot = VoiceSessionReducer.reduce(snapshot, VoiceSessionEvent.PLAYBACK_FINISHED)
            }
            snapshot
        }
        observer.onStateChanged(next)
    }

    private fun transition(event: VoiceSessionEvent) {
        val next = synchronized(lock) {
            snapshot = VoiceSessionReducer.reduce(snapshot, event)
            snapshot
        }
        observer.onStateChanged(next)
    }

    private fun fail(message: String) {
        microphone.stop()
        tts.stop()
        val next = synchronized(lock) {
            snapshot = VoiceSessionReducer.reduce(
                snapshot,
                VoiceSessionEvent.FAILURE,
                message
            )
            snapshot
        }
        observer.onStateChanged(next)
    }

    private fun remember(line: String) {
        synchronized(lock) {
            context.addLast(line)
            while (context.size > 12) context.removeFirst()
        }
    }
}
