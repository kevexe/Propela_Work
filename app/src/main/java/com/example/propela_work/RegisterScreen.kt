package com.example.propela_work

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RegisterScreen(
    onBackClick: () -> Unit = {},
    onLoginClick: () -> Unit = {},
    onRegisterSuccess: () -> Unit = {}
) {
    // ESTADOS DEL FORMULARIO
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeatPassword by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var termsAccepted by remember { mutableStateOf(false) }

    // Fondo Múltiple / Degradado Suave similar a la maqueta HTML
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF0F2F5),
            Color(0xFFEBE3DF),
            Color(0xFFD3E4F6)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // --- TOP APP BAR ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.5f))
                        .clickable { onBackClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver",
                        tint = Color(0xFFA04100)
                    )
                }

                Text(
                    text = "Create Account",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFA04100),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.size(40.dp)) // Balance visual
            }

            // --- CONTENIDO PRINCIPAL ---
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // PANEL EN VIDRIO (Glass Panel Container)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(16.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.08f))
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White.copy(alpha = 0.45f))
                        .border(1.5.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(24.dp))
                        .padding(20.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // NOMBRES Y APELLIDOS EN DOS COLUMNAS
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                LabelText("First Name")
                                GlassInputField(
                                    value = firstName,
                                    onValueChange = { firstName = it },
                                    placeholder = "Jane"
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                LabelText("Last Name")
                                GlassInputField(
                                    value = lastName,
                                    onValueChange = { lastName = it },
                                    placeholder = "Doe"
                                )
                            }
                        }

                        // CORREO ELECTRÓNICO
                        Column {
                            LabelText("Email")
                            GlassInputField(
                                value = email,
                                onValueChange = { email = it },
                                placeholder = "jane@example.com",
                                keyboardType = KeyboardType.Email
                            )
                        }

                        // TELÉFONO CON PREFIJO
                        Column {
                            LabelText("Phone Number")
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                // Selector de país / código
                                Box(
                                    modifier = Modifier
                                        .height(56.dp)
                                        .width(100.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(Color.White.copy(alpha = 0.35f))
                                        .border(1.dp, Color.White.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                                        .padding(horizontal = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(text = "🇸🇻", fontSize = 16.sp)
                                        Text(
                                            text = "+503",
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFF121C2A)
                                        )
                                        Icon(
                                            imageVector = Icons.Default.KeyboardArrowDown,
                                            contentDescription = null,
                                            tint = Color(0xFF5A4136),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }

                                // Campo de número
                                Box(modifier = Modifier.weight(1f)) {
                                    GlassInputField(
                                        value = phoneNumber,
                                        onValueChange = { phoneNumber = it },
                                        placeholder = "7000-0000",
                                        keyboardType = KeyboardType.Phone
                                    )
                                }
                            }
                        }

                        // CONTRASEÑA
                        Column {
                            LabelText("Password")
                            GlassPasswordField(
                                value = password,
                                onValueChange = { password = it },
                                placeholder = "••••••••",
                                isVisible = isPasswordVisible,
                                onToggleVisibility = { isPasswordVisible = !isPasswordVisible }
                            )
                        }

                        // REPETIR CONTRASEÑA
                        Column {
                            LabelText("Repeat Password")
                            GlassPasswordField(
                                value = repeatPassword,
                                onValueChange = { repeatPassword = it },
                                placeholder = "••••••••",
                                isVisible = isPasswordVisible,
                                onToggleVisibility = { isPasswordVisible = !isPasswordVisible }
                            )
                        }

                        Divider(
                            color = Color.White.copy(alpha = 0.6f),
                            thickness = 1.dp,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )

                        // --- SECCIÓN OPCIONES EXTRAS ---
                        GlassActionButton(
                            icon = Icons.Default.LocationOn,
                            title = "Register Location",
                            onClick = { /* Lógica para ubicación */ }
                        )

                        GlassActionButton(
                            icon = Icons.Default.DocumentScanner,
                            title = "Scan ID Document",
                            onClick = { /* Lógica para escaneo */ }
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // --- CHECKBOX TÉRMINOS Y CONDICIONES ---
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { termsAccepted = !termsAccepted },
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(22.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (termsAccepted) Color(0xFFFF6B00) else Color.White.copy(alpha = 0.4f)
                                    )
                                    .border(
                                        1.dp,
                                        if (termsAccepted) Color(0xFFFF6B00) else Color.White.copy(alpha = 0.8f),
                                        RoundedCornerShape(6.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (termsAccepted) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = "I agree to the Terms and Conditions and Privacy Policy.",
                                fontSize = 13.sp,
                                color = Color(0xFF5A4136),
                                lineHeight = 18.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // --- BOTÓN PRINCIPAL REGISTRARSE ---
                        Button(
                            onClick = onRegisterSuccess,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = Color(0xFFFF6B00).copy(alpha = 0.4f)),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFF6B00),
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = "Registrarse",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ENLACE A INICIAR SESIÓN
                Row(
                    modifier = Modifier.clickable { onLoginClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Already have an account? ",
                        color = Color(0xFF5A4136),
                        fontSize = 15.sp
                    )
                    Text(
                        text = "Login",
                        color = Color(0xFFFF6B00),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}

// --- SUB-COMPONENTES REUTILIZABLES ---

@Composable
private fun LabelText(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFF5A4136).copy(alpha = 0.9f),
        modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
    )
}

@Composable
private fun GlassInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                color = Color(0xFF5A4136).copy(alpha = 0.4f),
                fontSize = 15.sp
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.35f))
            .border(1.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(14.dp)),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White.copy(alpha = 0.6f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.35f),
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true
    )
}

@Composable
private fun GlassPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isVisible: Boolean,
    onToggleVisibility: () -> Unit
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                color = Color(0xFF5A4136).copy(alpha = 0.4f),
                fontSize = 15.sp
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.35f))
            .border(1.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(14.dp)),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White.copy(alpha = 0.6f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.35f),
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        visualTransformation = if (isVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = onToggleVisibility) {
                Icon(
                    imageVector = if (isVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                    contentDescription = "Ver contraseña",
                    tint = Color(0xFF5A4136).copy(alpha = 0.6f)
                )
            }
        },
        singleLine = true
    )
}

@Composable
private fun GlassActionButton(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.35f))
            .border(1.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.6f))
                    .border(1.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color(0xFFFF6B00),
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF121C2A)
            )
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color(0xFF5A4136).copy(alpha = 0.6f),
            modifier = Modifier.size(20.dp)
        )
    }
}