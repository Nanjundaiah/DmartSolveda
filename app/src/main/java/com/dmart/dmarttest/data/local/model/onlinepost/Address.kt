package com.dmart.dmarttest.data.local.model.onlinepost

import androidx.room.Embedded

data class Address(
    val city: String,
    @Embedded(prefix = "geo_") val geo: Geo,
    val street: String,
    val suite: String,
    val zipcode: String
)