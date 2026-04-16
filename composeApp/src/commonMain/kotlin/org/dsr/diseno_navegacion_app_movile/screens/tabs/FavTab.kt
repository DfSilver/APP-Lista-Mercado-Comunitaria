package org.dsr.diseno_navegacion_app_movile.screens.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import kotlinx.coroutines.launch
import network.*
import org.dsr.diseno_navegacion_app_movile.Storage
import org.dsr.diseno_navegacion_app_movile.model.Companero

object FavTab : Tab {

    override val options: TabOptions
        @Composable
        get() = TabOptions(
            index = 1u,
            title = "Compañeros",
            icon = rememberVectorPainter(Icons.Default.Group)
        )

    @Composable
    override fun Content() {

        val verdeOscuro = Color(0xFF4A5E3A)
        val scope = rememberCoroutineScope()

        val idLista = Storage.obtenerString("id_lista", "0").toIntOrNull() ?: 0
        val idUsuarioActual = Storage.obtenerString("id_usuario", "0").toIntOrNull() ?: 0

        val companeros = remember { mutableStateListOf<Companero>() }

        var cargando by remember { mutableStateOf(true) }
        var correoNuevo by remember { mutableStateOf("") }
        var errorMsg by remember { mutableStateOf("") }
        var successMsg by remember { mutableStateOf("") }
        var agregando by remember { mutableStateOf(false) }

        /* ================= CARGAR ================= */
        LaunchedEffect(idLista) {
            if (idLista == 0) {
                cargando = false
                return@LaunchedEffect
            }

            cargando = true
            try {
                companeros.clear()
                companeros.addAll(apiListarCompaneros(idLista))
            } catch (e: Exception) {
                errorMsg = "Error cargando compañeros"
            }
            cargando = false
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFF8E1))
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("👥 Compañeros", fontSize = 24.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(20.dp))

            /* ================= AGREGAR ================= */
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {

                    OutlinedTextField(
                        value = correoNuevo,
                        onValueChange = {
                            correoNuevo = it
                            errorMsg = ""
                            successMsg = ""
                        },
                        placeholder = { Text("correo@ejemplo.com") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(10.dp))

                    Button(
                        onClick = {
                            scope.launch {
                                agregando = true
                                try {
                                    val resp = apiAgregarCompanero(idLista, correoNuevo)

                                    if (resp.ok == true) {
                                        companeros.clear()
                                        companeros.addAll(apiListarCompaneros(idLista))

                                        successMsg = "Agregado correctamente"
                                        correoNuevo = ""
                                    } else {
                                        errorMsg = resp.error ?: "Error"
                                    }
                                } catch (e: Exception) {
                                    errorMsg = "Error conexión"
                                }
                                agregando = false
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (agregando) "Agregando..." else "Agregar")
                    }

                    if (errorMsg.isNotEmpty()) Text(errorMsg, color = Color.Red)
                    if (successMsg.isNotEmpty()) Text(successMsg, color = Color.Green)
                }
            }

            Spacer(Modifier.height(20.dp))

            /* ================= LISTA ================= */
            if (cargando) {
                CircularProgressIndicator()
            } else if (companeros.isEmpty()) {
                Text("No hay compañeros aún")
            } else {

                companeros.forEach { c ->

                    Card(
                        modifier = Modifier.fillMaxWidth().padding(4.dp)
                    ) {
                        Row(
                            Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Box(
                                modifier = Modifier.size(40.dp)
                                    .background(verdeOscuro, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    c.nombre.firstOrNull()?.uppercase() ?: "?",
                                    color = Color.White
                                )
                            }

                            Spacer(Modifier.width(10.dp))

                            Column(Modifier.weight(1f)) {
                                Text(c.nombre, fontWeight = FontWeight.Bold)
                                Text(c.correo, fontSize = 12.sp)
                            }

                            if (c.idUsuario != idUsuarioActual) {
                                IconButton(
                                    onClick = {
                                        scope.launch {
                                            apiEliminarCompanero(idLista, c.idUsuario)
                                            companeros.remove(c)
                                        }
                                    }
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = null)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}