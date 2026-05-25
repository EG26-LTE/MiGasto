package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.Expense
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) para interactuar con la tabla de gastos en SQLite.
 * Proporciona métodos reactivos basados en Kotlin Coroutines y Flow.
 */
@Dao
interface ExpenseDao {

    /**
     * Obtiene todos los gastos ordenados de los más recientes a los más antiguos.
     * Retorna un Flow para que la UI se actualice automáticamente ante cualquier cambio.
     */
    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    /**
     * Inserta un nuevo gasto. Si ya existe, se reemplaza.
     * Es una función de suspensión (suspend) para ejecutarse de forma asíncrona y no bloquear la UI.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: Expense)

    /**
     * Elimina un gasto específico de la base de datos.
     */
    @Delete
    suspend fun deleteExpense(expense: Expense)

    /**
     * Elimina un gasto por su ID (útil para eliminación directa rápida).
     */
    @Query("DELETE FROM expenses WHERE id = :id")
    suspend fun deleteExpenseById(id: Int)
}
