package com.example.recetario.data

import com.example.recetario.model.Ingrediente
import com.example.recetario.model.Instruccion
import com.example.recetario.model.Receta
import com.example.recetario.model.RecetaConDetalles
import com.example.recetario.model.Persona
import kotlinx.coroutines.flow.Flow

class RecetarioRepository(private val recetaDao: RecetaDao, private val personaDao: PersonaDao) {
    val todasLasRecetas: Flow<List<Receta>> = recetaDao.getAllRecetas()

    fun getRecetaConDetalles(id: Int): Flow<RecetaConDetalles> {
        return recetaDao.getRecetaConDetalles(id)
    }

    //Insert desde DAO
    suspend fun insertarRecetaCompleta(receta: Receta, ingredientes: List<Ingrediente>, instrucciones: List<Instruccion>) {
        recetaDao.insertRecetaCompleta(receta, ingredientes, instrucciones)
    }

    //Update desde DAO
    suspend fun actualizarRecetaCompleta(receta: Receta, ingredientes: List<Ingrediente>, instrucciones: List<Instruccion>) {
        recetaDao.updateRecetaCompleta(receta, ingredientes, instrucciones)
    }

    //Delete desde DAO
    suspend fun eliminarRecetaPorId(id: Int) {
        recetaDao.deleteRecetaPorId(id)
    }

    suspend fun autenticarPersona(
        correo: String,
        password: String
    ): Persona? {
        return personaDao.getPersona(correo, password)
    }

    suspend fun insertarPersona(
        persona: Persona
    ) {
        personaDao.insertarPersona(persona)
    }
}
