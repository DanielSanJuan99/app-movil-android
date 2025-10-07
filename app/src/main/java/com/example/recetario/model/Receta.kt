package com.example.recetario.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recetas_table")
data class Receta(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val descripcion: String,
    val tiempoPreparacion: Int,
    val tiempoCoccion: Int,
    val porciones: Int,
)
