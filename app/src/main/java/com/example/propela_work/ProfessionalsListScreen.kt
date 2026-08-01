package com.example.propela_work

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- MODELO DE DATOS PARA EL PROFESIONAL ---
data class Professional(
    val id: String,
    val name: String,
    val specialty: String,
    val rating: Double,
    val reviews: Int,
    val pricePerHour: String,
    val avatarColor: Color
)

@Composable
fun ProfessionalsListScreen(
    categoryName: String = "Carpintería",
    onBackClick: () -> Unit = {},
    onProfessionalClick: (String) -> Unit = {}
) {
    // Fondo mesh para mantener la consistencia visual
    val meshBackground = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF8F9FF),
            Color(0xFFEAF1FF),
            Color(0xFFFFEADF)
        )
    )

    // Lista de ejemplo de profesionales
    val professionals = listOf(
        Professional("1", "Carlos Mendoza", "Carpintero Ebanista", 4.9, 128, "$15/hr", Color(0xFF3E2723)),
        Professional("2", "Ana Lucía Ríos", "Restauración de Muebles", 4.7, 85, "$12/hr", Color(0xFFFF6B00)),
        Professional("3", "Jorge Salinas", "Carpintería General", 4.5, 42, "$10/hr", Color(0xFF003357)),
        Professional("4", "Elena Torres", "Diseño de Interiores en Madera", 5.0, 210, "$20/hr", Color(0xFF555F70))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(meshBackground)
            .statusBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // --- TOP APP BAR (Header) ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Botón de regresar con estilo cristal
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .shadow(2.dp, CircleShape, spotColor = Color.Black.copy(alpha = 0.05f))
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.6f))
                        .border(1.dp, Color.White.copy(alpha = 0.8f), CircleShape)
                        .clickable { onBackClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Regresar", tint = Color(0xFF121C2A))
                }

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "Profesionales en $categoryName",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF121C2A)
                )
            }

            // --- LISTA DE PROFESIONALES ---
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(professionals) { professional ->
                    ProfessionalCard(
                        professional = professional,
                        onClick = { onProfessionalClick(professional.id) } // <-- FIX: Se pasa la función con la ID
                    )
                }
            }
        }
    }
}

// --- COMPONENTE: TARJETA DEL PROFESIONAL ---
@Composable
fun ProfessionalCard(
    professional: Professional,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(20.dp), spotColor = Color.Black.copy(alpha = 0.1f))
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.8f))
            .border(1.dp, Color.White, RoundedCornerShape(20.dp))
            .clickable { onClick() } // <-- FIX: Paréntesis agregados para invocar la lambda
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // 1. Avatar
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(professional.avatarColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // 2. Información Principal
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = professional.name,
                    color = Color(0xFF121C2A),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = professional.specialty,
                    color = Color(0xFF555F70),
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Rating
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = Color(0xFFFFB693),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = professional.rating.toString(),
                        color = Color(0xFF121C2A),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        text = " (${professional.reviews} reseñas)",
                        color = Color(0xFF8E9AAA),
                        fontSize = 12.sp
                    )
                }
            }

            // 3. Precio y Botón
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = professional.pricePerHour,
                    color = Color(0xFFFF6B00),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFF6B00).copy(alpha = 0.1f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "Ver perfil",
                        color = Color(0xFFFF6B00),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}