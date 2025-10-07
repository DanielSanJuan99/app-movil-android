package com.example.recetario.auth

class LoginViewModel (private val repo: AuthRepository) {
    fun login(correo: String, password: String): LoginResult {
        if (correo.isBlank() || password.isBlank()) {
            return LoginResult(false, "Correo o contraseña vacíos")
        }
        return repo.autenticar(correo, password)
    }
}