package com.sam.roomdatabase_r.day1_room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    version = 4,
    entities = [User::class, AadharCard::class],
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class UserDatabase: RoomDatabase() {
//    abstract fun userDao(): UserDao
    abstract val userDao: UserDao
    abstract val aadharCardDao: AadharCardDao
}