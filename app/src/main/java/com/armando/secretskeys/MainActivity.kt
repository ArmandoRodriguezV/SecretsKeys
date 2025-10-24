package com.armando.secretskeys

import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.biometric.BiometricPrompt.AuthenticationCallback
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.armando.secretskeys.app.core.InactivityManager
import com.armando.secretskeys.app.di.DependenceInjections
import com.armando.secretskeys.app.presentation.SecretScreen
import com.armando.secretskeys.ui.theme.SecretsKeysTheme

class MainActivity : FragmentActivity() {
   override fun onCreate(savedInstanceState: Bundle?) {
      super.onCreate(savedInstanceState)
      DependenceInjections.init(this)
      window.setFlags(
         android.view.WindowManager.LayoutParams.FLAG_SECURE,
         android.view.WindowManager.LayoutParams.FLAG_SECURE
      )
      enableEdgeToEdge()
      auth()
   }

   override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
      InactivityManager.userInteracted()
      return super.dispatchTouchEvent(ev)
   }

   private fun auth() {
      val executor = ContextCompat.getMainExecutor(this)

      val promptInfo = BiometricPrompt.PromptInfo.Builder()
         .setTitle("Aunteticación requerida")
         .setSubtitle("Usar huella o credenciales de equipo")
         .setAllowedAuthenticators(
            BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.DEVICE_CREDENTIAL
         ).build()

      val biometricPrompt = BiometricPrompt(this, executor, object : AuthenticationCallback() {
         override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
            super.onAuthenticationSucceeded(result)
            showMainContent()
         }

         override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
            super.onAuthenticationError(errorCode, errString)
            finish()
         }

         override fun onAuthenticationFailed() {
            super.onAuthenticationFailed()
         }
      })

      biometricPrompt.authenticate(promptInfo)
   }

   override fun onDestroy() {
      super.onDestroy()
      InactivityManager.stopTracking()
   }

   private fun showMainContent() {
      setContent {
         SecretsKeysTheme {
            SecretScreen()
         }
      }
      InactivityManager.startTracking()
   }
}