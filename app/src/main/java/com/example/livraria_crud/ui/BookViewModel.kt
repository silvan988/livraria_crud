// src/main/java/com/example/livraria_crud/ui/BookViewModel.kt
package com.example.livraria_crud.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.livraria_crud.data.Book
import com.example.livraria_crud.data.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BookViewModel(private val repository: BookRepository) : ViewModel() {

    val allBooks = repository.allBooks

    // Estado para a tela de detalhes/edição
    private val _currentBook = MutableStateFlow<Book?>(null)
    val currentBook: StateFlow<Book?> = _currentBook

    fun getBook(id: Int) {
        viewModelScope.launch {
            _currentBook.value = repository.getBookById(id)
        }
    }

    fun clearCurrentBook() {
        _currentBook.value = null
    }

    fun insertBook(book: Book) {
        viewModelScope.launch {
            repository.insert(book)
        }
    }

    fun updateBook(book: Book) {
        viewModelScope.launch {
            repository.update(book)
        }
    }

    fun deleteBook(book: Book) {
        viewModelScope.launch {
            repository.delete(book)
        }
    }
}

// Factory para instanciar o ViewModel com o repositório
class BookViewModelFactory(private val repository: BookRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BookViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BookViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}