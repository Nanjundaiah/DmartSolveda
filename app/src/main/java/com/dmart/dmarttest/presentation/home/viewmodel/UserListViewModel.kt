package com.dmart.dmarttest.presentation.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem
import com.dmart.dmarttest.domain.usecase.GetRemoteUserListUseCase
import com.dmart.dmarttest.domain.util.APIResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UserListUiState {
    object Loading : UserListUiState()
    data class Success(val users: List<RemoteUserListItem>) : UserListUiState()
    data class Error(val message: String) : UserListUiState()
    object Empty : UserListUiState()
}


@HiltViewModel
class UserListViewModel @Inject constructor(
    private val getRemoteUserListUseCase: GetRemoteUserListUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow<UserListUiState>(UserListUiState.Loading)
    val uiState: StateFlow<UserListUiState> = _uiState

    init {
        fetchUsers()
    }

    fun fetchUsers() {
        viewModelScope.launch {
            getRemoteUserListUseCase.invoke().collect { result ->
                _uiState.value = when (result) {
                    is APIResult.Loading -> UserListUiState.Loading
                    is APIResult.Success -> {
                        if (result.data.isEmpty()) UserListUiState.Empty
                        else UserListUiState.Success(result.data)
                    }
                    is APIResult.Error -> UserListUiState.Error(result.message ?: "Unknown error")
                }
            }
        }
    }
}
