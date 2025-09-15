package com.example.recetario.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetario.screens.SimpleTopBar
import com.example.recetario.model.Persona
import com.example.recetario.interfaces.Suma

data class FoodItem(
    val nombre: String,
    val kcal: Int
)
@Composable
fun HomeScreen (
    onBack: () -> Unit = {},
    onNavigateToNutricion: (Int) -> Unit = {},
    onNavigateToPerfil: () -> Unit = {},
    onNavigateToLogin: () -> Unit = {},
    onNavigateToList: () -> Unit = {}
) {
    var totalKcal by remember { mutableStateOf(0) } // Semana 3: uso de var, tipos básicos y operadores aritméticos

    Scaffold(
        topBar = {
            // Usa tu propio SimpleTopBar existente
            SimpleTopBar(
                title = "Home",
                showBack = false,
                onNavigateToList = onNavigateToList,
                onNavigateToPerfil = onNavigateToPerfil,
                onNavigateToNovedades = { /* pendiente */ },
                onNavigateToLogin = onNavigateToLogin
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Semana 3: condicionales, operadores y bucles (en NutritionSyntaxSection)
            NutritionSyntaxSection(onTotalChanged = { totalKcal = it })

            // Semana 4: ejemplos de POO (clases, objetos, herencia, interfaces, colecciones)
            PooPracticeSection()

            // --- BOTÓN FINAL ---
            Button(
                onClick = { onNavigateToNutricion(totalKcal) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ir a NutricioScreen ($totalKcal kcal)")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NutritionSyntaxSection(
    onTotalChanged: (Int) -> Unit = {}      //  PASO 4 CLASE 5

) {
    // Campos simples
    var nombre by rememberSaveable { mutableStateOf("") }
    var kcal   by rememberSaveable { mutableStateOf("") }

    var items by remember {
        mutableStateOf(
            mutableListOf(
                FoodItem("Manzana", 95),
                FoodItem("Avena", 150)
            )
        )
    }

    var resumen by remember { mutableStateOf("") }

    fun toIntSafe(text: String): Int = text.trim().toIntOrNull() ?: 0

    fun agregar() {
        if (nombre.isBlank()) return
        val nuevo = FoodItem(nombre, toIntSafe(kcal))
        items = (items + nuevo).toMutableList()
        nombre = ""
        kcal   = ""
    }

    fun eliminar(item: FoodItem) {
        items = items.toMutableList().also { it.remove(item) }
    }


    fun calcular() {

        if (items.isEmpty()) {
            resumen = "No hay comidas en la minuta"
            return
        }

        // FOR: sumar todas las kcal
        var totalKcal = 0
        for (f in items) {
            totalKcal += f.kcal
        }
        val promedio = totalKcal / items.size

        // WHEN: clasificación simple
        val categoria = when {
            promedio < 100        -> "Bajo"
            promedio in 100..200  -> "Medio"
            else                  -> "Alto"
        }


        // DO-WHILE: recordatorio simple
        var c = 0
        var recordatorio = ""
        do {
            recordatorio += "✔ "
            c++
        } while (c < 3)

        resumen = "Total: $totalKcal kcal | Promedio: $promedio | Cat: $categoria | $recordatorio"


        //  PASO 5 CLASE 5
        onTotalChanged(totalKcal) // notifica el valor al HomeScreen
    }

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Nombre platillo
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre Platillo") },
                modifier = Modifier.fillMaxWidth()
            )

            //
            OutlinedTextField(
                value = kcal,
                onValueChange = { kcal = it },
                label = { Text("Ingedientes") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                minLines = 4,
                maxLines = 10
            )

            OutlinedTextField(
                value = kcal,
                onValueChange = { kcal = it },
                label = { Text("Preparación") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                minLines = 4,
                maxLines = 10
            )

            // Botones simples, uno debajo del otro
            Button (
                onClick = { agregar() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC76E2E),  // anaranjado
                    contentColor = Color.White                  // texto blanco
                )
            ) {
                Text("Agregar")
            }

            // Lista simple de los alimentos, sin LazyColumn
//            Column(modifier = Modifier.fillMaxWidth()) {
//                items.forEach { item ->
//                    Text("${item.nombre} - ${item.kcal} kcal")
//                }
//            }
//            if (resumen.isNotEmpty()) {
//                Text("Resultados:")
//                Text(resumen)
//            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PooPracticeSection(){

    val persona = Persona("Ana", 30).apply { ocupacion = "Ingeniera" }
    val suma = Suma().ejecutar(5, 3)


    // COLECCIONES → ahora una lista de objetos FoodItem
    val alimentos = listOf(
        FoodItem("Manzana", 95),
        FoodItem("Avena", 150),
        FoodItem("Pollo a la plancha", 200),
        FoodItem("Ensalada verde", 80)
    )

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
//            ListItem(
//                headlineContent = { Text("Clase y Objeto") },
//                supportingContent = { Text(persona.descripcion()) },
//                leadingContent = {
//                    Icon(
//                        Icons.Filled.Person,
//                        contentDescription = "Clase/Objeto",
//                        tint = Color.Blue
//                    )
//                }
//            )
//            Divider()

            // INTERFACES
//            ListItem(
//                headlineContent = { Text("Interfaz") },
//                supportingContent = { Text("Resultado suma: $suma") },
//                leadingContent = { Icon(Icons.Filled.Info, contentDescription = "Interfaz") }
//            )
//            Divider()
            // COLECCIONES
            Text("Recetas creadas", style = MaterialTheme.typography.titleMedium)
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.heightIn(max = 200.dp) // evita que ocupe toda la pantalla
            ) {
                items(alimentos.size) { index ->
                    val alimento = alimentos[index]
                    ListItem(
                        headlineContent = { Text(alimento.nombre) },
                        supportingContent = { Text("${alimento.kcal} kcal") },
                        leadingContent = {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Alimento",   tint = Color.Blue)
                        }
                    )
                    Divider()
                }
            }
            Divider()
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