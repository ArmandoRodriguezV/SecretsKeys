package com.armando.secretskeys.app.core

import android.content.Context
import android.content.Intent
import com.armando.secretskeys.MainActivity

object LogoutManager {
   fun logout(context: Context) {
      SecureStorage.saveSessionData(context, "user_token_here", System.currentTimeMillis())

      InactivityManager.reset()

      val intent = Intent(context, MainActivity::class.java)
      intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
      context.startActivity(intent)
   }
}
