package com.example.propela_work

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Build as RoundedBuildIcon
import androidx.compose.material.icons.rounded.Plumbing
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.sin

// Colores para el nuevo diseño
val OrangePrimary = Color(0xFFFF6B00)
val OrangeGradientStart = Color(0xFFFF8527)

class WelcomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // ¡Aquí volvemos a llamar a la interfaz de bienvenida!
            WelcomeRoot(
                onFinishOnboarding = {
                    // Al terminar, te mandamos a MainActivity en lugar de HomeActivity
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            )
        }
    }
}

// --- CONTROLADOR DE PANTALLAS ---
enum class WelcomeScreenState {
    SPLASH, ONBOARDING
}

@Composable
fun WelcomeRoot(onFinishOnboarding: () -> Unit) {
    var currentScreen by remember { mutableStateOf(WelcomeScreenState.SPLASH) }

    Box(modifier = Modifier.fillMaxSize()) {
        when (currentScreen) {
            WelcomeScreenState.SPLASH -> {
                SplashIntroScreen(
                    onNext = { currentScreen = WelcomeScreenState.ONBOARDING }
                )
            }
            WelcomeScreenState.ONBOARDING -> {
                WelcomeOnboardingScreen(
                    onContinueClicked = onFinishOnboarding
                )
            }
        }
    }
}

// --- 1. PANTALLA SPLASH (NUEVO DISEÑO BIENVENIDO A PROPELA) ---
@Composable
fun SplashIntroScreen(onNext: () -> Unit) {
    val configuration = LocalConfiguration.current
    val screenHeightPx = with(LocalDensity.current) { configuration.screenHeightDp.dp.toPx() }

    var isExiting by remember { mutableStateOf(false) }
    // 1. ESTADO PARA LA ANIMACIÓN DE ENTRADA
    var startEntrance by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    // 2. CREAMOS LA ANIMACIÓN DE LA PELOTA (Escala de 0 a 1)
    val entranceScale by animateFloatAsState(
        targetValue = if (startEntrance) 1f else 0f,
        animationSpec = tween(800, easing = FastOutSlowInEasing),
        label = "EntranceScale"
    )

    // 3. ANIMACIÓN PARA EL TEXTO Y BOTONES (Aparecen suavemente después de la explosión)
    val contentAlpha by animateFloatAsState(
        targetValue = if (startEntrance) 1f else 0f,
        animationSpec = tween(800, delayMillis = 300, easing = LinearEasing),
        label = "ContentAlpha"
    )

    // 4. DISPARAMOS LA ANIMACIÓN AL ABRIR LA APP
    LaunchedEffect(Unit) {
        startEntrance = true
    }

    val exitWaveOffset by animateFloatAsState(
        targetValue = if (isExiting) screenHeightPx else -screenHeightPx,
        animationSpec = tween(1000, easing = LinearEasing), label = "ExitWaveSplash"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // --- FONDO NARANJA CON ANIMACIÓN DE EXPLOSIÓN ---
        Box(modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                scaleX = entranceScale
                scaleY = entranceScale
            }
        ) {
            CurvedOrangeBackground()
        }

        // --- CONTENIDO (LOGO, TEXTOS, MAPA) QUE APARECE CON FADE IN ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 60.dp)
                .graphicsLayer { alpha = contentAlpha }, // Aquí aplicamos la aparición suave
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_trans),
                contentDescription = "Logo Propela",
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Bienvenido a\nPropela",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                lineHeight = 36.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Tu aliado para encontrar expertos\nconfiables, cerca de ti.",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(60.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                // AQUÍ CORREGIMOS EL TAMAÑO DEL MAPA A 250.dp
                Image(
                    painter = painterResource(id = R.drawable.map_pin_3d),
                    contentDescription = "Pin de mapa",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(250.dp)
                        .offset(y = (70).dp)
                )

                AnimatedFloatingIcon(
                    icon = Icons.Rounded.Build,
                    color = Color(0xFF637381),
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .offset(x = 40.dp, y = (-20).dp),
                    delayMs = 0
                )

                AnimatedFloatingIcon(
                    icon = Icons.Rounded.Bolt,
                    color = OrangePrimary,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = (-50).dp, y = 40.dp),
                    delayMs = 400
                )

                AnimatedFloatingIcon(
                    icon = Icons.Rounded.Plumbing,
                    color = Color(0xFF00B4D8),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-60).dp, y = (-60).dp),
                    delayMs = 800
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        if (!isExiting) {
                            scope.launch {
                                isExiting = true
                                delay(1200)
                                onNext()
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = OrangePrimary)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text("Continuar", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(width = 24.dp, height = 8.dp).background(OrangePrimary, CircleShape))
                    Box(modifier = Modifier.size(8.dp).background(Color(0xFFE0E5ED), CircleShape))
                    Box(modifier = Modifier.size(8.dp).background(Color(0xFFE0E5ED), CircleShape))
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if (isExiting) {
            LiquidExitOverlay(offsetY = exitWaveOffset, waveColor = Color.White)
        }
    }
}

