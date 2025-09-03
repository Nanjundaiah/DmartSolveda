package com.dmart.dmarttest.domain.repository

import com.dmart.dmarttest.domain.model.User

interface AuthRepository {
    suspend fun insertNewUser(user: User)
    suspend fun loginUser(email:String, password : String): User?
    suspend fun signInWithGoogle(idToken: String): User

    suspend fun getUserByEmail(mail : String): User?



}