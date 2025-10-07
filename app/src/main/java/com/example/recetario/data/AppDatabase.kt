package com.example.recetario.data

import android.content.Context
import androidx.activity.result.launch
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.recetario.model.Ingrediente
import com.example.recetario.model.Instruccion
import com.example.recetario.model.Receta
import com.example.recetario.model.Persona
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Receta::class, Ingrediente::class, Instruccion::class, Persona::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun recetaDao(): RecetaDao
    abstract fun personaDao(): PersonaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "recetario_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallback())
                    .build()

                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        prepopulateDatabase(database.personaDao())
                    }
                }
            }
        }

        suspend fun prepopulateDatabase(personaDao: PersonaDao) {
            val usuarioDePrueba = Persona(
                id = 1,
                nombre = "Daniel San Juan",
                correo = "dan.sanjuan@duocuc.cl",
                password = "1234567",
                pais = "Chile",
                recibeNoticias = false,
                recibeOfertas = false
            )
            personaDao.insertarPersona(usuarioDePrueba)
        }
    }
}
