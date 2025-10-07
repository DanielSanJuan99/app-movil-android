package com.example.recetario.data

import android.app.Application
import com.example.recetario.utils.RegisterHelper

class RecetarioApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }

    val repository by lazy { RecetarioRepository(database.recetaDao(), database.personaDao()) }

    override fun onCreate() {
        super.onCreate()
    }
}
