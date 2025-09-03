package com.dmart.dmarttest.data.local.repository

import com.dmart.dmarttest.data.local.service.UserDao
import com.dmart.dmarttest.data.local.model.toEntity
import com.dmart.dmarttest.data.remote.service.GoogleAuthService
import com.dmart.dmarttest.domain.model.User
import com.dmart.dmarttest.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val dao: UserDao,
    private val googleAuthService: GoogleAuthService
) : AuthRepository {
    override suspend fun insertNewUser(user: User) {
       dao.insertNewUser(user.toEntity())
    }

    override suspend fun loginUser(email: String, password: String): User? {
       return dao.login(email,password)
    }

    override suspend fun signInWithGoogle(idToken: String): User {
        return googleAuthService.signInWithGoogle(idToken).getOrThrow()
    }

    override suspend fun getUserByEmail(mail: String): User? {
        return dao.getUserByEmail(mail)
    }

}