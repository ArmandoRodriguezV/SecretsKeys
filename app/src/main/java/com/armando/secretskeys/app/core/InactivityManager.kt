package com.armando.secretskeys.app.core

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object InactivityManager {
   const val TIMEOUT_MS = 30 * 1000L
   private var counter = TIMEOUT_MS

   private var job: Job? = null
   private val scope = CoroutineScope(Dispatchers.Default)

   private val _isUserInactive = MutableStateFlow(false)
   val isUserInactive = _isUserInactive.asStateFlow()

   var onUserInteraction: (() -> Unit)? = null

   fun startTracking() {
      restartTimer()
   }

   fun userInteracted() {
      restartTimer()
      onUserInteraction?.invoke()
   }

   private fun restartTimer() {
      job?.cancel()
      _isUserInactive.value = false
      job = scope.launch {
         delay(counter)
         _isUserInactive.value = true
      }
   }

   fun reset() {
      counter = TIMEOUT_MS
      restartTimer() // 🔹 reinicia el timer y estado
   }

   fun stopTracking() {
      job?.cancel()
   }
}
