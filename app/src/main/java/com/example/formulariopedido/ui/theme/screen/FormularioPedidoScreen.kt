package com.example.formulariopedido.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun FormularioPedidoScreen() {

    //ESTADOS DE DATOS
    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var producto by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }

    //ESTADO UI
    var estaCargando by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    //VAL TIEMPO REAL
    val nombreError = nombre.isNotEmpty() && nombre.length < 3
    val telefonoError = telefono.isNotEmpty() && (telefono.length < 8 || !telefono.all { it.isDigit() })
    val direccionError = direccion.isEmpty()
    val cantidadValor = cantidad.toIntOrNull() ?: 0
    val cantidadError = cantidad.isNotEmpty() && cantidadValor <= 0

    //CONDICIÓN DE ENVÍO
    val esValido = nombre.length >= 3 &&
            telefono.length >= 8 && telefono.all { it.isDigit() } &&
            direccion.isNotBlank() &&
            producto.isNotBlank() &&
            cantidadValor > 0

    //ESTRUCTURA BASE SCAFFOLD
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Formulario de Pedido",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            //CAMPOS DE TEXTO
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del cliente") },
                modifier = Modifier.fillMaxWidth(),
                isError = nombreError,
                supportingText = { if (nombreError) Text("Mínimo 3 caracteres") }
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Teléfono") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                isError = telefonoError,
                supportingText = { if (telefonoError) Text("Solo números, min. 8 dígitos") }
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección de entrega") },
                modifier = Modifier.fillMaxWidth(),
                isError = direccionError,
                supportingText = { if (direccionError) Text("Campo obligatorio") }
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = producto,
                onValueChange = { producto = it },
                label = { Text("Producto") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                label = { Text("Cantidad") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = cantidadError,
                supportingText = { if (cantidadError) Text("Debe ser mayor a 0") }
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = notas,
                onValueChange = { notas = it },
                label = { Text("Notas adicionales (opcional)") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 3
            )
            Spacer(modifier = Modifier.height(24.dp))

            //CARGA
            if (estaCargando) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(16.dp))
            }

            //BOTONES
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                //Botón Limpieza
                Button(
                    onClick = {
                        nombre = ""
                        telefono = ""
                        direccion = ""
                        producto = ""
                        cantidad = ""
                        notas = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text("Limpiar")
                }

                //Botón Envío
                Button(
                    onClick = {
                        coroutineScope.launch {
                            estaCargando = true
                            delay(2000)
                            estaCargando = false
                            snackbarHostState.showSnackbar("¡Pedido de $producto enviado con éxito!")
                        }
                    },
                    enabled = esValido && !estaCargando
                ) {
                    Text("Enviar Pedido")
                }
            }
        }
    }
}