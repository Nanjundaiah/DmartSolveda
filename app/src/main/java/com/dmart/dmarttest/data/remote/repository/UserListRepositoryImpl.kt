package com.dmart.dmarttest.data.remote.repository

import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem
import com.dmart.dmarttest.data.local.service.UserDao
import com.dmart.dmarttest.data.remote.service.ApiService
import com.dmart.dmarttest.domain.repository.UserListRepository
import com.dmart.dmarttest.domain.util.APIResult
import com.dmart.dmarttest.domain.util.NetworkConnectivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UserListRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val dao: UserDao,
    private val networkConnectivity : NetworkConnectivity
): UserListRepository {

    override fun getUsers(): Flow<APIResult<List<RemoteUserListItem>>> = flow {
        emit(APIResult.Loading)
        try {
            val connected = networkConnectivity.isConnected.first()
            if (connected) {
                val response = apiService.getRemoteUsers()
                withContext(Dispatchers.IO) {
                    dao.insertRemoteList(response)
                }
            }

            dao.getRemoteList().collect { list ->
                emit(APIResult.Success(list))
            }

        } catch (e: Exception) {
            emit(APIResult.Error(e.message ?: "Unknown error"))
        }
    }
}
