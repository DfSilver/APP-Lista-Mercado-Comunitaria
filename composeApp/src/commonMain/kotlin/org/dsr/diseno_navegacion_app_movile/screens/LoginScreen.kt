package org.dsr.diseno_navegacion_app_movile.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.core.screen.uniqueScreenKey
import cafe.adriel.voyager.navigator.LocalNavigator
import diseno_navegacion_app_movile.composeapp.generated.resources.Res
import diseno_navegacion_app_movile.composeapp.generated.resources.logo
import kotlinx.coroutines.launch
import network.apiLogin
import network.apiRegistrar
import org.dsr.diseno_navegacion_app_movile.Storage
import org.jetbrains.compose.resources.painterResource

class LoginScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current
        val scope = rememberCoroutineScope()
        val verdeOscuro = Color(0xFF4A5E3A)

        var correo by remember { mutableStateOf("") }
        var nombreDisplay by remember { mutableStateOf("") }
        var contrasena by remember { mutableStateOf("") }
        var confirmarContrasena by remember { mutableStateOf("") }
        var errorMsg by remember { mutableStateOf("") }
        var successMsg by remember { mutableStateOf("") }
        var modoRegistro by remember { mutableStateOf(false) }
        var cargando by remember { mutableStateOf(false) }

        Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFFF8E1))) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(Res.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier.size(80.dp).clip(CircleShape).clickable { navigator?.replaceAll(SplashScreen()) },
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(8.dp))
                Text("CoShop", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = verdeOscuro,
                    modifier = Modifier.clickable { navigator?.replaceAll(SplashScreen()) })
                Spacer(Modifier.height(32.dp))

                // Tabs Login / Registro
                Row(modifier = Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(12.dp)).padding(4.dp)) {
                    Button(
                        onClick = { modoRegistro = false; errorMsg = ""; successMsg = "" },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (!modoRegistro) verdeOscuro else Color.Transparent,
                            contentColor = if (!modoRegistro) Color.White else Color.Gray
                        ),
                        elevation = ButtonDefaults.buttonElevation(0.dp), shape = RoundedCornerShape(10.dp)
                    ) { Text("Iniciar Sesión", fontSize = 13.sp) }
                    Button(
                        onClick = { modoRegistro = true; errorMsg = ""; successMsg = "" },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (modoRegistro) verdeOscuro else Color.Transparent,
                            contentColor = if (modoRegistro) Color.White else Color.Gray
                        ),
                        elevation = ButtonDefaults.buttonElevation(0.dp), shape = RoundedCornerShape(10.dp)
                    ) { Text("Registrarse", fontSize = 13.sp) }
                }

                Spacer(Modifier.height(24.dp))

                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            if (modoRegistro) "Crear cuenta" else "Inicio de Sesión",
                            fontSize = 20.sp, fontWeight = FontWeight.Bold, color = verdeOscuro,
                            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(20.dp))

                        // Campo nombre solo en registro
                        if (modoRegistro) {
                            Text("Nombre", fontSize = 14.sp, color = Color.Gray)
                            Spacer(Modifier.height(4.dp))
                            OutlinedTextField(
                                value = nombreDisplay, onValueChange = { nombreDisplay = it; errorMsg = "" },
                                modifier = Modifier.fillMaxWidth(), singleLine = true,
                                shape = RoundedCornerShape(12.dp), placeholder = { Text("Tu nombre") }
                            )
                            Spacer(Modifier.height(16.dp))
                        }

                        Text("Correo electrónico", fontSize = 14.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(
                            value = correo, onValueChange = { correo = it; errorMsg = "" },
                            modifier = Modifier.fillMaxWidth(), singleLine = true,
                            shape = RoundedCornerShape(12.dp), placeholder = { Text("correo@ejemplo.com") }
                        )
                        Spacer(Modifier.height(16.dp))

                        Text("Contraseña", fontSize = 14.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(
                            value = contrasena, onValueChange = { contrasena = it; errorMsg = "" },
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(), singleLine = true,
                            shape = RoundedCornerShape(12.dp), placeholder = { Text("Ingresa tu contraseña") }
                        )

                        if (modoRegistro) {
                            Spacer(Modifier.height(16.dp))
                            Text("Confirmar contraseña", fontSize = 14.sp, color = Color.Gray)
                            Spacer(Modifier.height(4.dp))
                            OutlinedTextField(
                                value = confirmarContrasena, onValueChange = { confirmarContrasena = it; errorMsg = "" },
                                visualTransformation = PasswordVisualTransformation(),
                                modifier = Modifier.fillMaxWidth(), singleLine = true,
                                shape = RoundedCornerShape(12.dp), placeholder = { Text("Repite tu contraseña") }
                            )
                        }

                        if (errorMsg.isNotEmpty()) { Spacer(Modifier.height(8.dp)); Text(errorMsg, color = Color.Red, fontSize = 13.sp) }
                        if (successMsg.isNotEmpty()) { Spacer(Modifier.height(8.dp)); Text(successMsg, color = verdeOscuro, fontSize = 13.sp, fontWeight = FontWeight.Bold) }

                        Spacer(Modifier.height(24.dp))

                        Button(
                            onClick = {
                                errorMsg = ""; successMsg = ""
                                if (!modoRegistro) {
                                    if (correo.isBlank() || contrasena.isBlank()) { errorMsg = "Completa todos los campos"; return@Button }
                                    scope.launch {
                                        cargando = true
                                        try {
                                            val resp = apiLogin(correo.trim(), contrasena)
                                            if (resp.ok) {
                                                Storage.guardarString("id_usuario", resp.idUsuario.toString())
                                                Storage.guardarString("id_lista", resp.idLista.toString())
                                                Storage.guardarString("usuario_actual", resp.nombre ?: correo)
                                                Storage.guardarString("correo_actual", resp.correo ?: correo)
                                                navigator?.push(MainBottomNavScreen(resp.nombre ?: correo))
                                            } else { errorMsg = resp.error ?: "Correo o contraseña incorrectos" }
                                        } catch (e: Exception) { errorMsg = "Error de conexión. Verifica el servidor." }
                                        cargando = false
                                    }
                                } else {
                                    when {
                                        nombreDisplay.isBlank() -> errorMsg = "Ingresa tu nombre"
                                        correo.isBlank() -> errorMsg = "Ingresa tu correo"
                                        !correo.contains("@") -> errorMsg = "Correo no válido"
                                        contrasena.isBlank() -> errorMsg = "Ingresa una contraseña"
                                        contrasena.length < 4 -> errorMsg = "Mínimo 4 caracteres"
                                        contrasena != confirmarContrasena -> errorMsg = "Las contraseñas no coinciden"
                                        else -> {
                                            scope.launch {
                                                cargando = true
                                                try {
                                                    val resp = apiRegistrar(correo.trim(), nombreDisplay.trim(), contrasena)
                                                    if (resp.ok) {
                                                        successMsg = "✅ Cuenta creada. ¡Ya puedes iniciar sesión!"
                                                        modoRegistro = false
                                                        contrasena = ""; confirmarContrasena = ""; nombreDisplay = ""
                                                    } else { errorMsg = resp.error ?: "Error al registrar" }
                                                } catch (e: Exception) { errorMsg = "Error de conexión. Verifica el servidor." }
                                                cargando = false
                                            }
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(), enabled = !cargando,
                            colors = ButtonDefaults.buttonColors(containerColor = verdeOscuro),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            if (cargando) CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                            else Text(if (modoRegistro) "Registrarse" else "Ingresar", color = Color.White, fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
}