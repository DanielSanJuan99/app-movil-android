package com.example.recetario.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.recetario.data.RecetarioApplication
import com.example.recetario.model.Ingrediente
import com.example.recetario.model.Instruccion
import com.example.recetario.model.Receta
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecetaScreen(
    navController: NavHostController,
    recetaId: Int?
) {
    val isEditing = recetaId != null
    val topBarTitle = if (isEditing) "Editar Receta" else "Nueva Receta"

    val application = LocalContext.current.applicationContext as RecetarioApplication
    val repository = application.repository
    val scope = rememberCoroutineScope()

    // Estados para los campos fijos
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var tiempoPreparacion by remember { mutableStateOf("") }
    var tiempoCoccion by remember { mutableStateOf("") }
    var porciones by remember { mutableStateOf("") }

    // Estados para las listas dinámicas
    var ingredientes by remember { mutableStateOf(listOf("")) }
    var instrucciones by remember { mutableStateOf(listOf("")) }

    // Carga de datos para el modo edición
    LaunchedEffect(recetaId) {
        if (isEditing) {
            val detalles = repository.getRecetaConDetalles(recetaId!!).firstOrNull()
            if (detalles != null) {
                nombre = detalles.receta.nombre
                descripcion = detalles.receta.descripcion
                tiempoPreparacion = detalles.receta.tiempoPreparacion.toString()
                tiempoCoccion = detalles.receta.tiempoCoccion.toString()
                porciones = detalles.receta.porciones.toString()
                // Actualiza las listas dinámicas
                ingredientes = detalles.ingredientes.map { it.descripcion }.ifEmpty { listOf("") }
                instrucciones = detalles.instrucciones.sortedBy { it.paso }.map { it.descripcion }.ifEmpty { listOf("") }
            }
        }
    }

    Scaffold(
        topBar = {
            SimpleTopBar(
                title = topBarTitle,
                showBack = true,
                onBack = { navController.popBackStack() }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Campos fijos
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre de la receta") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth())
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = tiempoPreparacion, onValueChange = { tiempoPreparacion = it }, label = { Text("Prep. (min)") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = tiempoCoccion, onValueChange = { tiempoCoccion = it }, label = { Text("Cocción (min)") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = porciones, onValueChange = { porciones = it }, label = { Text("Porciones") }, modifier = Modifier.weight(1f))
            }

            // AHORA USAMOS LA FUNCIÓN DE CAMPOS DINÁMICOS
            SectionWithDynamicFields(
                title = "Ingredientes",
                items = ingredientes,
                onAddItem = { ingredientes = ingredientes + "" },
                onRemoveItem = { index -> ingredientes = ingredientes.toMutableList().also { it.removeAt(index) } },
                onItemChange = { index, value -> ingredientes = ingredientes.toMutableList().also { it[index] = value } },
                placeholderText = "Ingrediente"
            )

            SectionWithDynamicFields(
                title = "Instrucciones",
                items = instrucciones,
                onAddItem = { instrucciones = instrucciones + "" },
                onRemoveItem = { index -> instrucciones = instrucciones.toMutableList().also { it.removeAt(index) } },
                onItemChange = { index, value -> instrucciones = instrucciones.toMutableList().also { it[index] = value } },
                placeholderText = "Paso"
            )

            // Botón de guardado
            Button(
                onClick = {
                    scope.launch {
                        val recetaObj = Receta(
                            id = recetaId ?: 0,
                            nombre = nombre,
                            descripcion = descripcion,
                            tiempoPreparacion = tiempoPreparacion.toIntOrNull() ?: 0,
                            tiempoCoccion = tiempoCoccion.toIntOrNull() ?: 0,
                            porciones = porciones.toIntOrNull() ?: 0
                        )

                        // Mapea las listas dinámicas a los objetos del modelo
                        val ingredientesList = ingredientes.filter { it.isNotBlank() }.map {
                            Ingrediente(recetaId = 0, descripcion = it)
                        }

                        val instruccionesList = instrucciones.filter { it.isNotBlank() }.mapIndexed { index, desc ->
                            Instruccion(recetaId = 0, paso = index + 1, descripcion = desc)
                        }

                        if (isEditing) {
                            repository.actualizarRecetaCompleta(recetaObj, ingredientesList, instruccionesList)
                        } else {
                            repository.insertarRecetaCompleta(recetaObj, ingredientesList, instruccionesList)
                        }

                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC76E2E),
                    contentColor = Color.White
                )
            ) {
                Text(if (isEditing) "Actualizar Receta" else "Guardar Receta")
            }
        }
    }
}


@Composable
fun SectionWithDynamicFields(
    title: String,
    items: List<String>,
    onAddItem: () -> Unit,
    onRemoveItem: (Int) -> Unit,
    onItemChange: (Int, String) -> Unit,
    placeholderText: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Button(
                onClick = onAddItem,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC76E2E),
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Default.Add, contentDescription = "Añadir $title")
                Text("Añadir", modifier = Modifier.padding(start = 4.dp))
            }
        }

        // Si la lista está vacía, no se muestra ningún campo hasta que el usuario presione "Añadir"
        // Esto es mejor que añadir uno automáticamente.
        // if (items.isEmpty()) { onAddItem() }

        items.forEachIndexed { index, item ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = item,
                    onValueChange = { onItemChange(index, it) },
                    placeholder = { Text("$placeholderText ${index + 1}") }, // Placeholder mejorado
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { if(items.size > 1) onRemoveItem(index) }) { // Solo permite borrar si hay más de 1
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar item")
                }
            }
        }
    }
}

// Actualiza las previews para que no den error (requieren NavController)
@Preview(showBackground = true)
@Composable
fun PreviewRecetaCreate() {
    MaterialTheme {
        RecetaScreen(navController = NavHostController(LocalContext.current), recetaId = null)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRecetaEdit() {
    MaterialTheme {
        RecetaScreen(navController = NavHostController(LocalContext.current), recetaId = 1)
    }
}