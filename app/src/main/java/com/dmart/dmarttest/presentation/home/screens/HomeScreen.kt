package com.dmart.dmarttest.presentation.home.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.dmart.dmarttest.components.NetworkStatusBanner
import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem
import com.dmart.dmarttest.domain.util.ConnectivityViewModel
import com.dmart.dmarttest.presentation.home.viewmodel.UserListUiState
import com.dmart.dmarttest.presentation.home.viewmodel.UserListViewModel
import com.dmart.dmarttest.presentation.login.viewmodel.SessionManagerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: UserListViewModel = hiltViewModel(),
    sessionViewModel: SessionManagerViewModel = hiltViewModel(),
    connectivityViewModel: ConnectivityViewModel = hiltViewModel(),
    onLogOut: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val isSignedIn by sessionViewModel.isSignedIn.collectAsState()

    LaunchedEffect(isSignedIn) {
        if (!isSignedIn) onLogOut()
    }

    Scaffold(
        topBar = {
            NetworkStatusBanner(connectivityViewModel)
            TopAppBar(
                title = { Text("Home") },
                actions = {
                    IconButton(onClick = {
                        sessionViewModel.logout()
                        onLogOut()
                    }) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Logout"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when (uiState) {
                is UserListUiState.Loading -> CircularProgressIndicator()

                is UserListUiState.Success -> {
                    val users = (uiState as UserListUiState.Success).users
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color.White),
                        contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(users) { user ->
                            UserCard(user)
                        }
                    }
                }


                is UserListUiState.Empty -> {
                    Text(text = "No users found")
                }

                is UserListUiState.Error -> {
                    Text(
                        text = (uiState as UserListUiState.Error).message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}


@Composable
fun UserCard(user: RemoteUserListItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth().padding(5.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Name: ${user.name}")
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Email: ${user.email}")
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Phone: ${user.phone ?: "N/A"}")
        }
    }
}