@Composable
fun CurvedOrangeBackground() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val path = Path().apply {
            moveTo(0f, 0f)
            lineTo(size.width, 0f)
            lineTo(size.width, size.height * 0.50f)

            quadraticBezierTo(
                size.width / 2f, size.height * 0.72f,
                0f, size.height * 0.50f
            )
            close()
        }

        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                colors = listOf(OrangeGradientStart, OrangePrimary)
            )
        )
    }
}

@Composable
fun AnimatedFloatingIcon(
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    delayMs: Int
) {
    val infiniteTransition = rememberInfiniteTransition(label = "float")
    val yOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing, delayMillis = delayMs),
            repeatMode = RepeatMode.Reverse
        ),
        label = "yOffset"
    )

    Box(
        modifier = modifier
            .offset(y = yOffset.dp)
            .size(50.dp)
            .shadow(16.dp, RoundedCornerShape(16.dp), spotColor = Color(0x33000000))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
    }
}

// --- 2. PANTALLA ONBOARDING ---
@Composable
fun WelcomeOnboardingScreen(onContinueClicked: () -> Unit) {
    var isExiting by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val configuration = LocalConfiguration.current
    val screenHeightPx = with(LocalDensity.current) { configuration.screenHeightDp.dp.toPx() }

    val pagerState = rememberPagerState(pageCount = { 3 })

    val triggerLiquidTransition = {
        scope.launch {
            isExiting = true
            delay(1200)
            onContinueClicked()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFFFFFF)), contentAlignment = Alignment.Center) {
        val exitWaveOffset by animateFloatAsState(
            targetValue = if (isExiting) screenHeightPx else -screenHeightPx,
            animationSpec = tween(1000, easing = LinearEasing), label = "ExitWaveOnboard"
        )

        Column(modifier = Modifier.fillMaxSize()) {
            OnboardingHeader(isExiting = isExiting, onSkipClicked = { triggerLiquidTransition() })

            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.Top
                ) { page ->
                    when (page) {
                        0 -> FirstOnboardingPage(isExiting = isExiting)
                        1 -> SecondOnboardingPage()
                        2 -> ThirdOnboardingPage()
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            PaginationDots(isExiting = isExiting, currentPage = pagerState.currentPage)

            OnboardingFooter(
                isExiting = isExiting,
                currentPage = pagerState.currentPage,
                onNextClicked = {
                    if (pagerState.currentPage < 2) {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    } else {
                        triggerLiquidTransition()
                    }
                }
            )
        }

        if (isExiting) {
            LiquidExitOverlay(offsetY = exitWaveOffset, waveColor = Color(0xFFFF6B00))
        }
    }
}

@Composable
fun FirstOnboardingPage(isExiting: Boolean) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        FloatingShapesBox(isExiting = isExiting)
        Spacer(modifier = Modifier.height(32.dp))
        OnboardingTypographyGroup(isExiting = isExiting)
    }
}

