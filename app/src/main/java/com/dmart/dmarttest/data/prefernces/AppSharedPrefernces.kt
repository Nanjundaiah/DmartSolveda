package com.dmart.dmarttest.data.prefernces

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AppSharedPreferences(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "app_prefs"
        private const val KEY_REMEMBER_ME = "keep_signed_in"
    }

    fun isSignedIn(): Flow<Boolean> = flow{
        emit(prefs.getBoolean(KEY_REMEMBER_ME, false))
    }

    fun keepSignedIn(status : Boolean) {
        prefs.edit { putBoolean(KEY_REMEMBER_ME, status) }
    }

    fun clearData() {
        prefs.edit { clear() }
    }
}
