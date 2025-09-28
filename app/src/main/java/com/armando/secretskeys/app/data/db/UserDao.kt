package com.armando.secretskeys.app.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.armando.secretskeys.app.data.model.UserEntity

@Dao
interface UserDao {
   @Query("SELECT * FROM users")
   suspend fun getAllUsers(): List<UserEntity>
   @Insert
   suspend fun insertUser(user: UserEntity)
   @Delete
   suspend fun deleteUser(user: UserEntity)
}