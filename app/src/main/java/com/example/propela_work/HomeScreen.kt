package com.example.propela_work

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- COLORES DEL TEMA (Basados en tu Tailwind) ---
val BgColor = Color(0xFFF8F9FF)
val TextColor = Color(0xFF121C2A)
val SecondaryTextColor = Color(0xFF555F70)
val PrimaryOrange = Color(0xFFFF6B00)
val PrimaryLight = Color(0xFFFFDBCC)
val PrimaryDark = Color(0xFFA04100)
val TertiaryBlue = Color(0xFF059EFF)

@Composable
fun HomeScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
    ) {
        // 1. Fondos Animados (Blobs)
        AnimatedBlobsBackground()

        // 2. Contenido Principal Scrollable
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 100.dp) // Espacio para el BottomNav que viene del Scaffold
        ) {
            Spacer(modifier = Modifier.height(100.dp)) // Espacio para el Header

            // Sección: Servicios
            ServiciosSection()

            Spacer(modifier = Modifier.height(24.dp))

            // Sección: Expertos Cerca de Ti (Mapa)
            MapSection()

            Spacer(modifier = Modifier.height(24.dp))

            // Sección: Top Profesionales
            TopProfesionalesSection()
        }

        // 3. Floating Header (Arriba)
        FloatingHeader()
    }
}

// --- FONDOS ANIMADOS ---
@Composable
fun AnimatedBlobsBackground() {
    val infiniteTransition = rememberInfiniteTransition(label = "blobs")

    val move1 by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 40f,
        animationSpec = infiniteRepeatable(tween(8000, easing = LinearEasing), RepeatMode.Reverse), label = ""
    )
    val move2 by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = -50f,
        animationSpec = infiniteRepeatable(tween(10000, easing = LinearEasing), RepeatMode.Reverse), label = ""
    )

    Box(modifier = Modifier.fillMaxSize()) {
        // Blob 1 (Naranja)
        Box(
            modifier = Modifier
                .offset(x = (-30).dp + move1.dp, y = (-30).dp + move1.dp)
                .size(300.dp)
                .background(Brush.radialGradient(listOf(PrimaryOrange.copy(alpha = 0.3f), Color.Transparent)))
        )
        // Blob 2 (Azul)
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = 50.dp + move2.dp, y = move2.dp)
                .size(350.dp)
                .background(Brush.radialGradient(listOf(TertiaryBlue.copy(alpha = 0.2f), Color.Transparent)))
        )
        // Blob 3 (Naranja Oscuro)
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = move2.dp, y = 50.dp - move1.dp)
                .size(250.dp)
                .background(Brush.radialGradient(listOf(PrimaryDark.copy(alpha = 0.2f), Color.Transparent)))
        )
    }
}

// --- HEADER FLOTANTE ---
@Composable
fun FloatingHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .padding(top = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .glassmorphism(RoundedCornerShape(100))
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Avatar Placeholder
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(Color(0xFFD0DBED), Color(0xFFF8F9FF))))
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = SecondaryTextColor)
                }
                Text("Hola, Carlos", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextColor)
            }

            // Search Button
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Brush.linearGradient(listOf(PrimaryLight, PrimaryOrange)), CircleShape)
                    .shadow(8.dp, CircleShape, spotColor = PrimaryOrange),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
            }
        }
    }
}

// --- SECCIÓN SERVICIOS ---
@Composable
fun ServiciosSection() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .glassmorphism(RoundedCornerShape(16.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text("Servicios", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextColor)
            Text("Ver todos", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = PrimaryOrange, modifier = Modifier.clickable { })
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ServiceCard("Plomería", Icons.Default.WaterDrop, Color(0xFF00B4D8))
                ServiceCard("Enfermería", Icons.Default.Favorite, Color(0xFFEF476F))
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ServiceCard("Electricidad", Icons.Default.Bolt, Color(0xFFFFD166))
                ServiceCard("Carpintería", Icons.Default.HomeRepairService, Color(0xFF118AB2))
            }
        }
    }
}

