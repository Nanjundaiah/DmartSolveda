package com.dmart.dmarttest.navigation.navgraph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.dmart.dmarttest.presentation.home.screens.HomeScreen
import com.dmart.dmarttest.navigation.routes.Routes
import com.dmart.dmarttest.presentation.login.screens.LoginScreen
import com.dmart.dmarttest.presentation.register.screens.RegisterScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),

) {
    NavHost(
        navController = navController,
        startDestination = Routes.HomeScreen.route
    ) {
        composable(Routes.LoginScreen.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Routes.Register.route) },
                onLoginSuccess =  { navController.navigate(Routes.HomeScreen.route) {
                    popUpTo(Routes.LoginScreen.route) { inclusive = true }
                }
                }
            )
        }

        composable (Routes.Register.route){
            RegisterScreen(

                onRegisterClick = {navController.navigate(Routes.HomeScreen.route){
                    popUpTo(Routes.Register.route) { inclusive = true }
                } },
                onNavigateToLogin = {navController.popBackStack()}

            )
        }

        composable(Routes.HomeScreen.route) {
            HomeScreen(
                onLogOut = {navController.navigate(Routes.LoginScreen.route){
                    popUpTo(Routes.HomeScreen.route)  { inclusive = true }
                }
                }
            )
        }

    }
}
