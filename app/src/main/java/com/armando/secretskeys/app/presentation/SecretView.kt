package com.armando.secretskeys.app.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeviceUnknown
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.armando.secretskeys.app.di.DependenceInjections
import com.armando.secretskeys.ui.generic.CustomBtn
import com.armando.secretskeys.ui.generic.StatusBar
import com.armando.secretskeys.ui.generic.ItemUser
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*

@Composable
fun SecretScreen(){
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
            .height(70.dp),
         horizontalArrangement = Arrangement.SpaceAround,
         verticalAlignment = Alignment.CenterVertically
      ) {
         Text(
            text = "Secret Key",
            modifier = Modifier.padding(16.dp),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
         )
         CustomBtn(
            onClick = { showDialog = true }
         )
      }
      LazyColumn (
         modifier = Modifier.background(Color(0xFF262626))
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

   // Aquí definimos el diálogo
   if (showDialog) {
      AlertDialog(
         onDismissRequest = { showDialog = false },
         title = { Text(text = "Agregar una cuenta") },
         text = {
            Column {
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