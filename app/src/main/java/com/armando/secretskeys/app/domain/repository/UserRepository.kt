package com.armando.secretskeys.app.domain.repository

import com.armando.secretskeys.app.domain.model.User

interface UserRepository {
   suspend fun getAllUsers(): List<User>
   suspend fun insertUser(user: User)
   suspend fun deleteUser(user: User)
}