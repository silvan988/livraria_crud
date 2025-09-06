// src/main/java/com/example/livraria_crud/ui/BookDetailScreen.kt
package com.example.livraria_crud.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.livraria_crud.data.AppDatabase
import com.example.livraria_crud.data.Book
import com.example.livraria_crud.data.BookRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreen(
    bookId: Int?, // null para novo livro, ID para editar
    onNavigateBack: () -> Unit,
    bookViewModel: BookViewModel = viewModel(
        factory = BookViewModelFactory(
            BookRepository(AppDatabase.getDatabase(androidx.compose.ui.platform.LocalContext.current).bookDao())
        )
    )
) {
    val currentBook by bookViewModel.currentBook.collectAsState()

    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var publisher by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var isbn by remember { mutableStateOf("") }

    // Efeito para carregar o livro quando o ID muda ou o ViewModel carrega o livro
    LaunchedEffect(bookId, currentBook) {
        if (bookId != null && bookId != 0 && currentBook == null) {
            bookViewModel.getBook(bookId)
        } else if (currentBook != null) {
            title = currentBook?.title ?: ""
            author = currentBook?.author ?: ""
            publisher = currentBook?.publisher ?: ""
            year = currentBook?.year?.toString() ?: ""
            isbn = currentBook?.isbn ?: ""
        } else {
            // Limpa os campos para um novo livro
            title = ""
            author = ""
            publisher = ""
            year = ""
            isbn = ""
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (bookId == null || bookId == 0) "Adicionar Livro" else "Editar Livro") },
                navigationIcon = {
                    IconButton(onClick = {
                        bookViewModel.clearCurrentBook() // Limpa o livro atual ao voltar
                        onNavigateBack()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = author,
                onValueChange = { author = it },
                label = { Text("Autor") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = publisher,
                onValueChange = { publisher = it },
                label = { Text("Editora") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = year,
                onValueChange = { newValue ->
                    if (newValue.all { it.isDigit() } || newValue.isEmpty()) {
                        year = newValue
                    }
                },
                label = { Text("Ano de Publicação") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            OutlinedTextField(
                value = isbn,
                onValueChange = { isbn = it },
                label = { Text("ISBN") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val yearValue = year.toIntOrNull() ?: 0
                    if (title.isNotBlank() && author.isNotBlank() && yearValue > 0) {
                        val book = if (bookId == null || bookId == 0) {
                            Book(
                                title = title,
                                author = author,
                                publisher = publisher,
                                year = yearValue,
                                isbn = isbn
                            )
                        } else {
                            currentBook?.copy(
                                title = title,
                                author = author,
                                publisher = publisher,
                                year = yearValue,
                                isbn = isbn
                            ) ?: Book(
                                id = bookId,
                                title = title,
                                author = author,
                                publisher = publisher,
                                year = yearValue,
                                isbn = isbn
                            )
                        }
                        if (bookId == null || bookId == 0) {
                            bookViewModel.insertBook(book)
                        } else {
                            bookViewModel.updateBook(book)
                        }
                        bookViewModel.clearCurrentBook() // Limpa o livro atual
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(12.dp)
            ) {
                Text(if (bookId == null || bookId == 0) "Salvar Livro" else "Atualizar Livro")
            }
        }
    }
}