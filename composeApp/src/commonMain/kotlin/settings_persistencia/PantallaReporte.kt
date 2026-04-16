package org.dsr.diseno_navegacion_app_movile.settings_persistencia

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.dsr.diseno_navegacion_app_movile.AppSettings
import org.dsr.diseno_navegacion_app_movile.settings_persistencia.PantallaFormulario.Companion.KEY_APE
import org.dsr.diseno_navegacion_app_movile.settings_persistencia.PantallaFormulario.Companion.KEY_CARGO
import org.dsr.diseno_navegacion_app_movile.settings_persistencia.PantallaFormulario.Companion.KEY_EMAIL
import org.dsr.diseno_navegacion_app_movile.settings_persistencia.PantallaFormulario.Companion.KEY_ID
import org.dsr.diseno_navegacion_app_movile.settings_persistencia.PantallaFormulario.Companion.KEY_NAME
import org.dsr.diseno_navegacion_app_movile.settings_persistencia.PantallaFormulario.Companion.KEY_SUELDO

class PantallaReporte : Screen {

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val settings  = AppSettings.settings   // ← usa el mismo singleton

        val identificacion = settings.getString(KEY_ID,     "")
        val nombre         = settings.getString(KEY_NAME,   "")
        val apellido       = settings.getString(KEY_APE,    "")
        val email          = settings.getString(KEY_EMAIL,  "")
        val cargo          = settings.getString(KEY_CARGO,  "")
        val sueldo         = settings.getString(KEY_SUELDO, "")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "Reporte de Datos",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    FilaReporte("Identificación", identificacion)
                    FilaReporte("Nombre",         nombre)
                    FilaReporte("Apellidos",       apellido)
                    FilaReporte("E-mail",          email)
                    FilaReporte("Cargo",           cargo)
                    FilaReporte("Sueldo",          sueldo)
                }
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    settings.clear()
                    navigator.popUntilRoot()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Volver y borrar datos")
            }
        }
    }
}

@Composable
private fun FilaReporte(label: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Text(valor, fontSize = 15.sp)
    }
    HorizontalDivider()
}
