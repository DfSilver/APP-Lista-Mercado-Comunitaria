package org.dsr.diseno_navegacion_app_movile.settings_persistencia

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.dsr.diseno_navegacion_app_movile.AppSettings

class PantallaFormulario : Screen {

    companion object {
        const val KEY_ID     = "ID"
        const val KEY_NAME   = "NAME"
        const val KEY_APE    = "APE"
        const val KEY_EMAIL  = "EMAIL"
        const val KEY_CARGO  = "CARGO"
        const val KEY_SUELDO = "SUELDO"
    }

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val settings  = AppSettings.settings   // ← usa el singleton

        var identificacion by remember { mutableStateOf("") }
        var nombre         by remember { mutableStateOf("") }
        var apellido       by remember { mutableStateOf("") }
        var email          by remember { mutableStateOf("") }
        var cargo          by remember { mutableStateOf("") }
        var sueldo         by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "Formulario de Registro",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(24.dp))

            OutlinedTextField(
                value = identificacion,
                onValueChange = { identificacion = it },
                label = { Text("Identificación") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = apellido,
                onValueChange = { apellido = it },
                label = { Text("Apellidos") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = cargo,
                onValueChange = { cargo = it },
                label = { Text("Cargo") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = sueldo,
                onValueChange = { sueldo = it },
                label = { Text("Sueldo devengado") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    settings.putString(KEY_ID,     identificacion)
                    settings.putString(KEY_NAME,   nombre)
                    settings.putString(KEY_APE,    apellido)
                    settings.putString(KEY_EMAIL,  email)
                    settings.putString(KEY_CARGO,  cargo)
                    settings.putString(KEY_SUELDO, sueldo)
                    navigator.push(PantallaReporte())
                },
                enabled = nombre.isNotEmpty() && identificacion.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar y ver reporte")
            }
        }
    }
}
