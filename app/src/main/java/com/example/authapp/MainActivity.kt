package com.example.authapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.authapp.Presentation.Screens.AuthScreen
import com.example.authapp.Presentation.Viewmodels.AuthViewModel
import com.example.authapp.Presentation.Viewmodels.Factories.AuthFactory
import com.example.authapp.Repositories.Classes.AuthRepository
import com.example.authapp.ui.theme.AuthAppTheme

class MainActivity : ComponentActivity() {
    private val viewModel: AuthViewModel by viewModels {
        AuthFactory(AuthRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AuthAppTheme {
                AuthScreen(viewModel)
            }
        }
    }
}
