package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ExpenseDatabase
import com.example.data.model.Expense
import com.example.data.repository.ExpenseRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel encargado de conectar la UI con la capa de datos (Repository).
 * Gestiona el ciclo de vida y los estados reactivos del flujo de gastos de forma asíncrona.
 */
class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    // Inicialización transparente del repositorio y base de datos local
    private val database = ExpenseDatabase.getDatabase(application)
    private val repository = ExpenseRepository(database.expenseDao())

    /**
     * Estado observable con la lista de todos los gastos guardados ordenados por fecha.
     * Se mantiene activo mientras la UI esté suscrita y retiene el último estado.
     */
    val allExpenses: StateFlow<List<Expense>> = repository.allExpenses
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    /**
     * Estado observable que acumula dinámicamente la suma total de todos los gastos registrados.
     */
    val totalSpent: StateFlow<Double> = allExpenses
        .map { list -> list.sumOf { it.amount } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0.0
        )

    /**
     * Inserta un gasto nuevo en la base de datos de manera asíncrona mediante Coroutines.
     *
     * @param amount Monto numérico del gasto.
     * @param description Concepto o descripción textual del gasto.
     * @param category Categoría seleccionada para agrupar el gasto.
     */
    fun addExpense(amount: Double, description: String, category: String) {
        viewModelScope.launch {
            val expense = Expense(
                amount = amount,
                description = description.trim(),
                category = category
            )
            repository.insertExpense(expense)
        }
    }

    /**
     * Elimina un gasto específico de la base de datos local.
     */
    fun removeExpense(expense: Expense) {
        viewModelScope.launch {
            repository.deleteExpense(expense)
        }
    }

    /**
     * Elimina un gasto de la base de datos buscando por su ID.
     */
    fun removeExpenseById(id: Int) {
        viewModelScope.launch {
            repository.deleteExpenseById(id)
        }
    }
}
