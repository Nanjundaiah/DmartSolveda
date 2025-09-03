package com.dmart.dmarttest.data.remote.service

import com.dmart.dmarttest.domain.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class GoogleAuthService @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {
    suspend fun signInWithGoogle(idToken: String): Result<User> {
        return try {
            val credential = GoogleAuthProvider.getCredential(idToken, null)
            val authResult = firebaseAuth.signInWithCredential(credential).await()
            val firebaseUser = authResult.user
            val user = User(0, firebaseUser?.displayName, firebaseUser?.email, "")
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}