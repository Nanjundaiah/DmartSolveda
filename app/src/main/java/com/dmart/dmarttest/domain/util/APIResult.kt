package com.dmart.dmarttest.domain.util


sealed class APIResult<out T> {
    object Loading : APIResult<Nothing>()
    data class Success<T>(val data: T) : APIResult<T>()
    data class Error(val message: String) : APIResult<Nothing>()
}
