package com.example.formulariopedidos.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PedidoScreen() {
    val scope = rememberCoroutineScope()

    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var producto by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }

    var showSnackbar by remember { mutableStateOf(false) }
    var snackbarMessage by remember { mutableStateOf("") }

    val nombreValido = nombre.length >= 2 && nombre.all { it.isLetter() || it.isWhitespace() }
    val telefonoValido = telefono.all { it.isDigit() || it == '+' || it == '-' || it == ' ' } && telefono.length == 8
    val direccionValida = direccion.length >= 5
    val productoValido = producto.isNotBlank()
    val cantidadValida = cantidad.toIntOrNull()?.let { it in 1..1000 } == true

    val formularioValido = nombreValido && telefonoValido && direccionValida &&
            productoValido && cantidadValida

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Formulario de Pedido")

            OutlinedTextField(
                value = nombre, onValueChange = { nombre = it },
                label = { Text("Nombre") },
                isError = !nombreValido && nombre.isNotEmpty()
            )
            if (!nombreValido && nombre.isNotEmpty()) {
                Text("Mínimo 2 letras, solo texto", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = telefono, onValueChange = { telefono = it },
                label = { Text("Teléfono") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                isError = !telefonoValido && telefono.isNotEmpty()
            )
            if (!telefonoValido && telefono.isNotEmpty()) {
                Text("10-15 dígitos", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = direccion, onValueChange = { direccion = it },
                label = { Text("Dirección") },
                isError = !direccionValida && direccion.isNotEmpty()
            )
            if (!direccionValida && direccion.isNotEmpty()) {
                Text("Mínimo 5 caracteres", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = producto, onValueChange = { producto = it },
                label = { Text("Producto") },
                isError = !productoValido && producto.isNotEmpty()
            )
            if (!productoValido && producto.isNotEmpty()) {
                Text("Requerido", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = cantidad, onValueChange = { cantidad = it },
                label = { Text("Cantidad") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = !cantidadValida && cantidad.isNotEmpty()
            )
            if (!cantidadValida && cantidad.isNotEmpty()) {
                Text("Entre 1 y 1000", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = notas, onValueChange = { notas = it },
                label = { Text("Notas") }
            )

            Button(
                onClick = {
                    scope.launch {
                        delay(1500)
                        snackbarMessage = "Pedido enviado correctamente 🎉"
                        showSnackbar = true

                        nombre = ""; telefono = ""; direccion = "";
                        producto = ""; cantidad = ""; notas = ""
                    }
                },
                enabled = formularioValido
            ) {
                Text("Enviar Pedido")
            }

            OutlinedButton(onClick = {
                nombre = ""; telefono = ""; direccion = "";
                producto = ""; cantidad = ""; notas = ""
            }) {
                Text("Limpiar")
            }
        }

        
        if (showSnackbar) {
            Snackbar(
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                Text(snackbarMessage)
            }
            LaunchedEffect(showSnackbar) {
                delay(3000)
                showSnackbar = false
             }
        }
    }
}