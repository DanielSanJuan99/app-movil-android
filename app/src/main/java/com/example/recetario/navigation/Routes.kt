package com.example.recetario.navigation

object Routes {
    const val LOGIN = "login"                       // Ruta de Inicio Sesión
    const val REGISTER = "register"                 // Ruta de Registro
    const val FORGOT = "forgot"                     // Ruta de Olvido Constraseña
    const val HOME = "home"                         // Ruta de Home/Inicio
    const val RECETA = "receta?recetaId={recetaId}" // Ruta de Receta/sin parametro"
    const val NEW_RECETA = "receta?recetaId=-1"     // Ruta de Receta/con parametro
    fun RECETA_EDITION(recetaId: Int) = "receta?recetaId=$recetaId"
    const val RECETA_DETAIL = "receta_detail/{recetaId}"
    fun RECETA_DETAIL_SCREEN(recetaId: Int) = "receta_detail/$recetaId"
}