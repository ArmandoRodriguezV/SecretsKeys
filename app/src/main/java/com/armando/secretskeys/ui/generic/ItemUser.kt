package com.armando.secretskeys.ui.generic

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.armando.secretskeys.app.domain.model.User

@Composable
fun ItemUser(
   user: User,
   onDelete: () -> Unit
) {
   // Estado para mostrar/ocultar contraseña
   var passwordVisible by remember { mutableStateOf(false) }

   Column {
      Row(
         modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF333333)),
         horizontalArrangement = Arrangement.SpaceBetween,
         verticalAlignment = Alignment.CenterVertically
      ) {
         Column(
            modifier = Modifier.padding(start = 16.dp)
         ) {
            Spacer(modifier = Modifier.height(15.dp))
            Text(
               user.secret,
               fontWeight = FontWeight.Bold,
               color = Color.White,
            )
            Text(
               if (passwordVisible) user.password else "*".repeat(user.password.length),
               color = Color.White,
               modifier = Modifier.padding(10.dp)
            )
         }
         Spacer(modifier = Modifier.height(10.dp))
         Row(
            modifier = Modifier.padding(end = 16.dp)
         ) {
            CustomBtn(
               onClick = { passwordVisible = !passwordVisible },
               icon = Icons.Default.RemoveRedEye
            )
            CustomBtn(
               onClick = { onDelete() },
               icon = Icons.Default.Delete
            )
         }
      }
   }
}
