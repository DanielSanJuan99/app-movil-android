package com.example.recetario.model

import androidx.room.Embedded
import androidx.room.Relation

data class RecetaConDetalles(
    @Embedded
    val receta: Receta,

    @Relation(
        parentColumn = "id",
        entityColumn = "recetaId"
    )
    val ingredientes: List<Ingrediente>,

    @Relation(
        parentColumn = "id",
        entityColumn = "recetaId"
    )
    val instrucciones: List<Instruccion>
)