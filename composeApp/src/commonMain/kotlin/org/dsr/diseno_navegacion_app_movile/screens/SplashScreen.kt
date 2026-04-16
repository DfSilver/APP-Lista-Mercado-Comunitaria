package org.dsr.diseno_navegacion_app_movile.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.core.screen.uniqueScreenKey
import cafe.adriel.voyager.navigator.LocalNavigator
import diseno_navegacion_app_movile.composeapp.generated.resources.Res
import diseno_navegacion_app_movile.composeapp.generated.resources.logo
import org.jetbrains.compose.resources.painterResource

class SplashScreen : Screen {

    override val key: ScreenKey = uniqueScreenKey

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current
        val verdeOscuro = Color(0xFF4A5E3A)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFF8E1)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(Res.drawable.logo),
                    contentDescription = "Logo CoShop",
                    modifier = Modifier
                        .size(140.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(24.dp))
                Text(
                    text = "CoShop",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(Modifier.height(8.dp))
                Text("By", fontSize = 14.sp, color = Color.Gray)
                Text("Daniel Felipe Moreno", fontSize = 14.sp, color = Color.Gray)
                Text("Isabella Hernandez", fontSize = 14.sp, color = Color.Gray)
                Spacer(Modifier.height(40.dp))
                Button(
                    onClick = { navigator?.push(LoginScreen()) },
                    colors = ButtonDefaults.buttonColors(containerColor = verdeOscuro),
                    modifier = Modifier.width(160.dp)
                ) {
                    Text("Acceso", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }
}
