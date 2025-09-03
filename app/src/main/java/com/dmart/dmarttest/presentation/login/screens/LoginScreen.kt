package com.dmart.dmarttest.presentation.login.screens


import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.dmart.dmarttest.R
import com.dmart.dmarttest.components.AppCheckbox
import com.dmart.dmarttest.components.AppTextField
import com.dmart.dmarttest.presentation.login.viewmodel.LoginUiState
import com.dmart.dmarttest.presentation.login.viewmodel.LoginViewModel
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel = hiltViewModel(),
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var keepSignedIn by remember { mutableStateOf(false) }
    val loginState = loginViewModel.loginState

    LaunchedEffect(loginState) {
        when (loginState) {
            is LoginUiState.Success -> {
                Toast.makeText(
                    context,
                    "Welcome, ${loginState.userName}!",
                    Toast.LENGTH_SHORT
                ).show()
                onLoginSuccess()
                loginViewModel.resetState()
            }

            is LoginUiState.Error -> {
                Toast.makeText(
                    context,
                    loginState.message,
                    Toast.LENGTH_SHORT
                ).show()
                loginViewModel.resetState()
            }

            else -> Unit
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Login", fontSize = 24.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(16.dp))

            AppTextField(
                value = email,
                onValueChange = { email = it },
                label = "User Email",
                leadingIcon = Icons.Filled.Email
            )

            Spacer(modifier = Modifier.height(15.dp))

            AppTextField(
                value = password,
                isPassword = true,
                onValueChange = { password = it },
                label = "Password",
                leadingIcon = Icons.Filled.Lock
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                AppCheckbox(
                    label = "Keep SignedIn",
                    checked = keepSignedIn,
                    onCheckedChange = { keepSignedIn = it }
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    loginViewModel.login(email, password) },
                enabled = loginState !is LoginUiState.Loading
            ) {
                Text("Login")
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                "Don't have an account? Register",
                color = Color.Black,
                modifier = Modifier.clickable { onNavigateToRegister() }
            )

            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier
                    .wrapContentWidth()
                    .clickable {
                        coroutineScope.launch {
                            val googleUser = loginViewModel.signInWithGoogle(context)
                            if(googleUser != null){
                                loginViewModel.insertGoogleNewUser(
                                    googleUser.name ?: "",
                                    googleUser.email ?: "",
                                    googleUser.password
                                )
                            }

                        }
                    }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.google_logo),
                    contentDescription = "Google logo",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text("SignIn with Google", color = Color.Black)
            }
        }

        if (loginState is LoginUiState.Loading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color.Black)
            }
        }
    }
}
