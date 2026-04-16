package org.dsr.diseno_navegacion_app_movile.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator

class PantallaPrincipal : Screen {

    @Composable
    override fun Content() {

        val navigator = LocalNavigator.current!!

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(50.dp))
            Text("Menú Principal", fontSize = 24.sp)
            Spacer(Modifier.height(40.dp))

            Button(onClick = { navigator.push(Pantalla1()) }) {
                Text("Ejemplo 1 - Navegación Básica")
            }

            Spacer(Modifier.height(20.dp))

            Button(onClick = { navigator.push(MainScreen()) }) {
                Text("Ejemplo 3 - TextField")
            }

            Spacer(Modifier.height(20.dp))

            Button(onClick = { navigator.push(MainBottomNavScreen()) }) {
                Text("Ejemplo 4 - Bottom Navigation")
            }
        }
    }
}