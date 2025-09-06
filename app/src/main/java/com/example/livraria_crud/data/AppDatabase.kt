// src/main/java/com/example/livraria_crud/data/AppDatabase.kt
package com.example.livraria_crud.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Book::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "livraria_database" // Nome do arquivo do banco de dados
                )
                    .fallbackToDestructiveMigration() // Estratégia de migração simples (apaga e recria)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}