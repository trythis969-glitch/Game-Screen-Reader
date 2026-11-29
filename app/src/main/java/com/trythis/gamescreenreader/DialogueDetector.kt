package com.trythis.gamescreenreader

class DialogueDetector {

    private var lastText = ""
    private var lastTime = 0L

    fun shouldSpeak(text: String): Boolean {

        val cleanText = text
            .replace("\n", " ")
            .replace(Regex("\\s+"), " ")
            .trim()

        if (cleanText.length < 2) return false

        val currentTime = System.currentTimeMillis()

        if (cleanText == lastText &&
            currentTime - lastTime < 10000
        ) {
            return false
        }

        lastText = cleanText
        lastTime = currentTime

        return true
    }

    fun reset() {
        lastText = ""
        lastTime = 0L
    }
}
