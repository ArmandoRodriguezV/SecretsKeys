package com.armando.secretskeys.app.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.armando.secretskeys.app.data.db.UserDao
import com.armando.secretskeys.app.data.repository.UserRepositoryImpl
import com.armando.secretskeys.app.domain.usecase.AddUserUC
import com.armando.secretskeys.app.domain.usecase.DeleteUserUC
import com.armando.secretskeys.app.domain.usecase.GetAllUserUC

@Suppress("UNCHECKED_CAST")
class UserViewModelFact(private val userDao: UserDao) : ViewModelProvider.Factory {
   override fun <T : ViewModel> create(modelClass: Class<T>): T {
      if (modelClass.isAssignableFrom(UserViewModelFact::class.java)) {
         val repository = UserRepositoryImpl(userDao)
         val getUsers = GetAllUserUC(repository)
         val addUser = AddUserUC(repository)
         val deleteUser = DeleteUserUC(repository)
         return SecretViewModel(getUsers, addUser, deleteUser) as T
      }
      throw IllegalArgumentException("Unknown ViewModel class")
   }
}