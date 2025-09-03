package com.dmart.dmarttest.domain.repository

import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem
import com.dmart.dmarttest.domain.util.APIResult
import kotlinx.coroutines.flow.Flow

interface UserListRepository {
    fun getUsers(): Flow<APIResult<List<RemoteUserListItem>>>
}