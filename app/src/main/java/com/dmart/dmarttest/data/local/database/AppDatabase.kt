package com.dmart.dmarttest.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.dmart.dmarttest.data.local.service.UserDao
import com.dmart.dmarttest.data.local.model.UserEntity
import com.dmart.dmarttest.data.local.model.onlinepost.RemoteUserListItem

@Database(entities = [UserEntity::class, RemoteUserListItem::class], version = 1,exportSchema = false)
abstract  class AppDatabase : RoomDatabase() {
    abstract  fun useDao() : UserDao
}