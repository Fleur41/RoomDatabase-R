package com.sam.roomdatabase_r.day1_room

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Instant

class UserRepository @Inject constructor(
    private val userDatabase: UserDatabase
) {
    suspend fun insertUser(
        username: String,
        email: String,
        fullName: String,
        address: Address
    ): Long{
        val user = User(
            username = username,
            email = email,
            fullName = fullName,
            address = address,
            createdAt = Clock.System.now()
        )
        val userId = userDatabase.userDao.insertUser(user)
        Log.d("TAG", "User inserted with id: $userId")
        return userId
    }

    suspend fun insertUser(user: User){
        val userId = userDatabase.userDao.insertUser(user)
        Log.d("TAG", "User inserted with id: $userId")
    }

    suspend fun getAllUsers(): List<User> {
        return userDatabase.userDao.getAllUsers()
    }

    fun getAllUsersFlow(): Flow<List<User>> {
        return userDatabase.userDao.getAllUsersFlow()
    }

    suspend fun deleteUser(user: User): Int{
        return userDatabase.userDao.deleteUser(user)
    }


    suspend fun insertAadharCard(aadharCard: AadharCard){
        return userDatabase.aadharCardDao.upsertAadharCard(aadharCard)
    }

    fun getAllUsersWithAadharCard(): Flow<List<UserAndAadharCard>>{
        return userDatabase.userDao.getAllUsersWithAadharCard()
    }
}

