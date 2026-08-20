package com.sam.roomdatabase_r.day1_room

import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.launch
import kotlin.time.Clock

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
): ViewModel() {
//    private val _users = MutableStateFlow<List<User>>(emptyList())
//    val users: StateFlow<List<User>> = _users.asStateFlow()
//    val users = userRepository.getAllUsersFlow()
    val users = userRepository.getAllUsersWithAadharCard()
    fun insertUser(
        id: Long? = null,
        username: String,
        email: String,
        fullName: String,
        city: String,
        aadharId: String
    ) {
        viewModelScope.launch {
            if (id == null) {
                val userId = userRepository.insertUser(
                    username,
                    email,
                    fullName,
                    Address(city)
                )
                userRepository.insertAadharCard(AadharCard(id = aadharId, userId = userId))
            } else {
                val user = User(
                    id = id,
                    username = username,
                    email = email,
                    fullName = fullName,
                    address = Address(city),
                    createdAt = Clock.System.now()
                )
                userRepository.insertUser(user)
            }
        }
    }

    fun deleteUser(user: User) {
        viewModelScope.launch {
            userRepository.deleteUser(user)
        }
    }

    fun insertAadharCard(aadharCard: AadharCard){
        viewModelScope.launch {
            userRepository.insertAadharCard(aadharCard)

        }
    }

    fun getAllUsersWithAadharCard(){
        viewModelScope.launch {
            userRepository.getAllUsersWithAadharCard()
        }
    }


//    fun insertUser(user: User){
//        viewModelScope.launch {
//            userRepository.insertUser(user)
//        }
//    }

//    fun getAllUsers(){
//        viewModelScope.launch {
//            val users = userRepository.getAllUsers()
//            _users.value = users
//        }
//    }

}