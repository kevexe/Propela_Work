package com.example.propela_work

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

// Importaciones de OpenStreetMap (osmdroid)
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.CustomZoomButtonsController
import org.osmdroid.views.MapView

@Composable
fun MapScreen() {
    val context = LocalContext.current

    // Identificador para que los servidores no nos bloqueen
    Configuration.getInstance().userAgentValue = "PropelaApp_Universidad/1.0 (estudiante@universidad.edu.sv)"

    // Esta variable nos permitirá controlar el zoom del mapa desde nuestros botones de Compose
    var mapView by remember { mutableStateOf<MapView?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {

        // --- 1. CAPA DEL FONDO: EL MAPA GRATUITO ---
        AndroidView(
            factory = { ctx ->
                MapView(ctx).apply {
                    mapView = this // Guardamos la referencia del mapa
                    setTileSource(TileSourceFactory.MAPNIK)
                    setMultiTouchControls(true)

                    // Ocultamos los botones de zoom genéricos y feos de la librería
                    zoomController.setVisibility(CustomZoomButtonsController.Visibility.NEVER)

                    // Centrar el mapa al abrir
                    val mapController = controller
                    mapController.setZoom(15.0)
                    val startPoint = GeoPoint(13.6929, -89.2182)
                    mapController.setCenter(startPoint)
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // --- 2. CAPA SUPERIOR: TUS CRISTALES (SIN BORDES) ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp)
        ) {
            GlassTopSearchBar()
            Spacer(modifier = Modifier.height(16.dp))
            GlassCategoryChips()
        }

        // --- 3. CONTROLES INFERIORES: ZOOM Y UBICACIÓN ---
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 110.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Nuevo contenedor estilo píldora para los botones de Zoom
            Column(
                modifier = Modifier
                    .shadow(8.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.15f))
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White)
            ) {
                // Botón Acercar (+)
                IconButton(onClick = { mapView?.controller?.zoomIn() }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Acercar",
                        tint = Color.DarkGray
                    )
                }

                // Divisor sutil entre los botones
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(1.dp)
                        .background(Color.LightGray.copy(alpha = 0.5f))
                        .align(Alignment.CenterHorizontally)
                )

                // Botón Alejar (-)
                IconButton(onClick = { mapView?.controller?.zoomOut() }) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Alejar",
                        tint = Color.DarkGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tu botón de centrar ubicación original (intacto)
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .shadow(10.dp, CircleShape, spotColor = Color.Black.copy(alpha = 0.2f))
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable { /* Lógica GPS futura */ },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MyLocation,
                    contentDescription = "Centrar",
                    tint = Color(0xFFFF6B00),
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun GlassTopSearchBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(64.dp)
            .shadow(12.dp, RoundedCornerShape(32.dp), spotColor = Color.Black.copy(alpha = 0.15f))
            .clip(RoundedCornerShape(32.dp))
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.95f),
                        Color.White.copy(alpha = 0.85f)
                    )
                )
            )
            // LÍNEA BORRADA: Se eliminó el .border(...)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = "Hola, ", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.DarkGray)
            Text(text = "Propela", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFFFF6B00))
        }

        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Buscar",
            tint = Color(0xFFFF6B00),
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun GlassCategoryChips() {
    val categories = listOf("Electricistas", "Plomeros", "Carpinteros", "Limpieza")

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories) { category ->
            Row(
                modifier = Modifier
                    .height(40.dp)
                    .shadow(4.dp, RoundedCornerShape(20.dp), spotColor = Color.Black.copy(alpha = 0.1f))
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White.copy(alpha = 0.9f))
                    // LÍNEA BORRADA: Se eliminó el .border(...)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Build,
                    contentDescription = null,
                    tint = if (category == "Electricistas") Color(0xFFFF6B00) else Color.Gray,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = category,
                    color = if (category == "Electricistas") Color(0xFFFF6B00) else Color.DarkGray,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}