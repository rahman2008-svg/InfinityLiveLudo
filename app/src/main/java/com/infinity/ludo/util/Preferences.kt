package com.infinity.ludo.util

import android.content.Context
import android.content.SharedPreferences

object Preferences {
    private const val PREFS_NAME = "ludo_prefs"
    private const val KEY_FIRST_LAUNCH = "first_launch"
    private const val KEY_MUSIC_ENABLED = "music_enabled"
    private const val KEY_SOUND_ENABLED = "sound_enabled"
    private const val KEY_VIBRATION_ENABLED = "vibration_enabled"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun isFirstLaunch(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_FIRST_LAUNCH, true)
    }

    fun setFirstLaunch(context: Context, value: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_FIRST_LAUNCH, value).apply()
    }

    fun getMusicEnabled(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_MUSIC_ENABLED, true)
    }

    fun setMusicEnabled(context: Context, value: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_MUSIC_ENABLED, value).apply()
    }

    fun getSoundEnabled(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_SOUND_ENABLED, true)
    }

    fun setSoundEnabled(context: Context, value: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_SOUND_ENABLED, value).apply()
    }

    fun getVibrationEnabled(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_VIBRATION_ENABLED, true)
    }

    fun setVibrationEnabled(context: Context, value: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_VIBRATION_ENABLED, value).apply()
    }
}
