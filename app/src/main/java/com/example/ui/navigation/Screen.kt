package com.example.ui.navigation

/**
 * Representa las pantallas disponibles en la aplicación MiGasto.
 * Navegación simple basada en estados reactivos de Compose para mayor legibilidad y estabilidad.
 */
enum class Screen {
    HOME,           // Pantalla principal (Resumen, botón y últimos gastos)
    ADD_EXPENSE,    // Formulario de nuevo gasto (Monto, descripción y categoría)
    HISTORY         // Historial de gastos completo (Filtrado, orden y eliminación)
}