@Composable
fun ServiceCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, iconColor: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .glassmorphism(RoundedCornerShape(24.dp))
            .clickable { }
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.verticalGradient(listOf(iconColor.copy(alpha = 0.6f), Color.Black.copy(alpha = 0.8f))))
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.2f),
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.Center)
                    .offset(x = 20.dp, y = -10.dp)
            )

            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
                    .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(100))
                    .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(100))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                Text(title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

// --- SECCIÓN MAPA ---
@Composable
fun MapSection() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .glassmorphism(RoundedCornerShape(16.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text("Expertos Cerca de Ti", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextColor)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .glassmorphism(RoundedCornerShape(24.dp))
                .padding(4.dp)
        ) {
            // Fondo simulando mapa
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFFEAF1FF), Color(0xFFF8F9FF))))
                    .border(1.dp, Color(0xFFD0DBED), RoundedCornerShape(20.dp))
            ) {
                // Pines Animados
                BouncingPin(Alignment.TopStart, Icons.Default.WaterDrop, PrimaryOrange, 30.dp, 40.dp, 0)
                BouncingPin(Alignment.TopEnd, Icons.Default.Bolt, TertiaryBlue, 50.dp, 60.dp, 300)

                // Botón "Ver en mapa"
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.5f),
                        contentColor = TextColor
                    ),
                    shape = RoundedCornerShape(100),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                        .border(1.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(100))
                ) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = PrimaryOrange, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Ver en mapa", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun BoxScope.BouncingPin(align: Alignment, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, offsetX: androidx.compose.ui.unit.Dp, offsetY: androidx.compose.ui.unit.Dp, delayMs: Int) {
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val yOffset by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = -15f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing, delayMillis = delayMs),
            repeatMode = RepeatMode.Reverse
        ), label = ""
    )

    Box(modifier = Modifier
        .align(align)
        .offset(x = if(align == Alignment.TopStart) offsetX else -offsetX, y = offsetY + yOffset.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(color, CircleShape)
                .border(2.dp, Color.White, CircleShape)
                .shadow(8.dp, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
        }
    }
}

// --- SECCIÓN TOP PROFESIONALES (MEJORADA) ---
@Composable
fun TopProfesionalesSection() {
    Column {
        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .glassmorphism(RoundedCornerShape(16.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text("Top Profesionales", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextColor)
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { ProfesionalCard("Maria Gonzalez", "Plomera", "4.9", Color(0xFF00B4D8)) }
            item { ProfesionalCard("Roberto Silva", "Electricista", "4.8", Color(0xFFFFD166)) }
            item { ProfesionalCard("Ana Lopez", "Enfermera", "5.0", Color(0xFFEF476F)) }
        }
    }
}

@Composable
fun ProfesionalCard(name: String, profession: String, rating: String, colorTheme: Color) {
    Column(
        modifier = Modifier
            .width(160.dp)
            .glassmorphism(RoundedCornerShape(24.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar con Check Verificado
        Box(contentAlignment = Alignment.BottomCenter) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(colorTheme.copy(alpha = 0.2f))
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = colorTheme, modifier = Modifier.size(40.dp))
            }
            Box(
                modifier = Modifier
                    .offset(y = 6.dp)
                    .background(Color(0xFF10B981), CircleShape)
                    .border(2.dp, Color.White, CircleShape)
                    .padding(2.dp)
            ) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextColor, maxLines = 1, overflow = TextOverflow.Ellipsis)

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = profession,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = SecondaryTextColor,
            modifier = Modifier
                .background(Color.White.copy(alpha = 0.6f), RoundedCornerShape(100))
                .padding(horizontal = 8.dp, vertical = 2.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .background(Color.White.copy(alpha = 0.6f), RoundedCornerShape(100))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Icon(Icons.Rounded.Star, contentDescription = null, tint = PrimaryOrange, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(rating, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = TextColor)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp)
        ) {
            Text("Contactar", fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
    }
}
// --- MODIFICADOR DE CRISTAL (Pégalo al final de HomeScreen.kt) ---
fun Modifier.glassmorphism(shape: androidx.compose.ui.graphics.Shape): Modifier {
    return this
        .clip(shape)
        .background(
            androidx.compose.ui.graphics.Brush.linearGradient(
                colors = listOf(
                    androidx.compose.ui.graphics.Color.White.copy(alpha = 0.6f),
                    androidx.compose.ui.graphics.Color.White.copy(alpha = 0.2f)
                )
            )
        )
        .border(1.5.dp, androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f), shape)
        .shadow(elevation = 16.dp, shape = shape, spotColor = androidx.compose.ui.graphics.Color(0x33000000))
}