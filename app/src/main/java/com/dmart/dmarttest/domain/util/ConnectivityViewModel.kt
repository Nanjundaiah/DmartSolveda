package com.dmart.dmarttest.domain.util

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ConnectivityViewModel @Inject constructor(
    networkMonitor: NetworkConnectivity
) : ViewModel() {
    val isConnected = networkMonitor.isConnected
}
