package agency.voice

import agency.voice.agency.AgencyLeadDatabase
import agency.voice.agency.AgencyPipelineReporter
import agency.voice.agency.ProspectRecord
import agency.voice.agency.ProspectStage
import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.view.ViewGroup
import android.graphics.Typeface
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import java.net.HttpURLConnection
import java.net.URL
import java.io.OutputStreamWriter
import java.util.Locale
import java.util.UUID
import java.util.concurrent.Executors
import org.json.JSONArray
import org.json.JSONObject

/**
 * Native Android shell with one-turn speech input/output and a local-model bridge.
 * Termux must run llama-server on 127.0.0.1:8080 and android_server.py on :8787.
 * Android speech recognition availability depends on the device's installed speech service.
 */
class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var database: AgencyLeadDatabase
    private lateinit var summary: TextView
    private lateinit var leads: TextView
    private lateinit var businessName: EditText
    private lateinit var countryCode: EditText
    private lateinit var website: EditText
    private lateinit var conversation: TextView
    private lateinit var status: TextView
    private lateinit var speakButton: Button
    private lateinit var speechRecognizer: SpeechRecognizer
    private lateinit var tts: TextToSpeech
    private val network = Executors.newSingleThreadExecutor()
    private val history = mutableListOf<JSONObject>()
    private var listening = false
    private var handsFree = false
    private var ttsReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        actionBar?.hide()
        database = AgencyLeadDatabase(applicationContext)
        tts = TextToSpeech(this, this)
        tts.setOnUtteranceProgressListener(object : android.speech.tts.UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {}
            override fun onDone(utteranceId: String?) {
                runOnUiThread {
                    if (handsFree && !isFinishing) startListeningTurn()
                }
            }
            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                runOnUiThread {
                    if (handsFree && !isFinishing) startListeningTurn()
                }
            }
        })
        buildScreen()
        setupSpeech()
        refresh()
        status.text = "Ready. Tap Start hands-free once. Termux model servers are needed for replies."
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 20, 24, 20)
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }

        content.addView(TextView(this).apply {
            text = "Abbasgulagency Voice"
            textSize = 25f
            setTypeface(null, Typeface.BOLD)
        })
        status = TextView(this).apply {
            textSize = 14f
            setPadding(0, 12, 0, 12)
        }
        content.addView(status)

        speakButton = Button(this).apply {
            text = "🎙 Start hands-free"
            isAllCaps = false
            setOnClickListener { toggleListening() }
        }
        content.addView(speakButton)

        conversation = TextView(this).apply {
            textSize = 16f
            setPadding(0, 12, 0, 20)
            text = "Conversation will appear here."
        }
        content.addView(conversation)

        content.addView(Button(this).apply {
            text = "Clear conversation"
            setOnClickListener {
                history.clear()
                conversation.text = "Conversation cleared."
                status.text = "Ready."
                if (ttsReady) tts.stop()
            }
        })

        content.addView(TextView(this).apply {
            text = "Agency lead manager"
            textSize = 20f
            setTypeface(null, Typeface.BOLD)
            setPadding(0, 22, 0, 8)
        })
        summary = TextView(this).apply { textSize = 15f; setPadding(0, 4, 0, 16) }
        content.addView(summary)
        content.addView(TextView(this).apply { text = "Add a prospect manually"; textSize = 18f })
        businessName = field("Business name")
        countryCode = field("Country code (e.g. IT, GB, US)")
        website = field("Website URL (optional)")
        content.addView(businessName)
        content.addView(countryCode)
        content.addView(website)
        content.addView(Button(this).apply {
            text = "Save prospect"
            setOnClickListener { saveProspect() }
        })
        content.addView(TextView(this).apply {
            text = "Saved prospects"
            textSize = 18f
            setPadding(0, 20, 0, 8)
        })
        leads = TextView(this).apply { textSize = 14f }
        content.addView(leads)

        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
        ))
        setContentView(root)
    }

    private fun field(hintText: String) = EditText(this).apply {
        hint = hintText
        textSize = 16f
        isSingleLine = true
    }

    private fun setupSpeech() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            status.text = "Speech recognition is not available on this Android device."
            speakButton.isEnabled = false
            return
        }
        // Prefer Android's on-device recognizer when the device advertises one.
        // This avoids relying unnecessarily on a remote Google speech service.
        speechRecognizer = try {
            if (android.os.Build.VERSION.SDK_INT >= 31 &&
                SpeechRecognizer.isOnDeviceRecognitionAvailable(this)) {
                status.text = "Using Android on-device speech recognition."
                SpeechRecognizer.createOnDeviceSpeechRecognizer(this)
            } else {
                status.text = "Using the installed Android speech service."
                SpeechRecognizer.createSpeechRecognizer(this)
            }
        } catch (_: Exception) {
            SpeechRecognizer.createSpeechRecognizer(this)
        }
        speechRecognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { status.text = "Microphone is ready. Speak now." }
            override fun onBeginningOfSpeech() { status.text = "Hearing you…" }
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { status.text = "Processing your speech…" }
            override fun onError(error: Int) {
                listening = false
                speakButton.text = if (handsFree) "■ Stop hands-free" else "🎙 Start hands-free"
                status.text = when (error) {
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                        "Android speech service rejected microphone access (error 9). App permission is granted; check Android's global Microphone access switch and the speech service's microphone permission."
                    SpeechRecognizer.ERROR_CLIENT ->
                        "Speech service client error. Close other apps using the microphone, then retry."
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY ->
                        "Speech service is busy. Wait a moment and retry."
                    SpeechRecognizer.ERROR_SERVER, SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                        "Speech service/network error. Check the installed speech service and connection."
                    SpeechRecognizer.ERROR_NO_MATCH, SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                        "No speech was recognised. Speak clearly and try again."
                    else -> "Speech recognition error $error. Check Android speech service and retry."
                }
                if (handsFree && error != SpeechRecognizer.ERROR_NO_MATCH &&
                    error != SpeechRecognizer.ERROR_SPEECH_TIMEOUT) {
                    handsFree = false
                    speakButton.text = "🎙 Start hands-free"
                } else if (handsFree) {
                    startListeningTurn()
                }
            }
            override fun onResults(results: Bundle?) {
                listening = false
                speakButton.text = if (handsFree) "■ Stop hands-free" else "🎙 Start hands-free"
                val said = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (said.isNullOrBlank()) {
                    status.text = if (handsFree) "I didn't catch that. Listening again…" else "I didn't catch that. Tap Start hands-free and try again."
                    if (handsFree) startListeningTurn()
                } else {
                    appendConversation("You", said)
                    sendToLocalAssistant(said)
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
    }

    private fun toggleListening() {
        if (handsFree) {
            handsFree = false
            if (listening) speechRecognizer.cancel()
            listening = false
            if (ttsReady) tts.stop()
            speakButton.text = "🎙 Start hands-free"
            status.text = "Hands-free conversation stopped."
            return
        }
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), REQUEST_AUDIO)
            return
        }
        handsFree = true
        speakButton.text = "■ Stop hands-free"
        startListeningTurn()
    }

    private fun startListeningTurn() {
        if (!handsFree || listening || isFinishing) return
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            handsFree = false
            speakButton.text = "🎙 Start hands-free"
            status.text = "Microphone permission is required."
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
        }
        try {
            listening = true
            status.text = "Listening. Speak naturally; tap Stop hands-free to finish."
            speechRecognizer.startListening(intent)
        } catch (e: Exception) {
            listening = false
            handsFree = false
            speakButton.text = "🎙 Start hands-free"
            status.text = "Could not start speech recognition: ${e.message}"
        }
    }

    private fun sendToLocalAssistant(userText: String) {
        history.add(JSONObject().put("role", "user").put("content", userText))
        status.text = "Thinking with the local model…"
        speakButton.isEnabled = false
        val snapshot = history.takeLast(14).map { JSONObject(it.toString()) }
        network.execute {
            try {
                val conn = (URL("http://127.0.0.1:8787/api/chat").openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 5000
                    readTimeout = 160000
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                }
                val messages = JSONArray()
                snapshot.forEach { messages.put(it) }
                val payload = JSONObject().put("messages", messages).toString()
                OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { it.write(payload) }
                val code = conn.responseCode
                val stream = if (code in 200..299) conn.inputStream else conn.errorStream
                val response = stream.bufferedReader().use { it.readText() }
                conn.disconnect()
                if (code !in 200..299) throw IllegalStateException("Local bridge HTTP $code: $response")
                val answer = JSONObject(response)
                val reply = answer.optString("reply", "I couldn't prepare a reply.")
                runOnUiThread {
                    history.add(JSONObject().put("role", "assistant").put("content", reply))
                    appendConversation("Abbasgulagency", reply)
                    status.text = if (handsFree) "Answer ready. Speaking, then listening again…" else "Local assistant replied."
                    speakButton.isEnabled = true
                    if (ttsReady) {
                        tts.speak(reply, TextToSpeech.QUEUE_FLUSH, null, "assistant-reply")
                    } else if (handsFree) {
                        startListeningTurn()
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    status.text = "Speech was received, but the local assistant did not answer. Start both Termux servers. ${e.message}"
                    speakButton.isEnabled = true
                    if (handsFree) {
                        handsFree = false
                        speakButton.text = "🎙 Start hands-free"
                    }
                }
            }
        }
    }

    private fun appendConversation(who: String, message: String) {
        val previous = conversation.text.toString()
        conversation.text = if (previous == "Conversation will appear here." || previous == "Conversation cleared.") {
            "$who: $message"
        } else "$previous\n\n$who: $message"
    }

    override fun onInit(statusCode: Int) {
        ttsReady = statusCode == TextToSpeech.SUCCESS
        if (ttsReady) {
            tts.language = Locale.getDefault()
            tts.setSpeechRate(1.08f)
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_AUDIO && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
            toggleListening()
        } else if (requestCode == REQUEST_AUDIO) {
            status.text = "Microphone permission is required for voice input."
        }
    }

    private fun saveProspect() {
        val name = businessName.text.toString().trim()
        val country = countryCode.text.toString().trim().uppercase()
        val url = website.text.toString().trim().ifBlank { null }
        if (name.isBlank() || country.isBlank()) {
            Toast.makeText(this, "Enter business name and country code.", Toast.LENGTH_SHORT).show()
            return
        }
        database.saveProspect(ProspectRecord(
            id = UUID.randomUUID().toString(),
            businessName = name,
            countryCode = country,
            websiteUrl = url,
            publicContactChannel = null,
            identityVerified = false,
            operatingStatusVerified = false,
            websiteNeedEvidence = null,
            contactPermissionOrLawfulBasisDocumented = false,
            destinationRulesChecked = false,
            doNotContactChecked = false,
            optedOut = false,
            stage = ProspectStage.RESEARCH
        ))
        businessName.text.clear()
        countryCode.text.clear()
        website.text.clear()
        Toast.makeText(this, "Prospect saved on this phone.", Toast.LENGTH_SHORT).show()
        refresh()
    }

    private fun refresh() {
        val counts = AgencyPipelineReporter(database).snapshot()
        summary.text = "Paying clients: ${counts.confirmedPayingClients} / 50\n" +
            "Remaining: ${counts.remainingTo50PayingClients}\n" +
            "Prospects saved: ${counts.totalProspects}\n" +
            "Verified businesses: ${counts.verified}\nSuppressed: ${counts.suppressed}"
        val stages = ProspectStage.entries.filter {
            it !in setOf(ProspectStage.SUPPRESSED, ProspectStage.DISQUALIFIED)
        }
        val rows = stages.flatMap { database.listByStage(it, 100) }
        leads.text = if (rows.isEmpty()) "No prospects saved yet." else rows.joinToString("\n\n") {
            "• ${it.businessName} (${it.countryCode})\nStage: ${it.stage.name}\nWebsite: ${it.websiteUrl ?: "Not recorded"}"
        }
    }

    override fun onDestroy() {
        handsFree = false
        if (::speechRecognizer.isInitialized) speechRecognizer.destroy()
        if (::tts.isInitialized) tts.shutdown()
        network.shutdownNow()
        database.close()
        super.onDestroy()
    }

    companion object { private const val REQUEST_AUDIO = 7001 }
}
