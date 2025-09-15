package com.example.recetario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.recetario.screens.LoginApp
import com.example.recetario.composable.AppNav
import com.example.recetario.utils.RegisterHelper

// Actividad Contenedora
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                RegisterHelper.guardarRegistro("Daniel San Juan", "dan.sanjuan@duocuc.cl", "1234567", "Chile", false, false)
                AppNav()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        LoginApp (
            onGoRegister = {},
            onGoForgot = {},
            onLoginSuccess = {}
        )
    }
}