@Composable
fun SecondOnboardingPage() {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(320.dp)
                .background(Color(0xFFEFF4FF), RoundedCornerShape(24.dp))
                .border(1.dp, Color(0xFFD9E3F6), RoundedCornerShape(24.dp)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(0.75f)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFFFFDBCC).copy(alpha = 0.8f), Color.Transparent)
                        )
                    )
            )

            Box(
                modifier = Modifier
                    .size(128.dp)
                    .background(Color(0xFFF8F9FF), CircleShape)
                    .shadow(8.dp, CircleShape, spotColor = Color(0x1A1F293B))
                    .border(4.dp, Color(0xFFF8F9FF).copy(alpha = 0.5f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = Color(0xFFBDC7DB)
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-4).dp, y = (-4).dp)
                        .size(40.dp)
                        .background(Color(0xFF10B981), CircleShape)
                        .border(4.dp, Color(0xFFF8F9FF), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "Perfiles verificados y seguros",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 34.sp, textAlign = TextAlign.Center
            ),
            color = Color(0xFF121C2A),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Validamos la identidad de cada trabajador para tu tranquilidad.",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 18.sp, lineHeight = 28.sp, textAlign = TextAlign.Center
            ),
            color = Color(0xFF555F70),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ThirdOnboardingPage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Un mundo de expertos a tu servicio",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 34.sp, textAlign = TextAlign.Center
            ),
            color = Color(0xFF121C2A)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Desde lo tradicional hasta lo digital. En Propela conectas con el talento que necesitas, al instante.",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 16.sp, lineHeight = 24.sp, textAlign = TextAlign.Center
            ),
            color = Color(0xFF555F70)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                BentoCard(
                    icon = Icons.Default.Build, title = "Artesanías y Construcción",
                    subtitle = "Albañil, Carpintero, Plomero, Pintor", modifier = Modifier.weight(1f)
                )
                BentoCard(
                    icon = Icons.Default.Settings, title = "Mecánica y Operación",
                    subtitle = "Mecánico, Electromecánico, Operador", modifier = Modifier.weight(1f)
                )
            }

            BentoCard(
                icon = Icons.Default.ContentCut, title = "Servicios Personales",
                subtitle = "Peluquero, Barbero, Entrenador, Maquillador", modifier = Modifier.fillMaxWidth()
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                BentoCard(
                    icon = Icons.Default.Devices, title = "Oficios Modernos",
                    subtitle = "Editor de video, Instalador de red", modifier = Modifier.weight(1f)
                )
                BentoCard(
                    icon = Icons.Default.Restaurant, title = "Gastronomía y Campo",
                    subtitle = "Panadero, Agricultor, Chef", modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "Explora cientos de talentos",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold, fontSize = 20.sp, textAlign = TextAlign.Center
            ),
            color = Color(0xFF121C2A)
        )

        Spacer(modifier = Modifier.height(24.dp))

        val chips = listOf(
            "Joyero", "Tatuador", "Piloto de drones", "Soldador",
            "Electricista", "Jardinero", "Cerrajero", "Sastre",
            "Paseador de perros", "Diseñador Gráfico", "Zapatero"
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            chips.forEach { chipText ->
                val isHighlighted = chipText == "Jardinero"

                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .background(
                            color = if (isHighlighted) Color(0xFFFF6B00).copy(alpha = 0.1f) else Color.White,
                            shape = RoundedCornerShape(100)
                        )
                        .border(
                            width = 1.dp,
                            color = if (isHighlighted) Color(0xFFFF6B00).copy(alpha = 0.3f) else Color(0xFFD9E3F6),
                            shape = RoundedCornerShape(100)
                        )
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = chipText,
                        color = if (isHighlighted) Color(0xFFFF6B00) else Color(0xFF121C2A),
                        fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Medium,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun BentoCard(icon: ImageVector, title: String, subtitle: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(Color(0xFFF8F9FF).copy(alpha = 0.7f), RoundedCornerShape(16.dp))
            .border(1.dp, Color(0xFFD9E3F6), RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Column {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFFFF6B00),
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Color(0xFF121C2A),
                lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color(0xFF555F70),
                lineHeight = 16.sp
            )
        }
    }
}

// --- COMPONENTES GENERALES ---

@Composable
fun OnboardingHeader(isExiting: Boolean, onSkipClicked: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(0); visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(600)) + slideInVertically(initialOffsetY = { 20 }),
        exit = fadeOut()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = onSkipClicked,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color(0xFF555F70)),
                contentPadding = PaddingValues(horizontal = 8.dp),
                modifier = Modifier.height(48.dp)
            ) {
                Text("Omitir", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun FloatingShapesBox(isExiting: Boolean) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(100); visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(600)) + slideInVertically(initialOffsetY = { 20 }),
        exit = fadeOut()
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().aspectRatio(1f).fillMaxHeight(0.4f),
            contentAlignment = Alignment.Center
        ) {
            val infiniteTransition = rememberInfiniteTransition(label = "Floating")

            AbstractShape(infiniteTransition, 6000, Modifier.size(224.dp).background(
                Brush.linearGradient(listOf(Color(0xFFFF6B00), Color(0xFFFF9E59))), RoundedCornerShape(40.dp)
            ).blur(2.dp).graphicsLayer { alpha = 0.8f; rotationZ = 12f })

            AbstractShape(infiniteTransition, 7000, Modifier.size(192.dp).padding(start = 12.dp, top = 8.dp).background(
                Brush.linearGradient(listOf(Color(0xFFD0DBED), Color(0xFFD9E3F7))), RoundedCornerShape(100)
            ).graphicsLayer { alpha = 0.7f })

            AbstractShape(infiniteTransition, 6000, Modifier.size(128.dp).padding(end = 16.dp, bottom = 16.dp).drawBehind {
                drawCircle(color = Color(0xFFE2BFB0).copy(alpha = 0.3f), radius = size.minDimension / 2 - 12.dp.toPx(), style = Stroke(width = 12.dp.toPx()))
            }, true)
        }
    }
}

