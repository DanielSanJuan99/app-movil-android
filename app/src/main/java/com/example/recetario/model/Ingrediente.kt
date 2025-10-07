package com.example.recetario.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "ingredientes_table",
    foreignKeys = [
        ForeignKey(
            entity = Receta::class,
            parentColumns = ["id"],
            childColumns = ["recetaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Ingrediente(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var recetaId: Int,
    val descripcion: String,
    val cantidad: String? = null
)