package com.example.recetario.utils

import android.content.Context
import android.content.SharedPreferences
import android.util.Patterns
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object RegisterHelper {

    private lateinit var prefs: SharedPreferences
    private val gson = Gson()

    // LA FUNCIÓN QUE FALTABA: Pública para ser llamada desde RecetarioApplication
    fun init(context: Context) {
        prefs = context.getSharedPreferences("user_data", Context.MODE_PRIVATE)
    }

    data class ValidationResult(
        val ok: Boolean,
        val errores: List<String> = emptyList()
    )

    fun validarRegistro(
        nombre: String,
        correo: String,
        pass1: String,
        pass2: String,
        pais: String
    ): ValidationResult {
        val errores = mutableListOf<String>()
        if (nombre.isBlank()) errores.add("El nombre no puede estar vacío.")
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) errores.add("El formato del correo no es válido.")
        if (pass1.length < 6) errores.add("La contraseña debe tener al menos 6 caracteres.")
        if (pass1 != pass2) errores.add("Las contraseñas no coinciden.")
        if (pais.isBlank()) errores.add("Debes seleccionar un país.")

        return ValidationResult(errores.isEmpty(), errores)
    }

    data class LoginResult(
        val ok: Boolean,
        val mensaje: String? = null
    )

    private fun getAllRegistros(): MutableList<Map<String, String>> {
        val json = prefs.getString("registros", "[]")
        val type = object : TypeToken<MutableList<Map<String, String>>>() {}.type
        return gson.fromJson(json, type)
    }

    private fun saveAllRegistros(registros: List<Map<String, String>>) {
        val json = gson.toJson(registros)
        prefs.edit().putString("registros", json).apply()
    }

    fun guardarRegistro(
        nombre: String,
        correo: String,
        password: String,
        pais: String,
        noticias: Boolean,
        ofertas: Boolean
    ): ValidationResult {
        val registros = getAllRegistros()
        val errores = mutableListOf<String>()

        // --- Lógica de Validación ---
        if (nombre.isBlank()) errores += "El nombre es obligatorio."
        if (correo.isBlank()) {
            errores += "El correo es obligatorio."
        } else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            errores += "El correo no tiene un formato válido."
        } else if (registros.any { it["correo"] == correo }) {
            // No se añade error si el correo ya existe, simplemente no se duplica.
            // Para el guardado inicial está bien.
        }
        if (password.isBlank()) errores += "La contraseña es obligatoria."
        if (pais.isBlank()) errores += "Selecciona un país."

        if (errores.isNotEmpty()) return ValidationResult(false, errores)

        // Evitar duplicados al guardar
        if (registros.any { it["correo"] == correo }) {
            return ValidationResult(true) // Ya existe, consideramos la operación exitosa
        }
        // --- Fin Validación ---

        val nuevoRegistro = mapOf(
            "nombre" to nombre,
            "correo" to correo,
            "password" to password,
            "pais" to pais,
            "recibeNoticias" to noticias.toString(),
            "recibeOfertas" to ofertas.toString()
        )
        registros.add(nuevoRegistro)
        saveAllRegistros(registros)

        return ValidationResult(true)
    }

    fun autenticar(correo: String, password: String): LoginResult {
        val registros = getAllRegistros()
        val correoNorm = correo.trim().lowercase()

        val user = registros.firstOrNull { it["correo"]?.trim()?.lowercase() == correoNorm }
            ?: return LoginResult(false, "Correo o contraseña incorrectos")

        return if (user["password"] == password) {
            LoginResult(true)
        } else {
            LoginResult(false, "Correo o contraseña incorrectos")
        }
    }
}
