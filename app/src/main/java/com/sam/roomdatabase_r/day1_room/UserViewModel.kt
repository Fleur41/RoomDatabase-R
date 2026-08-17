package com.sam.roomdatabase_r.day1_room

import android.util.Log
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
): ViewModel() {
    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users.asStateFlow()
    fun insertUser(
        username: String,
        email: String,
        fullName: String
    ) {
        viewModelScope.launch {
            userRepository.insertUser(username, email, fullName)
        }
    }

    fun getAllUsers(){
        viewModelScope.launch {
            val users = userRepository.getAllUsers()
            _users.value = users
        }
    }

}