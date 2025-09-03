package com.dmart.dmarttest.data.local.model.onlinepost

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_list")
data class RemoteUserListItem(
    @Embedded val address: Address,
    @Embedded(prefix = "company_") val company: Company,
    val email: String,
    @PrimaryKey val id: Int,
    val name: String,
    val phone: String,
    val username: String,
    val website: String
)