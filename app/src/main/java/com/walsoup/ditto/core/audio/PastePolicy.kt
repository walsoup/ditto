package com.walsoup.ditto.core.audio

object PastePolicy {
    const val PASTE_FAILED_MESSAGE =
        "Couldn't paste. Long-press the chat field and tap Paste, or use Share."

    fun targetFormatForPackage(packageName: String?, fallback: AudioFormatType): AudioFormatType {
        return if (packageName?.contains("whatsapp", ignoreCase = true) == true) {
            AudioFormatType.M4A
        } else {
            fallback
        }
    }

    fun autoStopTargetPackage(packageName: String?, dittoPackage: String = "com.walsoup.ditto"): String? {
        if (packageName.isNullOrBlank()) return null
        if (packageName == dittoPackage || packageName.startsWith("$dittoPackage.")) return null
        return packageName
    }
}
