package com.sam.roomdatabase_r.day1_room

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    version = 2,
    entities = [User::class],
    exportSchema = true
)
abstract class UserDatabase: RoomDatabase() {
//    abstract fun userDao(): UserDao
    abstract val userDao: UserDao
}