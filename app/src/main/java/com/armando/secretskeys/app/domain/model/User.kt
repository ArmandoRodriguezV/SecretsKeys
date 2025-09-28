package com.armando.secretskeys.app.domain.model

data class User(
   val id: Int = 0,
   val secret: String,
   val password: String
)
