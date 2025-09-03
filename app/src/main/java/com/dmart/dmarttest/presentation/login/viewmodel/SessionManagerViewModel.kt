package com.dmart.dmarttest.presentation.login.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmart.dmarttest.data.prefernces.AppSharedPreferences
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SessionManagerViewModel @Inject constructor(
    private val appSharedPref : AppSharedPreferences,
    private val firebaseAuth : FirebaseAuth
) : ViewModel() {
    private val _isSignedIn = MutableStateFlow(false)
    val isSignedIn: StateFlow<Boolean> = _isSignedIn

    init {
        viewModelScope.launch {
            appSharedPref.isSignedIn().collect { status ->
                _isSignedIn.value = status
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            firebaseAuth.signOut()
            appSharedPref.clearData()
        }
    }
}