package com.example.recetario.composable

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recetario.navigation.Routes

import com.example.recetario.screens.LoginApp
import com.example.recetario.screens.HomeScreen
import com.example.recetario.screens.RegisterScreen
import com.example.recetario.screens.ForgotPasswordScreen
import com.example.recetario.screens.RecipeListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNav() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ){
        composable(Routes.LOGIN){
            LoginApp(
                onGoRegister = {navController.navigate(Routes.REGISTER)},
                onGoForgot = { navController.navigate(Routes.FORGOT) },
                onLoginSuccess = {navController.navigate(Routes.HOME) }
            )
        }
        composable(Routes.REGISTER) {
            RegisterScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.FORGOT) {
            ForgotPasswordScreen(onBack = { navController.popBackStack() })
        }
        /*composable(Routes.HOME) { HomeScreen(onBack = { navController.popBackStack() }) }*/

        composable(Routes.HOME) {
            HomeScreen(
                onBack = { navController.popBackStack() },
                onNavigateToNutricion = { total ->
                    navController.navigate("nutricio/$total")
                },

                // ✅ nuevas navegaciones para el menú
                onNavigateToPerfil = { navController.navigate(Routes.REGISTER) },
                onNavigateToLogin = { navController.navigate(Routes.LOGIN) },
                onNavigateToList = { navController.navigate(Routes.LIST) }
            )
        }

        // ✅ Nueva pantalla: Listado de Calorías
        composable(Routes.LIST) {
            RecipeListScreen(
                onBack = { navController.popBackStack() },
                onNavigateToLogin = { navController.navigate(Routes.LOGIN) }
            )
        }
    }
}
