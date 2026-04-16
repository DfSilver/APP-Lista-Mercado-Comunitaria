package org.dsr.diseno_navegacion_app_movile.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator

class Pantalla1 : Screen {

    @Composable
    override fun Content() {

        val navigator = LocalNavigator.current!!

        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(50.dp))
            Text("Pantalla 1", fontSize = 26.sp, color = Color.Red)
            Spacer(Modifier.height(20.dp))

            Button(onClick = { navigator.push(Pantalla2()) }) {
                Text("Ir a Pantalla 2")
            }

            Spacer(Modifier.height(20.dp))

            Button(onClick = { navigator.pop() }) {
                Text("Volver")
            }
        }
    }
}