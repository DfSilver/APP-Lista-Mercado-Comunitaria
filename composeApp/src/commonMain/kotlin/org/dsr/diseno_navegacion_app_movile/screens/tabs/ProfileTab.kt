package org.dsr.diseno_navegacion_app_movile.screens.tabs

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import diseno_navegacion_app_movile.composeapp.generated.resources.Res
import diseno_navegacion_app_movile.composeapp.generated.resources.user_daniel
import diseno_navegacion_app_movile.composeapp.generated.resources.user_isabella
import diseno_navegacion_app_movile.composeapp.generated.resources.user_yamil
import kotlinx.coroutines.launch
import network.apiEditarUsuario
import network.apiEliminarUsuario
import org.dsr.diseno_navegacion_app_movile.Storage
import org.dsr.diseno_navegacion_app_movile.screens.LoginScreen
import org.jetbrains.compose.resources.painterResource

object ProfileTab : Tab {

    var usuarioActual: String = ""

    override val options: TabOptions
        @Composable
        get() = TabOptions(index = 3u, title = "Perfil", icon = rememberVectorPainter(Icons.Default.Person))

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val scope = rememberCoroutineScope()
        val verdeOscuro = Color(0xFF4A5E3A)
        val rojo = Color(0xFFE53935)

        val idUsuario = Storage.obtenerString("id_usuario", "0").toIntOrNull() ?: 0
        var nombreMostrar by remember { mutableStateOf(usuarioActual.replaceFirstChar { it.uppercase() }) }

        var mostrarEditarDialog by remember { mutableStateOf(false) }
        var mostrarEliminarDialog by remember { mutableStateOf(false) }
        var nuevoNombre by remember { mutableStateOf("") }
        var contrasenaActual by remember { mutableStateOf("") }
        var nuevaContrasena by remember { mutableStateOf("") }
        var confirmarContrasena by remember { mutableStateOf("") }
        var editError by remember { mutableStateOf("") }
        var editSuccess by remember { mutableStateOf("") }
        var cargando by remember { mutableStateOf(false) }

        val imagenUsuario = when (usuarioActual.lowercase()) {
            "isabella" -> painterResource(Res.drawable.user_isabella)
            "daniel" -> painterResource(Res.drawable.user_daniel)
            "yamil" -> painterResource(Res.drawable.user_yamil)
            else -> null
        }

