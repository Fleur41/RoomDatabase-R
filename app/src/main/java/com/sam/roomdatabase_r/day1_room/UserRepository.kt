package com.sam.roomdatabase_r.day1_room

import android.util.Log
import androidx.lifecycle.viewmodel.compose.viewModel
import javax.inject.Inject
import kotlin.random.Random

class UserRepository @Inject constructor(
    private val userDatabase: UserDatabase
) {
    suspend fun insertUser(
        username: String,
        email: String,
        fullName: String
    ){
        val user = User(username = username, email = email, fullName = fullName)
        val userId = userDatabase.userDao.insertUser(user)
        Log.d("TAG", "User inserted with id: $userId")
    }

    suspend fun getAllUsers(): List<User> {
        return userDatabase.userDao.getAllUsers()
    }


}