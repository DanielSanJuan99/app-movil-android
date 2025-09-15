package com.example.recetario.utils

import android.util.Patterns

object RegisterHelper {

    // Variable global en el archivo (antes de cualquier función o @Composable)
    val registros = mutableListOf<Map<String, String>>()



    data class ValidationResult(
        val ok: Boolean,
        val errores: List<String> = emptyList()
    )

    data class LoginResult(
        val ok: Boolean,
        val mensaje: String? = null,
        val usuario: Map<String, String>? = null
    )


    /** Función genérica para validar datos */
    fun validarRegistro(
        nombre: String,
        correo: String,
        password: String,
        pais: String
    ): ValidationResult {
        val errores = mutableListOf<String>()

        if (nombre.isBlank()) errores += "El nombre es obligatorio."

        if (correo.isBlank()) {
            errores += "El correo es obligatorio."
        } else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            errores += "El correo no tiene un formato válido."
        } else if (registros.any { it["correo"] == correo }) {
            errores += "El correo ya está registrado."
        }

        if (password.isBlank()) {
            errores += "La contraseña es obligatoria."
        } else if (password.length < 6) {
            errores += "La contraseña debe tener al menos 6 caracteres."
        }

        if (pais.isBlank()) errores += "Selecciona un país."

        return if (errores.isEmpty()) ValidationResult(true) else ValidationResult(false, errores)
    }


    /** Función genérica para guardar datos */
    fun guardarRegistro(nombre: String, correo: String, password: String, pais: String, noticias: Boolean, ofertas: Boolean) : ValidationResult{

        val validacion = validarRegistro(nombre, correo, password, pais)

        if (!validacion.ok) return validacion


        val registro = mapOf(
            "nombre" to nombre,
            "correo" to correo,
            "password" to password,
            "pais" to pais,
            "recibeNoticias" to noticias.toString(),
            "recibeOfertas" to ofertas.toString()
        )
        registros.add(registro)

        return ValidationResult(true)
    }



    /**
     * Autentica por correo y password contra 'registros'.
     * Normaliza el correo (trim y lowercase).
     */
    fun autenticar(correo: String, password: String): LoginResult {
        val correoNorm = correo.trim().lowercase()
        val user = registros.firstOrNull { it["correo"]?.trim()?.lowercase() == correoNorm }
            ?: return LoginResult(false, "Correo Incorrecto")

        return if (user["password"] == password) {
            LoginResult(true, usuario = user)
        } else {
            LoginResult(false, " contraseña incorrecta")
        }
    }


}