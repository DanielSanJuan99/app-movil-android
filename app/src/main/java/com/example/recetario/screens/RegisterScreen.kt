package com.example.recetario.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recetario.utils.RegisterHelper
import com.example.recetario.data.RecetarioApplication
import com.example.recetario.data.RecetarioRepository
import com.example.recetario.model.Persona
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(onBack: () -> Unit) {

    //Parte 2 a ver si alcanzamos

    // Estados básicos
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var password_validar by remember { mutableStateOf("") }
    // Combo (dropdown) accesible
    val paises = listOf("Chile", "Argentina", "Perú", "Ecuador", "Brasil", "México")
    var paisExpanded by remember { mutableStateOf(false) }
    var paisSelected by remember { mutableStateOf(paises.first()) }
    var recibeNoticias by remember { mutableStateOf(false) }
    var recibeOfertas by remember { mutableStateOf(false) }

    val uriHandler = LocalUriHandler.current
    val context = LocalContext.current   // 👈 aquí obtienes el context

    val scope = rememberCoroutineScope()
    val repository = (context.applicationContext as RecetarioApplication).repository

    Scaffold(
        topBar = { SimpleTopBar(title = "Registro", showBack = true, onBack = onBack) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Formulario de Registro", fontSize = 22.sp)

                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre completo") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = correo,
                    onValueChange = { correo = it },
                    label = { Text("Correo electrónico") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = password_validar,
                    onValueChange = { password_validar = it },
                    label = { Text("Reingrese Contraseña") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                ExposedDropdownMenuBox(
                    expanded = paisExpanded,
                    onExpandedChange = { paisExpanded = !paisExpanded }
                ) {
                    OutlinedTextField(
                        value = paisSelected,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("País") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = paisExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = paisExpanded,
                        onDismissRequest = { paisExpanded = false }
                    ) {
                        paises.forEach { opcion ->
                            DropdownMenuItem(
                                text = { Text(opcion) },
                                onClick = {
                                    paisSelected = opcion
                                    paisExpanded = false
                                }
                            )
                        }
                    }
                }

                // Checklist
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = recibeNoticias, onCheckedChange = { recibeNoticias = it })
                    Text("Recibir noticias")
                }

                // Vínculo simple
                Text(
                    text = "Leer términos y condiciones",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable {
                        uriHandler.openUri("https://www.example.com/terminos")
                    }
                )

                // Botones
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = {
                            /* Registrar */
                            val res = RegisterHelper.validarRegistro(
                                nombre,
                                correo,
                                password,
                                password_validar,
                                paisSelected
                            )

                            //reusltado de la validacion
                            if (res.ok) {
                                scope.launch {
                                    val nuevaPersona = Persona(
                                        nombre = nombre,
                                        correo = correo,
                                        password = password,
                                        pais = paisSelected,
                                        recibeNoticias = recibeNoticias,
                                        recibeOfertas = recibeOfertas
                                    )

                                    repository.insertarPersona(nuevaPersona)
                                    Toast.makeText(context, "Datos guardados correctamente", Toast.LENGTH_LONG).show()
                                    onBack()
                                }
                            } else {
                                val erroresStr = res.errores.joinToString("\n")
                                Toast.makeText(context, erroresStr, Toast.LENGTH_LONG).show()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1976D2), // azul
                            contentColor = Color.White          // texto blanco
                        ),
                        modifier = Modifier.weight(1f),

                    ) {
                        Text("Registrarme", fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = "Person Icon"
                        )
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "Add Icon"
                        )
                    }

                    OutlinedButton(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFD32F2F), // rojo
                            contentColor = Color.White          // texto blanco
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancelar", fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Cancel icon"
                        )
                    }
                }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRegister() {
    MaterialTheme {
        RegisterScreen { }
    }
}
