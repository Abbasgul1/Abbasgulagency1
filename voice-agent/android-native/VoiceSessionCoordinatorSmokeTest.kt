package agency.voice

private class FakeMicrophone : MicrophoneInput {
    var starts = 0
    var stops = 0
    var onEnded: ((ByteArray) -> Unit)? = null
    var onStarted: (() -> Unit)? = null

    override fun start(
        onAudioFrame: (ByteArray) -> Unit,
        onSpeechStarted: () -> Unit,
        onSpeechEnded: (ByteArray) -> Unit,
        onFailure: (String) -> Unit
    ) {
        starts++
        onStarted = onSpeechStarted
        onEnded = onSpeechEnded
    }

    override fun stop() { stops++ }
}

private class FakeStt : SpeechToTextEngine {
    override val isOnDevice = true
    override fun transcribe(
        audio: ByteArray,
        onTranscript: (String) -> Unit,
        onFailure: (String) -> Unit
    ) = onTranscript("I need a website")
}

private class FakeConversation : ConversationEngine {
    override fun respond(
        transcript: String,
        context: List<String>,
        onReply: (String) -> Unit,
        onFailure: (String) -> Unit
    ) = onReply("We can discuss a website for your business. What type of business do you run?")
}

private class FakeTts : TextToSpeechEngine {
    var speaks = 0
    var stops = 0
    var finish: (() -> Unit)? = null

    override fun speak(text: String, onFinished: () -> Unit, onFailure: (String) -> Unit) {
        speaks++
        finish = onFinished
    }

    override fun stop() { stops++ }
}

private class FakeObserver : VoiceSessionObserver {
    val states = mutableListOf<VoiceSessionSnapshot>()
    val transcripts = mutableListOf<String>()
    val replies = mutableListOf<String>()

    override fun onStateChanged(snapshot: VoiceSessionSnapshot) { states += snapshot }
    override fun onTranscript(text: String) { transcripts += text }
    override fun onAssistantReply(text: String) { replies += text }
}

fun runVoiceSessionCoordinatorSmokeTest() {
    val mic = FakeMicrophone()
    val stt = FakeStt()
    val tts = FakeTts()
    val observer = FakeObserver()
    val coordinator = VoiceSessionCoordinator(
        mic, stt, FakeConversation(), tts, observer
    )

    coordinator.start()
    coordinator.start() // repeated start must not open a second microphone
    check(mic.starts == 1)
    check(coordinator.currentSnapshot().state == VoiceSessionState.LISTENING)

    mic.onEnded!!.invoke(byteArrayOf(1, 2, 3))
    check(observer.transcripts == listOf("I need a website"))
    check(observer.replies.size == 1)
    check(tts.speaks == 1)
    check(coordinator.currentSnapshot().state == VoiceSessionState.SPEAKING)

    mic.onStarted!!.invoke() // user barges in while assistant audio is playing
    check(tts.stops == 1)
    check(coordinator.currentSnapshot().state == VoiceSessionState.INTERRUPTED)

    mic.onEnded!!.invoke(byteArrayOf(4, 5, 6))
    check(coordinator.currentSnapshot().state == VoiceSessionState.SPEAKING)
    check(observer.transcripts.size == 2)

    tts.finish!!.invoke()
    check(coordinator.currentSnapshot().state == VoiceSessionState.LISTENING)

    coordinator.stop()
    check(coordinator.currentSnapshot().state == VoiceSessionState.IDLE)
    check(!coordinator.currentSnapshot().shouldCaptureMicrophone)

    println("PASS: native voice coordinator smoke tests")
}
