package com.armando.secretskeys.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
   @PrimaryKey(autoGenerate = true) val id: Int = 0,
   val secret: String,
   val password: String,
)