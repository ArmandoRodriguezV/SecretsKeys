package com.armando.secretskeys.app.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.armando.secretskeys.app.domain.model.User
import com.armando.secretskeys.app.domain.usecase.AddUserUC
import com.armando.secretskeys.app.domain.usecase.DeleteUserUC
import com.armando.secretskeys.app.domain.usecase.GetAllUserUC
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SecretViewModel(
   private val getAllUserUC: GetAllUserUC,
   private val addUserUC: AddUserUC,
   private val deleteUserUC: DeleteUserUC
): ViewModel() {
   private val _users = MutableStateFlow<List<User>>(emptyList())
   val users: StateFlow<List<User>> = _users

   private val _secretAccount = MutableStateFlow("")
   val secretAccount: StateFlow<String> = _secretAccount
   private val _secretPassword = MutableStateFlow("")
   val secretPassword: StateFlow<String> = _secretPassword

   fun onChangeSecret(text: String) { _secretAccount.value = text }
   fun onChangePassword(text: String) { _secretPassword.value = text }

   init {
      getAllUsers()
   }

   fun getAllUsers() {
      viewModelScope.launch {
         _users.value = getAllUserUC()
      }
   }

   fun deleteUser(user: User) {
      viewModelScope.launch {
         deleteUserUC(user)
         getAllUsers()
      }
   }

   fun saveSecret() {
      viewModelScope.launch {
         if (_secretAccount.value.isNotEmpty() && _secretPassword.value.isNotEmpty()) {
            addUserUC(
               User(
                  secret = _secretAccount.value,
                  password = _secretPassword.value
               )
            )
            getAllUsers()
         }
      }
   }

}