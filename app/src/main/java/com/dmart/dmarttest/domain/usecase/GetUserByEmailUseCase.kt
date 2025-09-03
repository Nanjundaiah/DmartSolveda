package com.dmart.dmarttest.domain.usecase

import com.dmart.dmarttest.domain.repository.AuthRepository
import javax.inject.Inject

class GetUserByEmailUseCase @Inject constructor(
    private val authRepo : AuthRepository
) {
    suspend operator  fun  invoke(mail:String) = authRepo.getUserByEmail(mail)
}