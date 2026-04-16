package org.dsr.diseno_navegacion_app_movile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BeigeClaro = Color(0xFFFFF8E1)
private val RojoPrincipal = Color(0xFFE91E63)

@Composable
fun Go8hopTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = RojoPrincipal,
            background = BeigeClaro,
            surface = BeigeClaro
        ),
        content = content
    )
}
