package com.armando.secretskeys.app.domain.usecase

import com.armando.secretskeys.app.domain.model.User
import com.armando.secretskeys.app.domain.repository.UserRepository

class DeleteUserUC(private val repository: UserRepository) {
   suspend operator fun invoke(user: User) = repository.deleteUser(user)
}