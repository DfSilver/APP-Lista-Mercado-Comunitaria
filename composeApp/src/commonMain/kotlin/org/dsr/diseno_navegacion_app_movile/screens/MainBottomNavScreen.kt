package org.dsr.diseno_navegacion_app_movile.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Group // ✅ IMPORT AGREGADO
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.annotation.ExperimentalVoyagerApi
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.core.screen.uniqueScreenKey
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.tab.*
import org.dsr.diseno_navegacion_app_movile.screens.tabs.BasketTab
import org.dsr.diseno_navegacion_app_movile.screens.tabs.HomeTab
import org.dsr.diseno_navegacion_app_movile.screens.tabs.ProfileTab
import org.dsr.diseno_navegacion_app_movile.screens.tabs.FavTab

class MainBottomNavScreen(val usuarioLogueado: String = "") : Screen {

    override val key: ScreenKey = uniqueScreenKey

    @OptIn(ExperimentalVoyagerApi::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current!!

        TabNavigator(HomeTab) {
            val tabNavigator = LocalTabNavigator.current

            Scaffold(
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(
                            selected = tabNavigator.current == HomeTab,
                            onClick = { tabNavigator.current = HomeTab },
                            icon = { Icon(Icons.Default.Home, contentDescription = null) },
                            label = { Text("Home") }
                        )
                        NavigationBarItem(
                            selected = tabNavigator.current == FavTab,
                            onClick = { tabNavigator.current = FavTab },
                            icon = { Icon(Icons.Default.Group, contentDescription = null) }, // ✅ CAMBIADO
                            label = { Text("Compañeros") } // ✅ CAMBIADO
                        )
                        NavigationBarItem(
                            selected = tabNavigator.current == BasketTab,
                            onClick = { tabNavigator.current = BasketTab },
                            icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                            label = { Text("Lista") }
                        )
                        NavigationBarItem(
                            selected = tabNavigator.current == ProfileTab,
                            onClick = {
                                ProfileTab.usuarioActual = usuarioLogueado
                                tabNavigator.current = ProfileTab
                            },
                            icon = { Icon(Icons.Default.Person, contentDescription = null) },
                            label = { Text("Perfil") }
                        )
                        NavigationBarItem(
                            selected = false,
                            onClick = { navigator.push(LoginScreen()) },
                            icon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                            label = { Text("Salir") }
                        )
                    }
                }
            ) { paddingValues ->
                Box(modifier = Modifier.padding(paddingValues)) {
                    ProfileTab.usuarioActual = usuarioLogueado
                    AnimatedContent(
                        targetState = tabNavigator.current,
                        transitionSpec = {
                            (fadeIn() + slideInHorizontally()).togetherWith(
                                fadeOut() + slideOutHorizontally()
                            )
                        },
                        label = "tab_transition"
                    ) { tab ->
                        tabNavigator.saveableState("transition", tab) {
                            tab.Content()
                        }
                    }
                }
            }
        }
    }
}