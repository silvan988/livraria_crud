// src/main/java/com/example/livraria_crud/MainActivity.kt
package com.example.livraria_crud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.livraria_crud.ui.BookDetailScreen
import com.example.livraria_crud.ui.BookListScreen
import com.example.livraria_crud.ui.theme.Livraria_crudTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Livraria_crudTheme { // Use o nome do seu tema aqui
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LivrariaApp()
                }
            }
        }
    }
}

@Composable
fun LivrariaApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "booklist") {
        composable("booklist") {
            BookListScreen(
                onNavigateToDetail = { bookId ->
                    if (bookId != null) {
                        navController.navigate("bookdetail/$bookId")
                    } else {
                        navController.navigate("bookdetail/0") // 0 para indicar novo livro
                    }
                }
            )
        }
        composable(
            route = "bookdetail/{bookId}",
            arguments = listOf(navArgument("bookId") { type = NavType.IntType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId")
            BookDetailScreen(
                bookId = bookId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}