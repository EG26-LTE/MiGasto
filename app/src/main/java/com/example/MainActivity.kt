package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.with
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.navigation.Screen
import com.example.ui.screens.AddExpenseScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.ExpenseViewModel

/**
 * Punto de entrada principal (Actividad única) de la aplicación MiGasto en Android.
 * Aplica el diseño Edge-To-Edge (sin bordes de pantalla opacos) y gestiona los estados de pantalla de la app.
 */
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalAnimationApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Habilita el diseño de borde a borde para que la app fluya detrás de las barras de estado / navegación
        enableEdgeToEdge()
        
        setContent {
            MyApplicationTheme {
                // Instancia única del ViewModel que comparte el estado de base de datos Room entre pantallas
                val expenseViewModel: ExpenseViewModel = viewModel()
                
                // Variable de navegación reactiva que define qué pantalla renderizar
                var currentScreen by remember { mutableStateOf(Screen.HOME) }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    
                    // Transición lateral fluida y premium para simular la navegación táctil nativa
                    AnimatedContent(
                        targetState = currentScreen,
                        modifier = Modifier.padding(innerPadding),
                        transitionSpec = {
                            if (targetState == Screen.HOME) {
                                // Deslizar hacia la izquierda al volver a la pantalla principal (Home)
                                (slideInHorizontally { width -> -width } + fadeIn())
                                    .with(slideOutHorizontally { width -> width } + fadeOut())
                            } else {
                                // Deslizar hacia la derecha al entrar en un formulario / historial
                                (slideInHorizontally { width -> width } + fadeIn())
                                    .with(slideOutHorizontally { width -> -width } + fadeOut())
                            }
                        }
                    ) { targetState ->
                        when (targetState) {
                            Screen.HOME -> {
                                HomeScreen(
                                    viewModel = expenseViewModel,
                                    onNavigateTo = { screen -> currentScreen = screen }
                                )
                            }
                            Screen.ADD_EXPENSE -> {
                                AddExpenseScreen(
                                    viewModel = expenseViewModel,
                                    onNavigateBack = { currentScreen = Screen.HOME }
                                )
                            }
                            Screen.HISTORY -> {
                                HistoryScreen(
                                    viewModel = expenseViewModel,
                                    onNavigateBack = { currentScreen = Screen.HOME }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
