package com.armando.secretskeys.app.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.armando.secretskeys.app.data.model.UserEntity

@Database(entities = [UserEntity::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
   abstract fun userDao(): UserDao
}