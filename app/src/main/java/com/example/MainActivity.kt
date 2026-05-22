package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.db.AppDatabase
import com.example.data.repository.OrderRepository
import com.example.ui.screens.MainAppContainer
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    // Initialize Room Database persistence, Repository, and ViewModel state engine
    val database = AppDatabase.getDatabase(this)
    val repository = OrderRepository(database.orderDao())
    val viewModel = ViewModelProvider(this, MainViewModel.Factory(repository))[MainViewModel::class.java]

    setContent {
      MyApplicationTheme {
        MainAppContainer(viewModel = viewModel)
      }
    }
  }
}
