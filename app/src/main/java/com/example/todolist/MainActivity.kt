package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.example.todolist.navigation.TodoNavigation
import com.example.todolist.presentation.viewmodel.TodoViewModel
import com.example.todolist.ui.theme.TodoListTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val factory = viewModelFactory {
            initializer {
                val dataSource =
                    TodoJsonDataSource(applicationContext)

                val repository =
                    TodoRepositoryImpl(dataSource)

                TodoViewModel(
                    getTodosUseCase =
                        GetTodosUseCase(repository),
                    toggleTodoUseCase =
                        ToggleTodoUseCase(repository)
                )
            }
        }

        val todoViewModel =
            ViewModelProvider(this, factory)[
                TodoViewModel::class.java
            ]

        setContent {
            TodoListTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    TodoNavigation(
                        viewModel = todoViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}