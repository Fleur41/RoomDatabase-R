package com.sam.roomdatabase_r.day1_room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow


@Dao
interface UserDao {
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
    @Upsert
    suspend fun insertUser(user: User): Long

    @Query("SELECT * FROM user")
    suspend fun getAllUsers(): List<User>

    @Query("SELECT * FROM user")
    fun getAllUsersFlow(): Flow<List<User>>

    @Delete
    suspend fun deleteUser(user: User): Int

    @Query("DELETE FROM user WHERE id = :userId")
    suspend fun deleteUser(userId: Long): Int

    @Query("SELECT * FROM user")
    fun getAllUsersWithAadharCard(): Flow<List<UserAndAadharCard>>

}

