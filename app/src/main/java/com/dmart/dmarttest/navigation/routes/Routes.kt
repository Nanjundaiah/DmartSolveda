package com.dmart.dmarttest.navigation.routes

sealed class Routes(val route : String) {

    object LoginScreen : Routes("login")
    object Register : Routes("register")
    object HomeScreen : Routes("home")

}