        // ── DIALOG EDITAR ──────────────────────────────────────
        if (mostrarEditarDialog) {
            AlertDialog(
                onDismissRequest = { mostrarEditarDialog = false; editError = ""; editSuccess = "" },
                containerColor = Color.White, shape = RoundedCornerShape(16.dp),
                title = { Text("Editar perfil", fontWeight = FontWeight.Bold, color = verdeOscuro) },
                text = {
                    Column {
                        Text("Nuevo nombre", fontSize = 13.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(value = nuevoNombre, onValueChange = { nuevoNombre = it; editError = "" },
                            modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(10.dp),
                            placeholder = { Text("Tu nombre") })
                        Spacer(Modifier.height(12.dp))
                        Text("Contraseña actual (requerida)", fontSize = 13.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(value = contrasenaActual, onValueChange = { contrasenaActual = it; editError = "" },
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(10.dp),
                            placeholder = { Text("Tu contraseña actual") })
                        Spacer(Modifier.height(12.dp))
                        Text("Nueva contraseña (opcional)", fontSize = 13.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(value = nuevaContrasena, onValueChange = { nuevaContrasena = it; editError = "" },
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(10.dp),
                            placeholder = { Text("Nueva contraseña") })
                        Spacer(Modifier.height(12.dp))
                        Text("Confirmar nueva contraseña", fontSize = 13.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(value = confirmarContrasena, onValueChange = { confirmarContrasena = it; editError = "" },
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(10.dp),
                            placeholder = { Text("Confirmar contraseña") })
                        if (editError.isNotEmpty()) { Spacer(Modifier.height(8.dp)); Text(editError, color = Color.Red, fontSize = 13.sp) }
                        if (editSuccess.isNotEmpty()) { Spacer(Modifier.height(8.dp)); Text(editSuccess, color = verdeOscuro, fontSize = 13.sp, fontWeight = FontWeight.Bold) }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            when {
                                nuevoNombre.isBlank() -> editError = "El nombre no puede estar vacío"
                                contrasenaActual.isBlank() -> editError = "Ingresa tu contraseña actual"
                                nuevaContrasena.isNotEmpty() && nuevaContrasena.length < 4 -> editError = "Mínimo 4 caracteres"
                                nuevaContrasena.isNotEmpty() && nuevaContrasena != confirmarContrasena -> editError = "Las contraseñas no coinciden"
                                else -> {
                                    scope.launch {
                                        cargando = true
                                        try {
                                            val resp = apiEditarUsuario(
                                                idUsuario = idUsuario,
                                                nuevoNombre = nuevoNombre.trim(),
                                                contrasenaActual = contrasenaActual,
                                                nuevaContrasena = nuevaContrasena.ifBlank { null }
                                            )
                                            if (resp.ok == true) {
                                                usuarioActual = nuevoNombre.trim()
                                                nombreMostrar = usuarioActual.replaceFirstChar { it.uppercase() }
                                                Storage.guardarString("usuario_actual", usuarioActual)
                                                editSuccess = "✅ Perfil actualizado"
                                                contrasenaActual = ""; nuevaContrasena = ""; confirmarContrasena = ""
                                            } else { editError = resp.error ?: "Error al actualizar" }
                                        } catch (e: Exception) { editError = "Error de conexión. Verifica el servidor." }
                                        cargando = false
                                    }
                                }
                            }
                        },
                        enabled = !cargando,
                        colors = ButtonDefaults.buttonColors(containerColor = verdeOscuro),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        if (cargando) CircularProgressIndicator(color = Color.White, modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        else Text("Guardar", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { mostrarEditarDialog = false; editError = ""; editSuccess = ""; contrasenaActual = ""; nuevaContrasena = ""; confirmarContrasena = "" }) {
                        Text("Cancelar", color = Color.Gray)
                    }
                }
            )
        }

        // ── DIALOG ELIMINAR ─────────────────────────────────────
        if (mostrarEliminarDialog) {
            AlertDialog(
                onDismissRequest = { mostrarEliminarDialog = false },
                containerColor = Color.White, shape = RoundedCornerShape(16.dp),
                title = { Text("Eliminar cuenta", fontWeight = FontWeight.Bold, color = rojo) },
                text = { Text("¿Estás seguro? Esta acción eliminará tu cuenta y todos tus datos.", fontSize = 14.sp, color = Color.DarkGray) },
                confirmButton = {
                    Button(onClick = {
                        scope.launch {
                            try { apiEliminarUsuario(idUsuario) } catch (e: Exception) { }
                            mostrarEliminarDialog = false
                            navigator.popUntilRoot(); navigator.replace(LoginScreen())
                        }
                    }, colors = ButtonDefaults.buttonColors(containerColor = rojo), shape = RoundedCornerShape(12.dp)) {
                        Text("Eliminar", color = Color.White)
                    }
                },
                dismissButton = { TextButton(onClick = { mostrarEliminarDialog = false }) { Text("Cancelar", color = Color.Gray) } }
            )
        }

        // ── CONTENIDO ───────────────────────────────────────────
        Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFFF8E1)), contentAlignment = Alignment.Center) {
            Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 32.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Box(modifier = Modifier.size(110.dp).clip(CircleShape), contentAlignment = Alignment.Center) {
                    if (imagenUsuario != null) {
                        Image(painter = imagenUsuario, contentDescription = "Foto", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                    } else {
                        Box(modifier = Modifier.fillMaxSize().background(verdeOscuro, CircleShape), contentAlignment = Alignment.Center) {
                            Text(nombreMostrar.firstOrNull()?.toString() ?: "?", fontSize = 48.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text(nombreMostrar, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = verdeOscuro, textAlign = TextAlign.Center)
                Text("CoShop App", fontSize = 13.sp, color = Color.Gray)
                Spacer(Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = { nuevoNombre = usuarioActual; contrasenaActual = ""; nuevaContrasena = ""; confirmarContrasena = ""; editError = ""; editSuccess = ""; mostrarEditarDialog = true },
                        modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = verdeOscuro), shape = RoundedCornerShape(12.dp)) {
                        Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White)
                        Spacer(Modifier.width(6.dp)); Text("Editar", color = Color.White)
                    }
                    Button(onClick = { mostrarEliminarDialog = true },
                        modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = rojo), shape = RoundedCornerShape(12.dp)) {
                        Icon(Icons.Default.Delete, contentDescription = null, tint = Color.White)
                        Spacer(Modifier.width(6.dp)); Text("Eliminar", color = Color.White)
                    }
                }
                Spacer(Modifier.height(20.dp))

                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(4.dp)) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Información", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = verdeOscuro, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(12.dp))
                        listOf("Nombre" to nombreMostrar, "Correo" to Storage.obtenerString("correo_actual", "—"), "Versión" to "CoShop v1.0", "Plataforma" to "Android / iOS").forEachIndexed { i, (label, value) ->
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(label, color = Color.Gray, fontSize = 13.sp)
                                Text(value, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            }
                            if (i < 3) { Spacer(Modifier.height(8.dp)); HorizontalDivider(); Spacer(Modifier.height(8.dp)) }
                        }
                    }
                }
            }
        }
    }
}