package com.example.propela_work

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FloatingGlassBottomBar(currentRoute: String?, onNavigate: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 24.dp), // Separado de los bordes para flotar
        contentAlignment = Alignment.Center
    ) {
        // --- CONTENEDOR DE CRISTAL ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp) // Altura de la barra
                .shadow(elevation = 16.dp, shape = RoundedCornerShape(100), spotColor = Color(0x26000000))
                .clip(RoundedCornerShape(100))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.85f),
                            Color.White.copy(alpha = 0.65f)
                        )
                    )
                )
                .border(1.5.dp, Color.White.copy(alpha = 0.9f), RoundedCornerShape(100))
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // 1. Casa (Inicio)
            GlassNavItem("Inicio", Icons.Default.Home, currentRoute == Screen.Home.route) { onNavigate(Screen.Home.route) }

            // 2. Lupa (Buscar)
            GlassNavItem("Buscar", Icons.Default.Search, currentRoute == "search_screen") { onNavigate("search_screen") }

            // 3. MAPA (Botón Central Naranja)
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .shadow(8.dp, CircleShape, spotColor = Color(0xFFFF6B00))
                    .clip(CircleShape)
                    .background(Color(0xFFFF6B00))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null, // Sin efecto ripple nativo
                        onClick = { onNavigate(Screen.Map.route) }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Map,
                    contentDescription = "Mapa",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            // 4. Mensajes
            // Usamos Email o Chat dependiendo de los íconos que tengas importados
            GlassNavItem("Mensajes", Icons.Default.Email, currentRoute == "chat_screen") { onNavigate("chat_screen") }

            // 5. Perfil
            GlassNavItem("Perfil", Icons.Default.Person, currentRoute == "profile_screen") { onNavigate("profile_screen") }
        }
    }
}

// --- ITEM INDIVIDUAL (Icono + Texto abajo) ---
@Composable
fun GlassNavItem(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val contentColor = if (isSelected) Color(0xFFFF6B00) else Color(0xFF637381)
    val bgColor = if (isSelected) Color(0xFFFF6B00).copy(alpha = 0.1f) else Color.Transparent

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(26.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            color = contentColor,
            fontSize = 11.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}