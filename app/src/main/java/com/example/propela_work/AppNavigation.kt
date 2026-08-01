package com.example.propela_work

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome_screen")
    object Home : Screen("home_screen")
    object Search : Screen("search_screen")
    object Map : Screen("map_screen")
    object Chat : Screen("chat_screen")
    object Register : Screen("register_screen")
    object ChatDetail : Screen("chat_detail/{chatName}") {
        fun createRoute(chatName: String) = "chat_detail/$chatName"
    }
    object Profile : Screen("profile_screen")

    // 1. Ruta para la pantalla de profesionales con el parámetro de categoría
    object Professionals : Screen("professionals/{categoryName}") {
        fun createRoute(categoryName: String) = "professionals/$categoryName"
    }

    // 2. Ruta para el perfil del experto con el parámetro profId
    object ExpertProfile : Screen("expert_profile/{profId}") {
        fun createRoute(profId: String) = "expert_profile/$profId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Ocultamos la BottomBar en Welcome, Professionals, ExpertProfile y ChatDetail
    val showBottomBar = currentRoute != Screen.Welcome.route &&
            currentRoute?.startsWith("professionals") != true &&
            currentRoute?.startsWith("expert_profile") != true && // FIX: Agregado operador &&
            currentRoute?.startsWith("chat_detail") != true

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            if (showBottomBar) {
                FloatingGlassBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { _ ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.fillMaxSize()

        ) {
            composable(Screen.Welcome.route) {
                WelcomeRoot(
                    onFinishOnboarding = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Home.route) {
                HomeScreen()
            }

            composable(Screen.Map.route) {
                MapScreen()
            }

            composable(Screen.Search.route) {
                CategorySearchScreen(
                    onCategoryClick = { categoryName ->
                        navController.navigate(Screen.Professionals.createRoute(categoryName))
                    }
                )
            }

            // --- FIX: AHORA SÍ CONECTAMOS LA NAVEGACIÓN ---
            composable(Screen.Chat.route) {
                ChatScreen(
                    onChatClick = { chatName ->
                        val encodedName = java.net.URLEncoder.encode(chatName, "UTF-8")
                        navController.navigate(Screen.ChatDetail.createRoute(encodedName))
                    }
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    onNavigateToRegister = {
                        navController.navigate(Screen.Register.route)
                    }
                )
            }

            // Perfil detallado del profesional
            composable(Screen.ExpertProfile.route) { backStackEntry ->
                val profId = backStackEntry.arguments?.getString("profId") ?: ""

                ExpertProfileScreen(
                    professionalId = profId,
                    onBackClick = { navController.popBackStack() }
                )
            }

            // Lista de profesionales según la categoría seleccionada
            composable(Screen.Professionals.route) { backStackEntry ->
                val categoryName = backStackEntry.arguments?.getString("categoryName") ?: "Categoría"

                ProfessionalsListScreen(
                    categoryName = categoryName,
                    onBackClick = { navController.popBackStack() },
                    onProfessionalClick = { profId ->
                        navController.navigate(Screen.ExpertProfile.createRoute(profId))
                    }
                )
            }


            //Registro

            composable("register_screen") {
                RegisterScreen(
                    onBackClick = { navController.popBackStack() },
                    onLoginClick = { navController.navigate("login_screen") }, // O la ruta que uses
                    onRegisterSuccess = { navController.navigate("home_screen") }
                )
            }

            composable("register") {
                RegisterScreen(
                    onBackClick = {
                        // Regresa a la pantalla anterior
                        navController.popBackStack()
                    },
                    onLoginClick = {
                        // Vuelve al login si ya tienen cuenta
                        navController.popBackStack()
                    },
                    onRegisterSuccess = {
                        // AQUÍ ES DONDE LOS MANDAS A LA APP PRINCIPAL
                        navController.navigate("home") {
                            // Limpiamos el historial para que al presionar "atrás"
                            // no vuelva a aparecer el formulario de registro ni el login
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }

            // Detalle de la conversación
            composable(Screen.ChatDetail.route) { backStackEntry ->
                val rawName = backStackEntry.arguments?.getString("chatName") ?: "Chat"
                val chatName = java.net.URLDecoder.decode(rawName, "UTF-8")

                ChatDetailScreen(
                    chatName = chatName,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}