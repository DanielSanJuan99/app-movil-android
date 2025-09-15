package com.example.recetario.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleTopBar(
    title: String,
    showBack: Boolean,
    onBack: (() -> Unit)? = null,
    onNavigateToList: (() -> Unit)? = null,
    onNavigateToPerfil: (() -> Unit)? = null,
    onNavigateToNovedades: (() -> Unit)? = null,
    onNavigateToLogin: (() -> Unit)? = null
) {
    var expanded by remember { mutableStateOf(false) }

    TopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (showBack) {
                IconButton(onClick = { onBack?.invoke() }) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Atrás")
                }
            } else {
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Filled.Menu, contentDescription = "Menú")
                }
                // Aquí desplegamos el menú hamburguesa
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Listado Calorías") },
                        onClick = {
                            expanded = false
                            onNavigateToList?.invoke()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Mi Perfil") },
                        onClick = {
                            expanded = false
                            onNavigateToPerfil?.invoke()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Novedades") },
                        onClick = {
                            expanded = false
                            onNavigateToNovedades?.invoke()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Cerrar Sesión") },
                        onClick = {
                            expanded = false
                            onNavigateToLogin?.invoke()
                        }
                    )
                }
            }
        }
    )
}