
package com.dmart.dmarttest.presentation.register.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmart.dmarttest.domain.model.User
import com.dmart.dmarttest.domain.usecase.GetUserByEmailUseCase
import com.dmart.dmarttest.domain.usecase.InsertNewUserCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class RegisterUiState {
    object Idle : RegisterUiState()
    object Loading : RegisterUiState()
    data class Success(val message: String) : RegisterUiState()
    data class Error(val message: String) : RegisterUiState()
}

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val insertUser: InsertNewUserCase,
    private val getUser : GetUserByEmailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<RegisterUiState>(RegisterUiState.Idle)
    val uiState: StateFlow<RegisterUiState> = _uiState

    fun insertNewUser(name: String, mail: String, password: String) {
        viewModelScope.launch {

            when {
               name.isBlank() || mail.isBlank() || password.isBlank() -> {
                   _uiState.value = RegisterUiState.Error("All fields are required!")
                    return@launch
                }
                !Patterns.EMAIL_ADDRESS.matcher(mail).matches() -> {
                    _uiState.value = RegisterUiState.Error("Please enter a valid email address")
                    return@launch
                }
                else -> {
                    _uiState.value = RegisterUiState.Loading
                    try {
                        val existing = getUser.invoke(mail)
                        if(existing == null){
                            insertUser(User(0, name, mail, password))
                            _uiState.value = RegisterUiState.Success("User registered successfully")
                        }else{
                            _uiState.value = RegisterUiState.Success("User already existed!")
                        }

                    } catch (e: Exception) {
                        _uiState.value = RegisterUiState.Error(
                            e.message.toString()
                        )
                    }
                }
            }

        }
    }

    fun resetState() {
        _uiState.value = RegisterUiState.Idle
    }

}

