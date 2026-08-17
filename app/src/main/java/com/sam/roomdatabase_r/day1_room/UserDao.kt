package com.sam.roomdatabase_r.day1_room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: User): Long

    @Query("SELECT * FROM user")
    suspend fun getAllUsers(): List<User>
}
