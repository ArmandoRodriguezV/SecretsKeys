package com.armando.secretskeys.app.di

import android.content.Context
import androidx.room.Room
import com.armando.secretskeys.app.data.db.AppDatabase
import com.armando.secretskeys.app.data.repository.UserRepositoryImpl
import com.armando.secretskeys.app.domain.repository.UserRepository
import com.armando.secretskeys.app.domain.usecase.AddUserUC
import com.armando.secretskeys.app.domain.usecase.DeleteUserUC
import com.armando.secretskeys.app.domain.usecase.GetAllUserUC
import com.armando.secretskeys.app.presentation.viewModel.SecretViewModel

object DependenceInjections {
   private lateinit var database: AppDatabase

   fun init(context: Context) {
      database = Room.databaseBuilder(
         context.applicationContext,
         AppDatabase::class.java,
         "app_database"
      ).build()
   }

   private val userRepo: UserRepository by lazy {
      UserRepositoryImpl(database.userDao())
   }

   private val getAllUserUC: GetAllUserUC by lazy {
      GetAllUserUC(userRepo)
   }

   private val addUserUC: AddUserUC by lazy {
      AddUserUC(userRepo)
   }

   private val deleteUserUC: DeleteUserUC by lazy {
      DeleteUserUC(userRepo)
   }

   val secretViewModel: SecretViewModel by lazy {
      SecretViewModel(getAllUserUC, addUserUC, deleteUserUC)
   }
}