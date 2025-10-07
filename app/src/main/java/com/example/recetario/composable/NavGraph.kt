package com.example.recetario.composable

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recetario.navigation.Routes

/** Pantallas a navegar*/
import com.example.recetario.screens.*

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
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToReceta = {recetaId ->
                    navController.navigate(Routes.RECETA_DETAIL_SCREEN(recetaId))
                },
                onNavigateToCreate = {
                    navController.navigate(Routes.NEW_RECETA)
                }
            )
        }
        composable(
            route = Routes.RECETA_DETAIL,
            arguments = listOf(
                navArgument("recetaId") { type = NavType.IntType } // Es un argumento obligatorio
            )
        ) { backStackEntry ->
            val recetaId = backStackEntry.arguments?.getInt("recetaId")!!
            DescRecetaScreen(
                navController = navController,
                recetaId = recetaId
            )
        }
        composable(
            route = Routes.RECETA,
            arguments = listOf(
                navArgument("recetaId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val recetaId = backStackEntry.arguments?.getInt("recetaId")
            val finalRecetaId = if (recetaId == -1) null else recetaId
            RecetaScreen(
                navController = navController,
                recetaId = finalRecetaId
            )
        }
    }
}
