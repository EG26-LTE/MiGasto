package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad de Base de Datos para registrar un Gasto.
 * Equivale a la estructura de almacenamiento de datos.
 *
 * @property id Identificador único autogenerado por Room (SQLite).
 * @property amount El monto del gasto (por ejemplo, 120.50).
 * @property description La descripción o concepto del gasto (por ejemplo, "Supermercado").
 * @property category La categoría del gasto (por ejemplo, "Comida", "Transporte").
 * @property timestamp Fecha del gasto en milisegundos para ordenar cronológicamente.
 */
@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val amount: Double,
    val description: String,
    val category: String,
    val timestamp: Long = System.currentTimeMillis()
)
