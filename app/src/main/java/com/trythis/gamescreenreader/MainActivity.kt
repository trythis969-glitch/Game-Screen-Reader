package com.trythis.gamescreenreader

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(35, 60, 35, 35)
        }

        val title = TextView(this).apply {
            text = "Game Screen Reader"
            textSize = 25f
        }

        status = TextView(this).apply {
            text = "Voice engine starting..."
            textSize = 16f
        }

        val testButton = Button(this).apply {
            text = "Test Voice"
            setOnClickListener {
                speak("Welcome to Game Screen Reader")
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(testButton)

        setContentView(layout)
    }

    override fun onInit(result: Int) {
        if (result == TextToSpeech.SUCCESS) {
            tts.language = Locale.US
            status.text = "Voice engine ready"
        } else {
            status.text = "Voice engine failed"
        }
    }

    private fun speak(message: String) {
        if (::tts.isInitialized) {
            tts.speak(message, TextToSpeech.QUEUE_FLUSH, null, "test")
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}
