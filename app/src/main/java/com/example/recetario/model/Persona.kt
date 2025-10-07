package com.example.recetario.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "personas_table")
data class Persona (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val correo: String,
    val password: String,
    val pais: String,
    val recibeNoticias: Boolean,
    val recibeOfertas: Boolean
)