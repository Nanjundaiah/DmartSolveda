package com.dmart.dmarttest.presentation.login.viewmodel

import android.content.Context
import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmart.dmarttest.data.prefernces.AppSharedPreferences
import com.dmart.dmarttest.domain.model.User
import com.dmart.dmarttest.domain.usecase.InsertNewUserCase
import com.dmart.dmarttest.domain.usecase.LoginUseCase
import com.dmart.dmarttest.domain.usecase.SignInWithGoogleUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val userName: String?) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUserUseCase: LoginUseCase,
    private val insertUser: InsertNewUserCase,
    private val googleUseCase: SignInWithGoogleUseCase,
    private val appSharedPref : AppSharedPreferences
) : ViewModel() {

    var loginState by mutableStateOf<LoginUiState>(LoginUiState.Idle)

    fun login(email: String, password: String) {
        viewModelScope.launch {

            when {
                email.isBlank() || password.isBlank() -> {
                    loginState =   LoginUiState.Error("Please enter email address and password")
                    return@launch
                }
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    loginState =  LoginUiState.Error("Please enter a valid email address")
                    return@launch
                }
                else -> {
                    loginState = LoginUiState.Loading
                    try {
                        val user = loginUserUseCase(email, password)
                        loginState = if (user != null) {
                            appSharedPref.keepSignedIn(true)
                            LoginUiState.Success(user.name)
                        } else {
                            LoginUiState.Error("Invalid email or password")
                        }
                    } catch (e: Exception) {
                        loginState = LoginUiState.Error(e.localizedMessage ?: "Unknown error")
                    }
                }
            }


        }
    }

    suspend fun signInWithGoogle(context: Context): User? {
        loginState = LoginUiState.Loading
        return try {
            val user: User? = googleUseCase(context)
            if(user == null)  loginState = LoginUiState.Idle
            user
        } catch (e: Exception) {
            loginState = LoginUiState.Error("Google sign-in failed")
            null
        }
    }


    fun insertGoogleNewUser(name: String, mail: String, password: String) {
        viewModelScope.launch {
            loginState = LoginUiState.Loading
            try {
                insertUser.invoke(User(0, name, mail, password))
                appSharedPref.keepSignedIn(true)
                loginState = LoginUiState.Success(name)
            } catch (e: Exception) {
                loginState = LoginUiState.Error("Google sign-in failed")
            }
        }
    }

    fun resetState() {
        loginState = LoginUiState.Idle
    }

}

