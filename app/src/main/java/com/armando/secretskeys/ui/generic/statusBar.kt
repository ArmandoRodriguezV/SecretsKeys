package com.armando.secretskeys.ui.generic

import android.provider.CalendarContract
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StatusBar() {
   Box(
      modifier = Modifier
         .fillMaxWidth()
         .height(35.dp)
         .background(Color(0xFF303030))
   )
}