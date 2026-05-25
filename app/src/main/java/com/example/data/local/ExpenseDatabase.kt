package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.Expense

/**
 * Base de datos principal de Room (SQLite) para nuestra aplicación MiGasto.
 * Configura las tablas (entidades) y la versión de la base de datos.
 */
@Database(entities = [Expense::class], version = 1, exportSchema = false)
abstract class ExpenseDatabase : RoomDatabase() {

    abstract fun expenseDao(): ExpenseDao

    companion object {
        @Volatile
        private var INSTANCE: ExpenseDatabase? = null

        /**
         * Obtiene la instancia única de la base de datos (patrón Singleton).
         * Asegura acceso seguro entre múltiples hilos de ejecución.
         */
        fun getDatabase(context: Context): ExpenseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ExpenseDatabase::class.java,
                    "migasto_database"
                )
                // En un proyecto real, se configurarían migraciones. 
                // Para simplificar, permitimos la recreación si hubiese cambios en esquema.
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
