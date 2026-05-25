package com.example.data.repository

import com.example.data.local.ExpenseDao
import com.example.data.model.Expense
import kotlinx.coroutines.flow.Flow

/**
 * Repositorio de Gastos.
 * Actúa como un intermediario limpio entre la base de datos (DAO) y la capa de lógica de negocio (ViewModel).
 *
 * @property expenseDao El objeto de acceso a base de datos de Room.
 */
class ExpenseRepository(private val expenseDao: ExpenseDao) {

    /**
     * Devuelve el flujo reactivo de todos los gastos guardados.
     */
    val allExpenses: Flow<List<Expense>> = expenseDao.getAllExpenses()

    /**
     * Inserta un gasto en la base de datos local run-time.
     */
    suspend fun insertExpense(expense: Expense) {
        expenseDao.insertExpense(expense)
    }

    /**
     * Elimina un gasto de la base de datos local.
     */
    suspend fun deleteExpense(expense: Expense) {
        expenseDao.deleteExpense(expense)
    }

    /**
     * Elimina un gasto buscando directamente por su identificador único.
     */
    suspend fun deleteExpenseById(id: Int) {
        expenseDao.deleteExpenseById(id)
    }
}
