package com.dmart.dmarttest.data.remote.service

import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getRemoteUsers(): List<RemoteUserListItem>
}