package org.dsr.diseno_navegacion_app_movile

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import org.dsr.diseno_navegacion_app_movile.screens.SplashScreen

@Composable
fun App() {
    UserRepository.init()
    MaterialTheme {
        Navigator(screen = SplashScreen()) { navigator ->
            SlideTransition(navigator)
        }
    }
}
