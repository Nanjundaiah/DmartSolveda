package com.dmart.dmarttest.di

import com.dmart.dmarttest.data.remote.service.GoogleAuthService
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideGoogleAuthService(firebaseAuth: FirebaseAuth): GoogleAuthService {
        return GoogleAuthService(firebaseAuth)
    }
}