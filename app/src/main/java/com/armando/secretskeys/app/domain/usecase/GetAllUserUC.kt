package com.armando.secretskeys.app.domain.usecase

import com.armando.secretskeys.app.domain.model.User
import com.armando.secretskeys.app.domain.repository.UserRepository

class GetAllUserUC(private val repository: UserRepository) {
   suspend operator fun invoke(): List<User> = repository.getAllUsers()
}