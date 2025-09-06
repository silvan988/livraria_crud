// src/main/java/com/example/livraria_crud/data/BookRepository.kt
package com.example.livraria_crud.data

import kotlinx.coroutines.flow.Flow

class BookRepository(private val bookDao: BookDao) {

    val allBooks: Flow<List<Book>> = bookDao.getAllBooks()

    suspend fun getBookById(bookId: Int): Book? {
        return bookDao.getBookById(bookId)
    }

    suspend fun insert(book: Book) {
        bookDao.insert(book)
    }

    suspend fun update(book: Book) {
        bookDao.update(book)
    }

    suspend fun delete(book: Book) {
        bookDao.delete(book)
    }
}