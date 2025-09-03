package com.dmart.dmarttest.domain.usecase

import com.dmart.dmarttest.domain.model.User
import com.dmart.dmarttest.domain.repository.AuthRepository
import javax.inject.Inject

class InsertNewUserCase @Inject constructor(private val registerRepo : AuthRepository) {
    suspend operator  fun  invoke(newUser: User) = registerRepo.insertNewUser(newUser)
}