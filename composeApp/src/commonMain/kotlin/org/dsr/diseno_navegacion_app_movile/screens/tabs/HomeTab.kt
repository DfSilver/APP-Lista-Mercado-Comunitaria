package org.dsr.diseno_navegacion_app_movile.screens.tabs

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import diseno_navegacion_app_movile.composeapp.generated.resources.Res
import diseno_navegacion_app_movile.composeapp.generated.resources.logo
import org.jetbrains.compose.resources.painterResource

object HomeTab : Tab {

    override val options: TabOptions
        @Composable
        get() = TabOptions(index = 0u, title = "Home", icon = rememberVectorPainter(Icons.Default.Home))

    @Composable
    override fun Content() {
        val verdeOscuro = Color(0xFF4A5E3A)

        Column(
            modifier = Modifier.fillMaxSize().background(Color(0xFFFFF8E1))
                .verticalScroll(rememberScrollState()).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(16.dp))
            Image(
                painter = painterResource(Res.drawable.logo), contentDescription = "Logo",
                modifier = Modifier.size(90.dp).clip(CircleShape), contentScale = ContentScale.Crop
            )
            Spacer(Modifier.height(12.dp))
            Text("CoShop", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = verdeOscuro)
            Text("Lista de compras colaborativa", fontSize = 13.sp, color = Color.Gray)
            Spacer(Modifier.height(20.dp))

            // Card descripción
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = verdeOscuro)) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text("¿Qué es CoShop?", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Aplicación colaborativa que permite a grupos familiares o equipos gestionar listas de compras en tiempo real. Elimina la descoordinación al ir al supermercado.",
                        fontSize = 13.sp, color = Color.White.copy(alpha = 0.9f), lineHeight = 19.sp
                    )
                }
            }
            Spacer(Modifier.height(12.dp))

            // Funcionalidades
            val funciones = listOf(
                "🛒" to Pair("Gestiona tu lista", "Agrega, edita y elimina productos fácilmente."),
                "👥" to Pair("Comparte con tu equipo", "Agrega compañeros por correo para compartir la lista."),
                "✏️" to Pair("Edita en tiempo real", "Todos los cambios se guardan en la base de datos."),
                "👤" to Pair("Perfil personalizado", "Edita tu nombre o contraseña desde la pestaña Perfil.")
            )
            funciones.forEach { (emoji, info) ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(emoji, fontSize = 26.sp, modifier = Modifier.width(40.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(info.first, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = verdeOscuro)
                            Text(info.second, fontSize = 12.sp, color = Color.Gray, lineHeight = 17.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Info académica
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("📚 Información académica", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = verdeOscuro)
                    Spacer(Modifier.height(10.dp))
                    listOf(
                        "Asignatura" to "Desarrollo de App Móviles",
                        "Docente" to "Yamil Buenaño Palacios",
                        "Entrega" to "17 de abril · 11:00 am · GO-205",
                        "Equipo" to "D. Moreno / I. Hernandez"
                    ).forEach { (label, value) ->
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(label, fontSize = 12.sp, color = Color.Gray)
                            Text(value, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = verdeOscuro)
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}