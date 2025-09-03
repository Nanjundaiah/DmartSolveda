package com.dmart.dmarttest.domain.usecase

import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem
import com.dmart.dmarttest.domain.repository.UserListRepository
import com.dmart.dmarttest.domain.util.APIResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRemoteUserListUseCase @Inject constructor(
    private val repository: UserListRepository
) {
    operator fun invoke(): Flow<APIResult<List<RemoteUserListItem>>> {
        return repository.getUsers()
    }
}
