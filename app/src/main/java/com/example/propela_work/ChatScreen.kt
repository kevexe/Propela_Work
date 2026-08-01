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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

// --- MODELO DE DATOS ---
data class ChatMessage(
    val id: Int,
    val name: String,
    val lastMessage: String,
    val time: String,
    val unreadCount: Int,
    val isOnline: Boolean = false
)

@Composable
fun ChatScreen( onChatClick: (String) -> Unit = {}) {
    // Fondo de refracción suave (Peach a Pastel Blue)
    val softRefractionBackground = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF9D2BA), // Durazno
            Color(0xFFECE3DD),
            Color(0xFFCDE2F7)  // Azul pastel
        )
    )

    // Datos de prueba basados en tu HTML
    val chatList = listOf(
        ChatMessage(1, "Sara Sanders", "¿Puedes invitarme a cenar?", "12:35", 100, true),
        ChatMessage(2, "Doris Diaz", "Lee este artículo, es asombroso...", "12:35", 99, false),
        ChatMessage(3, "Dorothy Oliver", "¿Dónde estás? Ya llegué.", "12:35", 3, false),
        ChatMessage(4, "Rebecca Fox", "¿Qué necesitas?", "12:35", 0, false),
        ChatMessage(5, "Louisa McCoy", "Lee este artículo, es muy triste...", "12:35", 0, false),
        ChatMessage(6, "Jasmine Freeman", "¿Estás segura?", "12:35", 0, false)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(softRefractionBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // --- HEADER ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Avatar del usuario actual
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .shadow(4.dp, CircleShape, spotColor = Color.Black.copy(alpha = 0.1f))
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.8f))
                            .border(1.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Mi Perfil",
                            tint = Color(0xFFFF6B00),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Hola, Propela",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFFFF6B00)
                    )
                }

                // Botón superior de búsqueda (Opcional según tu diseño)
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.4f))
                        .border(1.dp, Color.White.copy(alpha = 0.6f), CircleShape)
                        .clickable { /* Acción */ },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = Color(0xFFFF6B00),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- BARRA DE BÚSQUEDA ---
            var searchQuery by remember { mutableStateOf("") }
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Buscar conversaciones...", color = Color(0xFF64748B)) },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF64748B))
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                    .clip(RoundedCornerShape(16.dp))
                    .border(2.dp, Color.White.copy(alpha = 0.6f), RoundedCornerShape(16.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White.copy(alpha = 0.6f),
                    unfocusedContainerColor = Color.White.copy(alpha = 0.4f),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Color(0xFFFF6B00)
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(20.dp))

            // --- LISTA DE CHATS ---
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 120.dp), // Espacio para FAB y NavBar
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(chatList) { chat ->
                    ChatItem(chat = chat,
                        onClick = { onChatClick(chat.name) }
                    )
                }
            }
        }

        // --- BOTÓN FLOTANTE (FAB) ---
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 120.dp) // Sube un poco para no chocar con la NavBar
                .size(60.dp)
                .shadow(12.dp, CircleShape, spotColor = Color(0xFFFF6B00).copy(alpha = 0.4f))
                .clip(CircleShape)
                .background(Color(0xFFFF6B00))
                .clickable { /* Acción de nuevo chat */ },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Nuevo Chat",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Composable
fun ChatItem(chat: ChatMessage, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp), spotColor = Color.Black.copy(alpha = 0.04f))
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.5f)) // Efecto Cristal
            .border(1.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(20.dp))
            .clickable { onClick() } // <--- CAMBIO AQUÍ: Ahora ejecuta la función recibida
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // --- AVATAR CON INDICADOR ONLINE ---
        Box(modifier = Modifier.size(56.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(Color(0xFFE2E8F0))
                    .border(1.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Avatar",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(30.dp)
                )
            }

            // Indicador de conexión
            if (chat.isOnline) {
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                        .background(Color(0xFF10B981))
                        .border(2.dp, Color.White, CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        // --- CONTENIDO DEL MENSAJE ---
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = chat.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = chat.lastMessage,
                fontSize = 14.sp,
                color = Color(0xFF64748B),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // --- TIEMPO Y CONTADOR DE NOTIFICACIONES ---
        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = chat.time,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (chat.unreadCount > 0) Color(0xFFFF6B00) else Color(0xFF94A3B8)
            )
            Spacer(modifier = Modifier.height(6.dp))
            if (chat.unreadCount > 0) {
                val displayCount = if (chat.unreadCount > 99) "99+" else chat.unreadCount.toString()
                Box(
                    modifier = Modifier
                        .defaultMinSize(minWidth = 20.dp, minHeight = 20.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFFF6B00))
                        .padding(horizontal = 6.dp, vertical = 2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = displayCount,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}