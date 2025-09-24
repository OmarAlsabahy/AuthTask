package com.example.authapp.Presentation.Viewmodels.Factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.authapp.Presentation.Viewmodels.AuthViewModel
import com.example.authapp.Repositories.Interfaces.IAuthRepository

class AuthFactory(private val repository: IAuthRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)){
            return AuthViewModel(repository) as T
        }else{
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}