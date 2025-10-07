package com.example.recetario.auth

data class LoginResult (
    val ok: Boolean,
    val mensaje: String? = null,
    val usuario: Usuario? = null
)

data class Usuario(val correo: String, val nombre: String, val password: String)

interface AuthRepository {
    fun autenticar (correo: String, password: String): LoginResult
}