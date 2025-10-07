package com.example.recetario.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.recetario.model.Ingrediente
import com.example.recetario.model.Instruccion
import com.example.recetario.model.Receta
import com.example.recetario.model.RecetaConDetalles
import kotlinx.coroutines.flow.Flow

@Dao
interface RecetaDao {
    @Transaction //Recuperamos la receta con sus detalles
    @Query("SELECT * FROM recetas_table WHERE id = :id")
    fun getRecetaConDetalles(id: Int): Flow<RecetaConDetalles>

    //Enlistamos todas las recetas creadas
    @Query("SELECT * FROM recetas_table ORDER BY nombre ASC")
    fun getAllRecetas(): Flow<List<Receta>>

    //Insertar receta
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertReceta(receta: Receta): Long

    //Insertar ingredientes y instrucciones
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIngredientes(ingredientes: List<Ingrediente>)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertInstrucciones(instrucciones: List<Instruccion>)

    //Insertar receta completa
    @Transaction
    suspend fun insertRecetaCompleta(receta: Receta, ingredientes: List<Ingrediente>, instrucciones: List<Instruccion>) {
        val recetaId = insertReceta(receta)

        ingredientes.forEach { it.recetaId = recetaId.toInt() }
        instrucciones.forEach { it.recetaId = recetaId.toInt() }
        insertIngredientes(ingredientes)
        insertInstrucciones(instrucciones)
    }

    @Update
    suspend fun updateReceta(receta: Receta)

    //Borrar ingredientes de receta
    @Query("DELETE FROM ingredientes_table WHERE recetaId = :idReceta")
    suspend fun deleteIngredientesPorIdReceta(idReceta: Int)

    //Borrar instrucciones de receta
    @Query("DELETE FROM instrucciones_table WHERE recetaId = :idReceta")
    suspend fun deleteInstruccionesPorIdReceta(idReceta: Int)

    //Borrar receta
    @Query("DELETE FROM recetas_table WHERE id = :idReceta")
    suspend fun deleteRecetaPorId(idReceta: Int) // <-- Para la función de Borrar

    //Updatear receta completa
    @Transaction
    suspend fun updateRecetaCompleta(receta: Receta, ingredientes: List<Ingrediente>, instrucciones: List<Instruccion>) {
        updateReceta(receta)

        //Borrar datos anteriores
        deleteIngredientesPorIdReceta(receta.id)
        deleteInstruccionesPorIdReceta(receta.id)

        ingredientes.forEach { it.recetaId = receta.id }
        instrucciones.forEach { it.recetaId = receta.id }

        //Insertar datos nuevos
        insertIngredientes(ingredientes)
        insertInstrucciones(instrucciones)
    }
}