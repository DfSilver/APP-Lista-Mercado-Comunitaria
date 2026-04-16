package org.dsr.diseno_navegacion_app_movile.screens

import androidx.compose.foundation.background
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

class Pantalla2 : Screen {

    @Composable
    override fun Content() {

        val navigator = LocalNavigator.current!!

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Blue),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(50.dp))
            Text("Pantalla 2", fontSize = 26.sp, color = Color.White)
            Spacer(Modifier.height(20.dp))

            Button(onClick = { navigator.pop() }) {
                Text("Volver")
            }
        }
    }
}