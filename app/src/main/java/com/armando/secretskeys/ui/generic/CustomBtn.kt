package com.armando.secretskeys.ui.generic

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun CustomBtn(
   onClick: () -> Unit,
   message: String? = null,
   icon: ImageVector = Icons.Default.Add
) {
   val isIconOnly = message.isNullOrEmpty() // detecta si solo hay icono
   val shape: Shape = if (isIconOnly) CircleShape else RoundedCornerShape(8.dp)

   Button(
      onClick = onClick,
      shape = shape,
      modifier = if (isIconOnly) Modifier.size(40.dp) else Modifier.padding(0.dp),
      colors = ButtonDefaults.buttonColors(
         containerColor = Color.Transparent,
         contentColor = Color.White,
         disabledContainerColor = Color(0xFF303030),
         disabledContentColor = Color(0xFF303030),
      ),
      contentPadding = if (isIconOnly) PaddingValues(0.dp) else ButtonDefaults.ContentPadding
   ) {
      if (isIconOnly) {
         // Solo icono
         Icon(
            imageVector = icon,
            contentDescription = message,
            modifier = Modifier.size(20.dp),
            tint = Color.White
         )
      } else {
         // Icono + texto
         Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
         ) {
            Icon(
               imageVector = icon,
               contentDescription = message,
               modifier = Modifier
                  .height(20.dp)
                  .width(20.dp),
               tint = Color.White
            )
            Text(
               text = message!!,
               modifier = Modifier.padding(start = 10.dp),
               color = Color.White
            )
         }
      }
   }
}
