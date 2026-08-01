package com.example.propela_work

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
// 🔴 CORREGIDO: Ahora apunta al paquete de Propela Work
import com.example.propela_work.ui.theme.PropelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // 1. Le indica a Android usar TODA la pantalla (Edge-to-Edge)
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            PropelaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent // Quitamos el fondo blanco base
                ) {
                    AppNavigation()
                }
            }
        }
    }
}