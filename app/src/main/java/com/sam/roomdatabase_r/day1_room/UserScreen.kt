package com.sam.roomdatabase_r.day1_room

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(
    viewModel: UserViewModel = hiltViewModel()
) {
    val scrollState = rememberScrollState()
    var id by remember { mutableStateOf<Long?>(null) }
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var aadharCardNumber by remember { mutableStateOf("") }
    var showInsertUserUi by remember { mutableStateOf(false) }
    var isUsernameError by remember { mutableStateOf(false) }
    var isEmailError by remember { mutableStateOf(false) }
    var isFullNameError by remember { mutableStateOf(false) }
    var isCityError by remember { mutableStateOf(false) }
    var isAadharCardNumberError by remember { mutableStateOf(false) }
    val users by viewModel.users.collectAsState(emptyList())

//    LaunchedEffect(Unit) {
//        userViewModel.getAllUsers()
//    }
    fun clearData(){
        id = null
        username = ""
        email = ""
        fullName = ""
        city = ""
        showInsertUserUi = false
    }

    fun clearErrors(){
        isUsernameError = false
        isEmailError = false
        isFullNameError = false
        isCityError = false
        isAadharCardNumberError = false
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "UserScreen") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
        ) {
            UserList(
                modifier = Modifier.weight(1f),
                users = users,
                onInsertUserClick = {
                    showInsertUserUi = true
                },
                onEditClick = { user ->
                    // Handle edit action
                    id = user.user.id
                    username = user.user.username
                    email = user.user.email
                    fullName = user.user.fullName
                    showInsertUserUi = true
                },
                onDeleteClick = { user ->
                    // Handle delete action
                    viewModel.deleteUser(user.user)
                }
            )
            AnimatedVisibility(visible = showInsertUserUi) {
                HorizontalDivider()
                Spacer(modifier = Modifier.height(4.dp))
                InsertUser(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 5.dp),
                    username = username,
                    onUsernameChange = { username = it },
                    email = email,
                    onEmailChange = { email = it },
                    fullName = fullName,
                    onFullNameChange = { fullName = it },
                    city = city,
                    aadharCardNumber = aadharCardNumber,
                    onAadharCardNumberChange = { aadharCardNumber = it },
                    onCityChange = { city = it },
                    isUsernameError = isUsernameError,
                    isEmailError = isEmailError,
                    isFullNameError = isFullNameError,
                    isCityError = isCityError,
                    isAadharCardNumberError = isAadharCardNumberError,
                    onSaveUser = {
                        clearErrors()
                        if (username.isBlank()) isUsernameError = true
                        if (email.isBlank()) isEmailError = true
                        if (fullName.isBlank()) isFullNameError = true
                        if (city.isBlank()) isCityError = true
                        if (aadharCardNumber.isBlank()) isAadharCardNumberError = true

                        if (isUsernameError || isEmailError || isFullNameError || isCityError || isAadharCardNumberError) return@InsertUser
                        viewModel.insertUser(id, username, email, fullName, city, aadharCardNumber)
                        clearData()
                    },
                    onCancel = {
                        clearData()
//                        showInsertUserUi = false
                    }
                )
            }

        }
    }
}


@Composable
fun UserList(
    modifier: Modifier = Modifier,
    users: List<UserAndAadharCard>,
    onInsertUserClick: () -> Unit,
    onEditClick: (UserAndAadharCard) -> Unit,
    onDeleteClick: (UserAndAadharCard) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(8.dp),
    ) {
        items(users){ user ->
            UserCard(
                modifier = Modifier.fillMaxWidth(),
                user = user,
                onEditClick = onEditClick,
                onDeleteClick = onDeleteClick
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(onClick = {onInsertUserClick()}){
                    Text(text = "Insert User")
                }
            }

        }
    }

}

@Composable
fun InsertUser(
    modifier: Modifier = Modifier,
    username: String,
    onUsernameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    fullName: String,
    onFullNameChange: (String) -> Unit,
    city: String,
    aadharCardNumber: String,
    onAadharCardNumberChange: (String) -> Unit,
    onCityChange: (String) -> Unit,
    isUsernameError: Boolean,
    isEmailError: Boolean,
    isFullNameError: Boolean,
    isCityError: Boolean,
    isAadharCardNumberError: Boolean,
    onSaveUser: () -> Unit,
    onCancel: () -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        MyTextField(
            value = username,
            onValueChange = onUsernameChange,
            placeholderText = "Enter your username",
            isError = isUsernameError,
            supportingText = "Please enter your username"

        )

        MyTextField(
            value = email,
            onValueChange = onEmailChange,
            placeholderText = "Enter your email",
            isError = isEmailError,
            supportingText = "Please enter your email"
        )

        MyTextField(
            value = fullName,
            onValueChange = onFullNameChange,
            placeholderText = "Enter your full name",
            isError = isFullNameError,
            supportingText = "Please enter your full name"
        )

        MyTextField(
            value = city,
            onValueChange = onCityChange,
            placeholderText = "Enter your city",
            isError = isCityError,
            supportingText = "Please enter your city"
        )

        MyTextField(
            value = aadharCardNumber,
            onValueChange = onAadharCardNumberChange,
            placeholderText = "Enter your Aadhar card number",
            isError = isAadharCardNumberError,
            supportingText = "Please enter your Aadhar card number"
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ){
            Button(onClick = { onSaveUser() }) {
                Text(text = "Save User")
            }

            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { onCancel() }) {
                Text(text = "Cancel")
            }
        }
    }
}

@Composable
fun MyTextField(
    modifier: Modifier = Modifier
        .padding(horizontal = 16.dp)
        .fillMaxWidth(),
    value: String,
    onValueChange:(String) -> Unit,
    placeholderText: String,
    isError: Boolean,
    supportingText: String

) {
    TextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(text = placeholderText) },
        singleLine = true,
        isError = isError,
        supportingText = {
            if (isError) {
                Text(text = supportingText)
            }
        }
    )

}
@Composable
fun UserCard(
    modifier: Modifier = Modifier,
    user: UserAndAadharCard,
    onEditClick: (UserAndAadharCard) -> Unit,
    onDeleteClick: (UserAndAadharCard) -> Unit,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
    ) {
        // 1. The main horizontal container
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically // Centers icons vertically relative to the text
        ) {
            // 2. The Text section: weight(1f) pushes the icons to the far right
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) { val createdAt = user.user.createdAt
                Text(text = "User Id: ${user.user.id}")
                Text(text = "Username: ${user.user.username}")
                Text(text = "Username: ${user.user.address.city}")
                Text(text = "CreatedAt: ${user.user.createdAt}")
                Log.d("TAG", "createdAt: $createdAt ")
                Text(text = "Aadhar id: ${user.aadharCard?.id}")
            }

            // 3. The Icon section: Use a Row to put them side-by-side
//            Row(
//                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement = Arrangement.spacedBy(4.dp) // Optional: small gap between icons
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(onClick = { onEditClick(user) }) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit"
                    )
                }
                IconButton(onClick = { onDeleteClick(user) }) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete"
                    )
                }
            }
        }
    }
}