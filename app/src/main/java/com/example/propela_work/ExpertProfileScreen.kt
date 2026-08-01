package com.example.propela_work

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- MODELOS DE DATOS (MOCK / QUEMADOS) ---
data class RecentWork(
    val title: String,
    val category: String,
    val colorGradient: List<Color> // Usamos degradados elegantes para maquetar
)

data class ClientReview(
    val clientName: String,
    val rating: Int,
    val date: String,
    val comment: String
)

@Composable
fun ExpertProfileScreen(
    professionalId: String = "1",
    onBackClick: () -> Unit = {}
) {
    // Datos temporalmente "quemados"
    val recentWorks = listOf(
        RecentWork("Rediseño de Oficina", "Branding y Espacios", listOf(Color(0xFF3E2723), Color(0xFF1B0000))),
        RecentWork("Concepto Eco-Hogar", "Arquitectura Sostenible", listOf(Color(0xFF003357), Color(0xFF001122))),
        RecentWork("Artesanía en Madera", "Carpintería Artesanal", listOf(Color(0xFF555F70), Color(0xFF121C2A)))
    )

    val reviews = listOf(
        ClientReview("Mark Sanders", 5, "hace 2 días", "Olivia entregó mucho más allá de las expectativas. Su atención al detalle y comprensión de nuestras necesidades fue increíble."),
        ClientReview("Sarah Chen", 4, "hace 1 semana", "Profesional, puntual y muy creativa. Nos ayudó a renovar la marca en tiempo récord.")
    )

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FF))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // --- 1. HERO HEADER SECTION (Foto + Nombre + Stats) ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(540.dp)
            ) {
                // Imagen de Portada/Perfil (Simulada con un degradado de alta calidad)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFFD0DBED),
                                    Color(0xFFFFEADF),
                                    Color(0xFFF8F9FF)
                                )
                            )
                        )
                ) {
                    // Ícono de avatar central gigante si no hay foto
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier
                            .size(200.dp)
                            .align(Alignment.Center),
                        tint = Color(0xFF555F70).copy(alpha = 0.3f)
                    )
                }

                // Botones Top (Cerrar y Más)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    GlassIconButton(icon = Icons.Default.Close, onClick = onBackClick)
                    GlassIconButton(icon = Icons.Default.MoreHoriz, onClick = {})
                }

                // Información del Perfil Encima de la Foto (Bottom)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 20.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Olivia Beits",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF121C2A)
                    )
                    Text(
                        text = "@olivia_be",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFFF6B00)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Botones Seguir / Chat
                    Row(
                        modifier = Modifier.fillMaxWidth(0.9f),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B00)),
                            shape = CircleShape
                        ) {
                            Text("Seguir", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }

                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.7f))
                                .border(1.dp, Color.White, CircleShape)
                                .clickable { }
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Outlined.ChatBubbleOutline, contentDescription = "Chat", tint = Color(0xFFFF6B00))
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // --- TARJETA DE ESTADÍSTICAS (Stats Overlay Card Glass) ---
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(8.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color.White.copy(alpha = 0.75f))
                            .border(1.dp, Color.White, RoundedCornerShape(24.dp))
                            .padding(vertical = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatItem(value = "8+", label = "Años Exp.")
                        Divider(modifier = Modifier.height(30.dp).width(1.dp), color = Color(0xFFE2BFB0).copy(alpha = 0.5f))
                        StatItemWithStar(value = "4.9", label = "Valoración")
                        Divider(modifier = Modifier.height(30.dp).width(1.dp), color = Color(0xFFE2BFB0).copy(alpha = 0.5f))
                        StatItem(value = "1.2K", label = "Trabajos")
                    }
                }
            }

            // --- 2. CONTENIDO PRINCIPAL (Sobre la Experta, Trabajos, Reseñas) ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(28.dp)
            ) {
                // --- Sobre la Experta ---
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Sobre la Experta", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF121C2A))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color.White.copy(alpha = 0.7f))
                            .border(1.dp, Color.White, RoundedCornerShape(20.dp))
                            .padding(16.dp)
                    ) {
                        Column {
                            Text(
                                text = "Soy una diseñadora y consultora profesional enfocada en crear experiencias digitales e identidad de marca impactantes y centradas en el usuario. Con más de 8 años en la industria.",
                                color = Color(0xFF5A4136),
                                fontSize = 15.sp,
                                lineHeight = 22.sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TagItem("Diseño UI/UX")
                                TagItem("Consultoría")
                            }
                        }
                    }
                }

                // --- Trabajos Recientes ---
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Trabajos Recientes", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF121C2A))
                        Text("Ver todo", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF6B00))
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        items(recentWorks) { work ->
                            RecentWorkCard(work = work)
                        }
                    }
                }

                // --- Reseñas de Clientes ---
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Reseñas de Clientes", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF121C2A))

                    reviews.forEach { review ->
                        ReviewCard(review = review)
                    }
                }

                Spacer(modifier = Modifier.height(100.dp)) // Espacio para el botón flotante inferior
            }
        }

        // --- 3. BARRA INFERIOR FLOTANTE (CTA Reservar) ---
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(12.dp, CircleShape, spotColor = Color.Black.copy(alpha = 0.1f))
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.85f))
                    .border(1.dp, Color.White, CircleShape)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { /* Acción de reserva */ },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B00)),
                    shape = CircleShape
                ) {
                    Icon(Icons.Default.CalendarToday, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reservar Servicio", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }

                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color(0xFFE2BFB0).copy(alpha = 0.5f), CircleShape)
                        .clickable { }
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Share, contentDescription = "Compartir", tint = Color(0xFFFF6B00))
                }
            }
        }
    }
}

// --- SUB-COMPONENTES AUXILIARES ---

@Composable
fun GlassIconButton(icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(42.dp)
            .shadow(2.dp, CircleShape)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.6f))
            .border(1.dp, Color.White, CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = Color(0xFF121C2A))
    }
}

@Composable
fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF121C2A))
        Text(label, fontSize = 12.sp, color = Color(0xFF555F70))
    }
}

@Composable
fun StatItemWithStar(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF121C2A))
            Spacer(modifier = Modifier.width(2.dp))
            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFF6B00), modifier = Modifier.size(16.dp))
        }
        Text(label, fontSize = 12.sp, color = Color(0xFF555F70))
    }
}

@Composable
fun TagItem(text: String) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(Color(0xFFE6EEFF))
            .border(1.dp, Color(0xFFE2BFB0).copy(alpha = 0.4f), CircleShape)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(text, fontSize = 12.sp, color = Color(0xFFFF6B00), fontWeight = FontWeight.Bold)
    }
}

@Composable
fun RecentWorkCard(work: RecentWork) {
    Box(
        modifier = Modifier
            .width(240.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.8f))
            .border(1.dp, Color.White, RoundedCornerShape(16.dp))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .background(Brush.verticalGradient(work.colorGradient))
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(work.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF121C2A))
                Text(work.category, fontSize = 12.sp, color = Color(0xFF555F70))
            }
        }
    }
}

@Composable
fun ReviewCard(review: ClientReview) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.7f))
            .border(1.dp, Color.White, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(review.clientName, fontWeight = FontWeight.Bold, color = Color(0xFF121C2A))
                Text(review.date, fontSize = 12.sp, color = Color(0xFF8E9AAA))
            }
            Row {
                repeat(review.rating) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFF6B00), modifier = Modifier.size(16.dp))
                }
            }
            Text(review.comment, fontSize = 14.sp, color = Color(0xFF5A4136), lineHeight = 20.sp)
        }
    }
}