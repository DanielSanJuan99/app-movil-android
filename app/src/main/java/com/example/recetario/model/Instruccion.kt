package com.example.recetario.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "instrucciones_table",
    foreignKeys = [
        ForeignKey(
            entity = Receta::class,
            parentColumns = ["id"],
            childColumns = ["recetaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Instruccion(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var recetaId: Int,
    val paso: Int,
    val descripcion: String
)