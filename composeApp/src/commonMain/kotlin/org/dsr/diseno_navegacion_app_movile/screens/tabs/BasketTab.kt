package org.dsr.diseno_navegacion_app_movile.screens.tabs

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import org.dsr.diseno_navegacion_app_movile.model.Producto

object BasketTab : Tab {

    override val options: TabOptions
        @Composable
        get() = TabOptions(
            index = 2u,
            title = "Lista",
            icon = rememberVectorPainter(Icons.Default.ShoppingCart)
        )

    @Composable
    override fun Content() {
        val verdeOscuro = Color(0xFF4A5E3A)
        val scope = rememberCoroutineScope()
        val idLista = Storage.obtenerString("id_lista", "1").toIntOrNull() ?: 1

        val productos = remember { mutableStateListOf<Producto>() }
        var cargando by remember { mutableStateOf(true) }
        var productoNombre by remember { mutableStateOf("") }
        var cantidad by remember { mutableStateOf("") }
        var expandido by remember { mutableStateOf(false) }
        var errorMsg by remember { mutableStateOf("") }

        // Diálogo editar
        var mostrarEditarDialog by remember { mutableStateOf(false) }
        var productoEditando by remember { mutableStateOf<Producto?>(null) }
        var nuevoNombreEditar by remember { mutableStateOf("") }
        var nuevaCantidadEditar by remember { mutableStateOf("") }
        var editError by remember { mutableStateOf("") }

        LaunchedEffect(Unit) {
            cargando = true
            productos.clear()
            productos.addAll(apiListarProductos(idLista))
            cargando = false
        }

        // ── DIALOG EDITAR PRODUCTO ──────────────────────────────
        if (mostrarEditarDialog && productoEditando != null) {
            AlertDialog(
                onDismissRequest = { mostrarEditarDialog = false; editError = "" },
                containerColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                title = { Text("Editar producto", fontWeight = FontWeight.Bold, color = verdeOscuro) },
                text = {
                    Column {
                        Text("Nombre", fontSize = 13.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(
                            value = nuevoNombreEditar,
                            onValueChange = { nuevoNombreEditar = it; editError = "" },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp)
                        )
                        Spacer(Modifier.height(12.dp))
                        Text("Cantidad", fontSize = 13.sp, color = Color.Gray)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(
                            value = nuevaCantidadEditar,
                            onValueChange = { nuevaCantidadEditar = it; editError = "" },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp)
                        )
                        if (editError.isNotEmpty()) {
                            Spacer(Modifier.height(6.dp))
                            Text(editError, color = Color.Red, fontSize = 12.sp)
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (nuevoNombreEditar.isBlank()) { editError = "Escribe un nombre"; return@Button }
                            val cant = nuevaCantidadEditar.toIntOrNull()
                            if (cant == null || cant < 1) { editError = "Cantidad inválida"; return@Button }
                            scope.launch {
                                val p = productoEditando!!
                                // Eliminar y volver a crear con el nuevo nombre
                                apiEliminarProducto(p.idProducto)
                                val resp = apiAgregarProducto(nuevoNombreEditar.trim(), cant, idLista)
                                if (resp.ok == true) {
                                    val idx = productos.indexOf(p)
                                    if (idx >= 0) {
                                        productos[idx] = p.copy(
                                            idProducto = resp.idProducto ?: p.idProducto,
                                            nombre = nuevoNombreEditar.trim(),
                                            cantidad = cant
                                        )
                                    }
                                    mostrarEditarDialog = false
                                    editError = ""
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = verdeOscuro),
                        shape = RoundedCornerShape(10.dp)
                    ) { Text("Guardar", color = Color.White) }
                },
                dismissButton = {
                    TextButton(onClick = { mostrarEditarDialog = false; editError = "" }) {
                        Text("Cancelar", color = Color.Gray)
                    }
                }
            )
        }

        Box(
            modifier = Modifier.fillMaxSize().background(Color(0xFFFFF8E1)),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("🛒 Lista de Compras", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))

                if (cargando) {
                    CircularProgressIndicator(color = verdeOscuro)
                } else {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {

                            if (productos.isEmpty()) {
                                Text("No hay productos. ¡Agrega el primero!", color = Color.Gray, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
                            }

                            productos.forEachIndexed { index, item ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Nombre del producto
                                    Text(item.nombre, fontSize = 15.sp, modifier = Modifier.weight(1f))

                                    // Botón −
                                    Surface(shape = RoundedCornerShape(50), color = verdeOscuro, modifier = Modifier.size(30.dp)) {
                                        Box(contentAlignment = Alignment.Center) {
                                            TextButton(
                                                onClick = {
                                                    scope.launch {
                                                        val nueva = item.cantidad - 1
                                                        if (nueva <= 0) {
                                                            apiEliminarProducto(item.idProducto)
                                                            productos.removeAt(index)
                                                        } else {
                                                            apiActualizarProducto(item.idProducto, nueva)
                                                            productos[index] = item.copy(cantidad = nueva)
                                                        }
                                                    }
                                                },
                                                contentPadding = PaddingValues(0.dp)
                                            ) { Text("−", color = Color.White, fontSize = 18.sp) }
                                        }
                                    }

                                    Text("${item.cantidad}", fontSize = 15.sp, modifier = Modifier.padding(horizontal = 10.dp))

                                    // Botón +
                                    Surface(shape = RoundedCornerShape(50), color = verdeOscuro, modifier = Modifier.size(30.dp)) {
                                        Box(contentAlignment = Alignment.Center) {
                                            TextButton(
                                                onClick = {
                                                    scope.launch {
                                                        val nueva = item.cantidad + 1
                                                        apiActualizarProducto(item.idProducto, nueva)
                                                        productos[index] = item.copy(cantidad = nueva)
                                                    }
                                                },
                                                contentPadding = PaddingValues(0.dp)
                                            ) { Text("+", color = Color.White, fontSize = 18.sp) }
                                        }
                                    }

                                    Spacer(Modifier.width(4.dp))

                                    // Botón editar ✏️
                                    IconButton(
                                        onClick = {
                                            productoEditando = item
                                            nuevoNombreEditar = item.nombre
                                            nuevaCantidadEditar = item.cantidad.toString()
                                            editError = ""
                                            mostrarEditarDialog = true
                                        },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(Icons.Default.Edit, contentDescription = "Editar", tint = verdeOscuro, modifier = Modifier.size(17.dp))
                                    }

                                    // Botón eliminar 🗑️
                                    IconButton(
                                        onClick = {
                                            scope.launch {
                                                apiEliminarProducto(item.idProducto)
                                                productos.removeAt(index)
                                            }
                                        },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Red, modifier = Modifier.size(17.dp))
                                    }
                                }
                                if (index < productos.size - 1)
                                    HorizontalDivider(color = Color.LightGray, thickness = 0.5.dp)
                            }

                            HorizontalDivider(color = Color.LightGray, thickness = 0.5.dp)

                            // Sección agregar
                            Row(
                                modifier = Modifier.fillMaxWidth().clickable { expandido = !expandido }.padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("➕ Agregar producto", fontSize = 15.sp, modifier = Modifier.weight(1f), color = verdeOscuro, fontWeight = FontWeight.Medium)
                                Icon(if (expandido) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null, tint = verdeOscuro)
                            }

                            AnimatedVisibility(visible = expandido) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    OutlinedTextField(
                                        value = productoNombre, onValueChange = { productoNombre = it },
                                        placeholder = { Text("Nombre del producto") },
                                        modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(12.dp)
                                    )
                                    Spacer(Modifier.height(8.dp))
                                    OutlinedTextField(
                                        value = cantidad, onValueChange = { cantidad = it },
                                        placeholder = { Text("Cantidad") },
                                        modifier = Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(12.dp)
                                    )
                                    if (errorMsg.isNotEmpty()) { Text(errorMsg, color = Color.Red, fontSize = 12.sp) }
                                    Spacer(Modifier.height(12.dp))
                                    Button(
                                        onClick = {
                                            if (productoNombre.isBlank()) { errorMsg = "Escribe el nombre"; return@Button }
                                            scope.launch {
                                                val cant = cantidad.toIntOrNull() ?: 1
                                                val resp = apiAgregarProducto(productoNombre.trim(), cant, idLista)
                                                if (resp.ok == true) {
                                                    productos.add(Producto(idProducto = resp.idProducto ?: 0, nombre = productoNombre.trim(), cantidad = cant, idLista = idLista))
                                                    productoNombre = ""; cantidad = ""; expandido = false; errorMsg = ""
                                                }
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                        colors = ButtonDefaults.buttonColors(containerColor = verdeOscuro),
                                        shape = RoundedCornerShape(12.dp)
                                    ) { Text("Agregar", color = Color.White) }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}