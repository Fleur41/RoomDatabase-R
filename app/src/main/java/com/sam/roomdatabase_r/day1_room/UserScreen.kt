package com.sam.roomdatabase_r.day1_room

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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(
    userViewModel: UserViewModel = hiltViewModel()
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var showInsertUserUi by remember { mutableStateOf(false) }
    val users by userViewModel.users.collectAsState()

    LaunchedEffect(Unit) {
        userViewModel.getAllUsers()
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
                .padding(innerPadding),

        ) {
            UserList(
                modifier = Modifier.weight(1f),
                users = users,
                onInsertUserClick = {
                    showInsertUserUi = true
                }
            )
            AnimatedVisibility(visible = showInsertUserUi) {
                HorizontalDivider()
                Spacer(modifier = Modifier.height(4.dp))
                InsertUser(
                    modifier = Modifier.fillMaxWidth(),
                    username = username,
                    onUsernameChange = { username = it },
                    email = email,
                    onEmailChange = { email = it },
                    fullName = fullName,
                    onFullNameChange = { fullName = it },
                    onSaveUser = {
                        userViewModel.insertUser(username, email, fullName)
                        userViewModel.getAllUsers()
                    },
                    onCancel = {
                        showInsertUserUi = false
                    }
                )
            }

        }
    }
}


@Composable
fun UserList(
    modifier: Modifier = Modifier,
    users: List<User>,
    onInsertUserClick: () -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(8.dp),
    ) {
        items(users){ user ->
            UserCard(
                modifier = Modifier.fillMaxWidth(),
                user = user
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
    onSaveUser: () -> Unit,
    onCancel: () -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        TextField(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            value = username,
            onValueChange = { onUsernameChange(it) },
            placeholder = { Text("Enter your username") },
            singleLine = true
        )

        TextField(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            value = email,
            onValueChange = { onEmailChange(it) },
            placeholder = { Text("Enter your email") },
            singleLine = true
        )

        TextField(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            value = fullName,
            onValueChange = { onFullNameChange(it) },
            placeholder = { Text("Enter your fullName") },
            singleLine = true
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
fun UserCard(
    modifier: Modifier = Modifier,
    user: User
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "User Id: ${user.id}")
            Text(text = "Username: ${user.username}")
        }
    }
}