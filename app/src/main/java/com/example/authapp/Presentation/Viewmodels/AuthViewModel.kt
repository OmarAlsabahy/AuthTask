package com.example.authapp.Presentation.Viewmodels

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.authapp.Models.CountryModel
import com.example.authapp.Repositories.Interfaces.IAuthRepository

class AuthViewModel(private val repository: IAuthRepository): ViewModel(){
    val countries: MutableState<List<CountryModel>> = mutableStateOf(emptyList())
    val isPoliciesChecked = mutableStateOf(false)
    val phoneNumber = mutableStateOf("")
    fun getCountries(){
        countries.value = repository.getCountries()
    }
}