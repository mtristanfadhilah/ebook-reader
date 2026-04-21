package com.app.ebookreader.utils

import android.content.Context
import android.content.SharedPreferences

class AppPreferences(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("ebook_prefs", Context.MODE_PRIVATE)

    var isDarkMode: Boolean
        get() = prefs.getBoolean("dark_mode", false)
        set(value) = prefs.edit().putBoolean("dark_mode", value).apply()

    var textSize: Int
        get() = prefs.getInt("text_size", 16)
        set(value) = prefs.edit().putInt("text_size", value).apply()

    var notificationsEnabled: Boolean
        get() = prefs.getBoolean("notifications", true)
        set(value) = prefs.edit().putBoolean("notifications", value).apply()

    var autoScrollEnabled: Boolean
        get() = prefs.getBoolean("auto_scroll", false)
        set(value) = prefs.edit().putBoolean("auto_scroll", value).apply()

    var keepScreenOn: Boolean
        get() = prefs.getBoolean("keep_screen_on", true)
        set(value) = prefs.edit().putBoolean("keep_screen_on", value).apply()

    var masterVolume: Int
        get() = prefs.getInt("master_volume", 70)
        set(value) = prefs.edit().putInt("master_volume", value).apply()

    var ambientVolume: Int
        get() = prefs.getInt("ambient_volume", 50)
        set(value) = prefs.edit().putInt("ambient_volume", value).apply()

    var activeAmbientSound: String
        get() = prefs.getString("ambient_sound", "") ?: ""
        set(value) = prefs.edit().putString("ambient_sound", value).apply()

    var lastBookId: Int
        get() = prefs.getInt("last_book_id", -1)
        set(value) = prefs.edit().putInt("last_book_id", value).apply()
}