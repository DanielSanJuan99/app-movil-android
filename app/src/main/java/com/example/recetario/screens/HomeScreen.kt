package com.example.recetario.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.recetario.R

import com.example.recetario.data.RecetarioApplication
import com.example.recetario.model.Receta

@Composable
fun HomeScreen (
    onNavigateToReceta: (Int) -> Unit = {},
    onNavigateToCreate: () -> Unit = {}
) {
    val application = LocalContext.current.applicationContext as RecetarioApplication
    val repository = application.repository

    val listaRecetas by repository.todasLasRecetas.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            // Usa tu propio SimpleTopBar existente
            SimpleTopBar(
                title = "Mis Recetas",
                showBack = false
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToCreate,
                containerColor = Color(0xFFC76E2E),
                contentColor = Color(0xFFFFFFFF),
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 6.dp,
                    pressedElevation = 8.dp
                ),
                shape = MaterialTheme.shapes.large
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Crear receta")
            }
        }
    ) { padding ->
        if (listaRecetas.isEmpty()) {
            EmptyState(
                modifier = Modifier
                    .padding(padding),
                onAddClick = onNavigateToCreate
            )
        } else {
            LazyColumn (
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Column {
                        Text(
                            "Recetas creadas",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            "Tienes ${listaRecetas.size} recetas guardadas",
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.Gray
                        )
                    }
                }
                items(listaRecetas) { receta ->
                    FoodItemCard(
                        receta = receta,
                        onClick = { onNavigateToReceta(receta.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun FoodItemCard (
    receta: Receta,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column (
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.RestaurantMenu,
                contentDescription = "Icono de receta",
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally)
            )

            Text(
                receta.nombre,
                style = MaterialTheme.typography.titleMedium
            )

            Text(receta.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Row (
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Tiempo de preparación
                Icon (
                    imageVector = Icons.Default.Timer,
                    contentDescription = "Icono de tiempo",
                    tint = Color.Gray
                )
                Text (
                    "${receta.tiempoPreparacion + receta.tiempoCoccion} min",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )

                // Porciones
                Icon (
                    imageVector = Icons.Default.People,
                    contentDescription = "Icono de tiempo",
                    tint = Color.Gray
                )
                Text (
                    "${receta.porciones} porc.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

        }
    }
}

@Composable
fun EmptyState(
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit // Función para llamar cuando se presiona el botón
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_receta_placeholder),
            contentDescription = "Recipe Image",
            modifier = Modifier.size(230.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Tu recetario está vacío",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Presiona el botón 'Añadir' para crear tu primera receta y empezar a cocinar.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onAddClick,
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC76E2E), // Color de fondo del botón
                contentColor = Color(0xFFFFFFFF)    // Color del texto y del icono dentro del botón
            )
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
            Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
            Text("Añadir primera receta")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHome () {
    MaterialTheme {
        HomeScreen ()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun PreviewEmptyState() {
    MaterialTheme {
        EmptyState(onAddClick = {})
    }
}