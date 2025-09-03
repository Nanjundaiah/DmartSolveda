package com.dmart.dmarttest.domain.usecase

import com.dmart.dmarttest.domain.model.User
import com.dmart.dmarttest.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val authRepository : AuthRepository) {
    suspend operator fun invoke(email:String, password:String) : User?{
        return authRepository.loginUser(email, password)
    }
}