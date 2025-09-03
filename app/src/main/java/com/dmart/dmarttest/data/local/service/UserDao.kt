package com.dmart.dmarttest.data.local.service

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.dmart.dmarttest.data.local.model.UserEntity
import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem
import com.dmart.dmarttest.domain.model.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert
    suspend fun insertNewUser(userEntity: UserEntity)

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): User?

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRemoteList(list : List<RemoteUserListItem>)

    @Query("SELECT * FROM remote_list")
     fun getRemoteList(): Flow<List<RemoteUserListItem>>

}