package com.example.recetario.screens

import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.IconButton
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import com.example.recetario.R
import com.example.recetario.data.RecetarioApplication
import com.example.recetario.model.Ingrediente
import com.example.recetario.model.Instruccion
import com.example.recetario.model.Receta
import com.example.recetario.model.RecetaConDetalles
import com.example.recetario.navigation.Routes
import com.example.recetario.ui.theme.RecetarioTheme
import kotlinx.coroutines.launch

// Colores de la UI
val lightCream = Color(0xFFFFFBEF)
val numberColor = Color(0xFFEAB363)
val textPrimary = Color(0xFF4C3F36)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DescRecetaScreen(
    navController: NavHostController,
    recetaId: Int
) {
    val application = LocalContext.current.applicationContext as RecetarioApplication
    val repository = application.repository
    val scope = rememberCoroutineScope()

    val recetaConDetalles by produceState<RecetaConDetalles?>(initialValue = null, key1 = recetaId) {
        repository.getRecetaConDetalles(recetaId).collect {
            value = it
        }
    }

    Scaffold(
        topBar = {
            SimpleTopBar(
                // Mostramos el nombre de la receta como título cuando esté disponible
                title = recetaConDetalles?.receta?.nombre ?: "Cargando...",
                showBack = true,
                onBack = { navController.popBackStack() },
                actions = {
                    // Btn Editar
                    IconButton(onClick = {
                        navController.navigate(Routes.RECETA_EDITION(recetaId))
                    }) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Editar Receta"
                        )
                    }

                    // Btn Borrar
                    IconButton(onClick = {
                        scope.launch {
                            repository.eliminarRecetaPorId(recetaId)
                            navController.popBackStack() // Vuelve a la lista
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Eliminar Receta"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        recetaConDetalles?.let { detalles ->
            RecipeContent(
                modifier = Modifier.padding(paddingValues),
                receta = detalles.receta,
                ingredientes = detalles.ingredientes,
                instrucciones = detalles.instrucciones
            )
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun RecipeContent(
    modifier: Modifier = Modifier,
    receta: Receta,
    ingredientes: List<Ingrediente>,
    instrucciones: List<Instruccion>
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_receta_placeholder),
                contentDescription = "Recipe Image",
                modifier = Modifier.size(230.dp)
            )

            Spacer(Modifier.height(10.dp))

            // Nombre de la receta
            Text(
                text = receta.nombre,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = textPrimary
                )
            )

            Spacer(Modifier.height(16.dp))

            // Descripción
            Text(
                text = receta.descripcion,
                style = MaterialTheme.typography.bodyLarge,
                color = textPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(24.dp))

            // Tiempos y porciones
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                InfoItem(icon = Icons.Default.Timer, text = "${receta.tiempoPreparacion + receta.tiempoCoccion} min total")
                InfoItem(icon = Icons.Default.People, text = "${receta.porciones} servings")
            }
        }

        Spacer(Modifier.height(24.dp))

        // Sección de Ingredientes
        SectionTitle(title = "Ingredientes")
        ingredientes.forEach { ingrediente ->
            IngredientItem(text = ingrediente.descripcion)
        }

        Spacer(Modifier.height(24.dp))

        // Sección de Instrucciones
        SectionTitle(title = "Instrucciones")
        instrucciones.sortedBy { it.paso }.forEach { instruccion ->
            InstructionItem(number = instruccion.paso, text = instruccion.descripcion)
        }

        Spacer(Modifier.height(32.dp)) // Espacio al final
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DescRecetaTopBar(onBack: () -> Unit, onEdit: () -> Unit) {
    TopAppBar(
        title = { /* Sin título */ },
        navigationIcon = {
            TextButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = textPrimary)
                Spacer(Modifier.width(4.dp))
                Text("Volver", color = textPrimary)
            }
        },
        actions = {
            Button(
                onClick = onEdit,
                colors = ButtonDefaults.buttonColors(
                    contentColor = textPrimary
                )
            ) {
                Icon(Icons.Default.Edit, contentDescription = "Editar")
                Spacer(Modifier.width(4.dp))
                Text("Editar Receta")
            }
        }
    )
}

// ---- Composables Auxiliares (sin cambios) ----

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall.copy(
            fontWeight = FontWeight.Bold,
            color = textPrimary
        ),
        modifier = Modifier.padding(bottom = 16.dp)
    )
}

@Composable
fun InfoItem(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = textPrimary,
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(text, color = textPrimary)
    }
}

@Composable
fun IngredientItem(text: String) {
    Row(
        modifier = Modifier.padding(bottom = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            color = numberColor,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(end = 12.dp)
        )
        Text(text, color = textPrimary, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun InstructionItem(number: Int, text: String) {
    Row(
        modifier = Modifier.padding(bottom = 16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(numberColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number.toString(),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
        Spacer(Modifier.width(16.dp))
        Text(
            text = text,
            color = textPrimary,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.align(Alignment.CenterVertically)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDescRecetaScreen() {
    val dummyReceta = Receta(
        id = 1,
        nombre = "Spaghetti Carbonara",
        descripcion = "Classic Italian pasta dish with eggs, cheese, and bacon.",
        tiempoPreparacion = 10,
        tiempoCoccion = 20,
        porciones = 4,
    )
    val dummyIngredientes = listOf(
        Ingrediente(id = 1, recetaId = 1, descripcion = "400g spaghetti"),
        Ingrediente(id = 2, recetaId = 1, descripcion = "200g pancetta or guanciale, diced"),
    )
    val dummyInstrucciones = listOf(
        Instruccion(id = 1, recetaId = 1, paso = 1, descripcion = "Bring a large pot of salted water to boil."),
        Instruccion(id = 2, recetaId = 1, paso = 2, descripcion = "Cook pancetta until crispy."),
    )

    RecetarioTheme {
        RecipeContent(
            receta = dummyReceta,
            ingredientes = dummyIngredientes,
            instrucciones = dummyInstrucciones
        )
    }
}
