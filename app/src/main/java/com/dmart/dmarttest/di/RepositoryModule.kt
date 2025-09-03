package com.dmart.dmarttest.di

import com.dmart.dmarttest.data.local.repository.AuthRepositoryImpl
import com.dmart.dmarttest.data.remote.repository.UserListRepositoryImpl
import com.dmart.dmarttest.domain.repository.AuthRepository
import com.dmart.dmarttest.domain.repository.UserListRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindListRepository(
        impl: UserListRepositoryImpl
    ): UserListRepository
}