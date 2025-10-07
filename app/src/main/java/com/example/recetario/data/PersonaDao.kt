package com.example.recetario.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.recetario.model.Persona

@Dao
interface PersonaDao {
    @Insert
    suspend fun insertarPersona(persona: Persona)

    @Query("SELECT * FROM personas_table WHERE correo = :correo AND password = :password")
    suspend fun getPersona(correo: String, password: String): Persona?
}