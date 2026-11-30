package com.example.spotly.data.helper

import android.content.Context
import java.util.Locale

fun getAppLanguage(context: Context): String {
    // 1. Liste der von der App unterstützten Sprachen (aus locales_config.xml)
    val supportedLanguages = setOf("de", "en")

    // 2. Standard-/Fallback-Sprache festlegen
    val fallbackLanguage = "en"

    // 3. System- bzw. App-Sprache abfragen
    val currentLocale: Locale = context.resources.configuration.locales.get(0) ?: Locale.getDefault()

    val userLanguage = currentLocale.language.lowercase()

    // 4. Prüfen, ob die Sprache unterstützt wird – andernfalls Fallback nutzen
    return if (userLanguage in supportedLanguages) {
        userLanguage
    } else {
        fallbackLanguage
    }
}