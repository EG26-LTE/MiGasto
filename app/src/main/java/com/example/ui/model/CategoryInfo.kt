package com.example.ui.model

import androidx.compose.ui.graphics.Color

/**
 * Datos visuales estructurados para cada categoría de gastos.
 * Mapea cada categoría con un emoji, color de fondo suave y color de texto.
 */
data class CategoryInfo(
    val name: String,
    val emoji: String,
    val color: Color,
    val textColor: Color
) {
    companion object {
        // Categorías estándar por defecto
        val CATEGORIES = listOf(
            CategoryInfo("Comida", "🍔", Color(0xFFECFDF5), Color(0xFF047857)),
            CategoryInfo("Transporte", "🚌", Color(0xFFEFF6FF), Color(0xFF1D4ED8)),
            CategoryInfo("Servicios", "💡", Color(0xFFFFFBEB), Color(0xFFB45309)),
            CategoryInfo("Ocio", "🎮", Color(0xFFFDF2F8), Color(0xFFBE185D)),
            CategoryInfo("Otros", "📦", Color(0xFFF3F4F6), Color(0xFF374151))
        )

        /**
         * Obtiene la configuración visual de una categoría por su nombre.
         * Si no existe, devuelve la categoría genérica "Otros".
         */
        fun getCategoryByName(name: String): CategoryInfo {
            return CATEGORIES.firstOrNull { it.name.lowercase() == name.lowercase() }
                ?: CategoryInfo(name, "🏷️", Color(0xFFF3F4F6), Color(0xFF374151))
        }
    }
}