@Composable
fun AbstractShape(infiniteTransition: InfiniteTransition, durationMs: Int, modifier: Modifier, reverse: Boolean = false) {
    val floatAnimation by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = if (reverse) 15f else -15f,
        animationSpec = infiniteRepeatable(tween(durationMs, easing = LinearEasing), RepeatMode.Reverse), label = "FloatShape"
    )
    val rotateAnimation by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = if (reverse) -5f else 5f,
        animationSpec = infiniteRepeatable(tween(durationMs, easing = LinearEasing), RepeatMode.Reverse), label = "RotateShape"
    )
    Box(modifier = modifier.graphicsLayer { translationY = floatAnimation.dp.toPx(); rotationZ = rotateAnimation })
}

@Composable
fun OnboardingTypographyGroup(isExiting: Boolean) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(200); visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(600)) + slideInVertically(initialOffsetY = { 20 }),
        exit = fadeOut()
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("El poder de los servicios locales en tu mano.", style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 34.sp, textAlign = TextAlign.Center
            ), color = Color(0xFF121C2A), modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp))
            Spacer(modifier = Modifier.height(16.dp))
            Text("Conecta con los mejores profesionales de tu área al instante.", style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 18.sp, lineHeight = 28.sp, textAlign = TextAlign.Center
            ), color = Color(0xFF555F70), modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp))
        }
    }
}

@Composable
fun PaginationDots(isExiting: Boolean, currentPage: Int) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(300); visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(600)) + slideInVertically(initialOffsetY = { 20 }),
        exit = fadeOut()
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            repeat(3) { index ->
                val isSelected = index == currentPage
                val width by animateDpAsState(targetValue = if (isSelected) 32.dp else 8.dp, label = "dotWidth")
                val color by animateColorAsState(targetValue = if (isSelected) Color(0xFFFF6B00) else Color(0xFFD9E3F6), label = "dotColor")

                Box(
                    modifier = Modifier
                        .size(width = width, height = 8.dp)
                        .background(color, RoundedCornerShape(100))
                )
                if (index < 2) Spacer(modifier = Modifier.width(8.dp))
            }
        }
    }
}

@Composable
fun OnboardingFooter(isExiting: Boolean, currentPage: Int, onNextClicked: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(300); visible = true }

    val buttonText = if (currentPage == 2) "Comenzar ahora" else "Siguiente"

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(600)) + slideInVertically(initialOffsetY = { 20 }),
        exit = fadeOut()
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 20.dp), contentAlignment = Alignment.Center) {
            Button(
                onClick = onNextClicked,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B00), contentColor = Color(0xFFFFFFFF)),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .shadow(8.dp, RoundedCornerShape(12.dp), spotColor = Color(0xFFFF6B00))
            ) {
                Text(buttonText, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun LiquidExitOverlay(offsetY: Float, waveColor: Color) {
    val configuration = LocalConfiguration.current
    val infiniteTransition = rememberInfiniteTransition(label = "LiquidOverlay")
    val liquidWav by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 2f * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(tween(2000, easing = LinearEasing), RepeatMode.Restart), label = "LiquidWave"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        val path = Path().apply {
            moveTo(0f, height + offsetY)
            for (x in 0..width.toInt() step 1) {
                val dx = x.toFloat()
                val wavVal = 50f * (sin(dx / 50f + liquidWav) + sin(dx / 100f + liquidWav / 2f))
                val dy = height + wavVal + offsetY
                lineTo(dx, dy)
            }
            lineTo(width, 0f)
            lineTo(0f, 0f)
            close()
        }
        drawPath(path = path, color = waveColor, alpha = 1f)
    }
}