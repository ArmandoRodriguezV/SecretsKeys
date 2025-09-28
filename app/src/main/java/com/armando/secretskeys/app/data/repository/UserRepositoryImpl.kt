package com.armando.secretskeys.app.data.repository

import com.armando.secretskeys.app.data.db.UserDao
import com.armando.secretskeys.app.data.model.UserEntity
import com.armando.secretskeys.app.domain.model.User
import com.armando.secretskeys.app.domain.repository.UserRepository

class UserRepositoryImpl(private val dao: UserDao): UserRepository {
   override suspend fun getAllUsers(): List<User> =
      dao.getAllUsers().map {
         User(it.id, it.secret, it.password)
      }

   override suspend fun insertUser(user: User) {
      dao.insertUser(
         UserEntity(secret = user.secret, password = user.password)
      )
   }

   override suspend fun deleteUser(user: User) {
      dao.deleteUser(UserEntity(user.id, user.secret, user.password))
   }
}