package com.dmart.dmarttest.data.local.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.dmart.dmarttest.domain.model.User

@Entity(tableName = "users",
    indices = [Index(value = ["email"], unique = true)]
    )

data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    val name : String?,
    val email : String?,
    val password : String
)

fun User.toEntity() = UserEntity(id,name,email,password)
