package com.armando.secretskeys.app.core

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys

object SecureStorage {
   private const val PREFS_NAME = "secure_prefs"
   private const val KEY_TOKEN = "token"
   private const val KEY_LAST_ACTIVE = "last_active"

   fun saveSessionData(context: Context, token: String, lastActive: Long) {
      val prefs = EncryptedSharedPreferences.create(
         PREFS_NAME,
         MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC),
         context,
         EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
         EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
      )
      prefs.edit().apply {
         putString(KEY_TOKEN, token)
         putLong(KEY_LAST_ACTIVE, lastActive)
         apply()
      }
   }
}
