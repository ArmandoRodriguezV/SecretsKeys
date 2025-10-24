package com.armando.secretskeys.app.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeviceUnknown
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.armando.secretskeys.app.core.InactivityManager
import com.armando.secretskeys.app.core.LogoutManager
import com.armando.secretskeys.app.di.DependenceInjections
import com.armando.secretskeys.ui.generic.CustomBtn
import com.armando.secretskeys.ui.generic.ItemUser
import com.armando.secretskeys.ui.generic.StatusBar

@Composable
fun SecretScreen() {
   val context = LocalContext.current
   val isInactive by InactivityManager.isUserInactive.collectAsState()

   val maxSessionTime = InactivityManager.TIMEOUT_MS / 1000
   var remainingTime by remember { mutableStateOf(maxSessionTime) }

   LaunchedEffect(Unit) {
      InactivityManager.startTracking()
      InactivityManager.onUserInteraction = {
         remainingTime = maxSessionTime
      }
   }

   if (isInactive) {
      LogoutManager.logout(context)
   }

   LaunchedEffect(Unit) {
      while (true) {
         if (remainingTime > 0) {
            kotlinx.coroutines.delay(1000)
            remainingTime--
         } else {
            LogoutManager.logout(context)
            break
         }
      }
   }

   val minutes = remainingTime / 60
   val seconds = remainingTime % 60
   val formattedTime = String.format("%02d:%02d", minutes, seconds)

   val viewModel = DependenceInjections.secretViewModel
   val users by viewModel.users.collectAsState()

   val secret: String by viewModel.secretAccount.collectAsState()
   val password: String by viewModel.secretPassword.collectAsState()

   var showDialog by remember { mutableStateOf(false) }

   Column {
      StatusBar()
      Row(
         modifier = Modifier
            .background(Color(0xFF303030))
            .fillMaxWidth()
            .height(70.dp)
            .padding(horizontal = 16.dp),
         horizontalArrangement = Arrangement.SpaceBetween,
         verticalAlignment = Alignment.CenterVertically
      ) {
         Column {
            Text(
               text = "Secret Key",
               color = Color.White,
               fontWeight = FontWeight.Bold,
               fontSize = 20.sp
            )
            Text(
               text = "La sesión se cerrará en: $formattedTime",
               color = if (remainingTime < 10) Color(0xFFFF6B6B) else Color(0xFFB0B0B0),
               fontSize = 14.sp,
               fontWeight = if (remainingTime < 10) FontWeight.Bold else FontWeight.Normal
            )
         }

         CustomBtn(onClick = { showDialog = true })
      }

      LazyColumn(
         modifier = Modifier
            .background(Color(0xFF262626))
            .fillMaxSize()
      ) {
         if (users.isNotEmpty()) {
            items(users.size) { index ->
               val user = users[index]
               ItemUser(
                  user = user,
                  onDelete = { viewModel.deleteUser(user) }
               )
            }
         } else {
            item {
               Column(
                  modifier = Modifier
                     .fillMaxSize()
                     .padding(top = 150.dp),
                  verticalArrangement = Arrangement.Center,
                  horizontalAlignment = Alignment.CenterHorizontally
               ) {
                  Text(
                     "Aún no hay secretos",
                     color = Color(0xFFA0A0A0),
                     fontSize = 20.sp,
                     fontWeight = FontWeight.Bold
                  )
                  Spacer(modifier = Modifier.height(20.dp))
                  Icon(
                     imageVector = Icons.Default.DeviceUnknown,
                     contentDescription = null,
                     tint = Color(0xFFA0A0A0),
                     modifier = Modifier.size(50.dp)
                  )
               }
            }
         }
      }
   }

   if (showDialog) {
      AlertDialog(
         onDismissRequest = { showDialog = false },
         properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false
         ),
         title = { Text(text = "Agregar una cuenta") },
         text = {
            Column(
               modifier = Modifier.fillMaxSize(),
               horizontalAlignment = Alignment.CenterHorizontally
            ) {
               Text(text = "Ingresa una cuenta")
               OutlinedTextField(
                  value = secret,
                  onValueChange = { viewModel.onChangeSecret(it) },
                  placeholder = { Text("Cuenta") },
                  modifier = Modifier.fillMaxWidth()
               )
               Spacer(modifier = Modifier.height(16.dp))
               Text(text = "Ingresa tu contraseña")
               OutlinedTextField(
                  value = password,
                  onValueChange = { viewModel.onChangePassword(it) },
                  placeholder = { Text("Contraseña") },
                  modifier = Modifier.fillMaxWidth()
               )
            }
         },
         confirmButton = {
            TextButton(onClick = {
               viewModel.saveSecret()
               showDialog = false
            }) {
               Text("Guardar")
            }
         },
         dismissButton = {
            TextButton(onClick = { showDialog = false }) {
               Text("Cancelar")
            }
         }
      )
   }
}
