
package com.example.healthycanteen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = MenuRepository(database.canteenMenuDao())
        val factory = MenuViewModelFactory(repository)

        val menuViewModel = ViewModelProvider(
            this,
            factory,
        )[MenuViewModel::class.java]

        setContent {
            MaterialTheme {
                AppNavigation(
                    menuViewModel = menuViewModel,
                )
            }
        }
    }
}

