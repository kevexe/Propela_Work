package com.example.propela_work

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.FlashOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

// --- MODELO DE DATOS ---
data class ServiceCategory(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val searchTags: List<String>,
    val gradientColors: List<Color>
)

@Composable
fun CategorySearchScreen(onCategoryClick: (String) -> Unit = {}) {
    val meshBackground = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF8F9FF),
            Color(0xFFEAF1FF),
            Color(0xFFFFEADF)
        )
    )

    var searchQuery by remember { mutableStateOf("") }
    val filters = listOf("Todos", "Populares", "Urgentes", "Mantenimiento")

    val allCategories = listOf(
        ServiceCategory("Carpintería", "Muebles y reparaciones", Icons.Default.Build, listOf("carpintero", "madera"), listOf(Color(0xFF3E2723), Color(0xFF1B0000))),
        ServiceCategory("Electricidad", "Instalaciones y arreglos", Icons.Rounded.FlashOn, listOf("luz", "cables"), listOf(Color(0xFF001D35), Color(0xFF000000))),
        ServiceCategory("Plomería", "Fugas y tuberías", Icons.Default.Plumbing, listOf("agua", "fuga"), listOf(Color(0xFF003357), Color(0xFF001122))),
        ServiceCategory("Pintura", "Interiores y exteriores", Icons.Default.FormatPaint, listOf("pintor", "pared"), listOf(Color(0xFF555F70), Color(0xFF121C2A)))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(meshBackground)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            // Le damos padding abajo para que el último elemento no quede tapado por tu FloatingGlassBottomBar
            contentPadding = PaddingValues(top = 24.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // 1. BARRA DE BÚSQUEDA
            item {
                GlassSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
            }

            // 2. CHIPS DE FILTRO
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filters) { filter ->
                        FilterChipItem(text = filter, isSelected = filter == "Todos")
                    }
                }
            }

            // 3. SECCIÓN: DESTACADOS
            item {
                Text(
                    text = "Destacados",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF121C2A),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                FeaturedServiceCard()
            }

            // 4. SECCIÓN: CATEGORÍAS
            item {
                Text(
                    text = "Categorías",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF121C2A),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            items(allCategories) { category ->
                CategoryCard(
                    category = category,
                    onClick = { onCategoryClick(category.title) }
                )
            }
        }
    }
}

// --- COMPONENTES VISUALES ---

@Composable
fun GlassSearchBar(query: String, onQueryChange: (String) -> Unit) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("¿Qué servicio necesitas hoy?", color = Color(0xFF555F70)) },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF555F70))
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .shadow(4.dp, CircleShape, spotColor = Color.Black.copy(alpha = 0.05f))
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.4f))
            .border(1.dp, Color.White.copy(alpha = 0.8f), CircleShape),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = Color(0xFFFF6B00),
        ),
        singleLine = true
    )
}

@Composable
fun FilterChipItem(text: String, isSelected: Boolean) {
    val bgColor = if (isSelected) Color(0xFFFF6B00).copy(alpha = 0.15f) else Color.White.copy(alpha = 0.3f)
    val borderColor = if (isSelected) Color(0xFFFF6B00) else Color.White.copy(alpha = 0.5f)
    val textColor = if (isSelected) Color(0xFF121C2A) else Color(0xFF555F70)

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(bgColor)
            .border(1.dp, borderColor, CircleShape)
            .clickable { }
            .padding(horizontal = 24.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
        )
    }
}

@Composable
fun FeaturedServiceCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
            .shadow(16.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.3f))
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.verticalGradient(listOf(Color(0xFF4A4A4A), Color(0xFF000000))))
            .clickable { }
    ) {
        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "SERVICIO EXPRESS",
                    color = Color(0xFFFFB693),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Reparación Eléctrica Urgente",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 32.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Solución experta en menos de 1 hora.",
                    color = Color.LightGray,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B00)),
                    modifier = Modifier.shadow(12.dp, CircleShape, spotColor = Color(0xFFFF6B00))
                ) {
                    Text("Reservar ahora", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
                    .border(1.dp, Color.White.copy(alpha = 0.6f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.FlashOn, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
            }
        }
    }
}

@Composable
fun CategoryCard(category: ServiceCategory, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.15f))
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.verticalGradient(category.gradientColors))
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.15f))
                    .border(1.dp, Color.White.copy(alpha = 0.4f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(category.icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(verticalArrangement = Arrangement.Center) {
                Text(
                    text = category.title,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = category.subtitle,
                    color = Color(0xFFD1D5DB),
                    fontSize = 16.sp
                )
            }
        }
    }
}