package com.example.authapp.Repositories.Interfaces

import com.example.authapp.Models.CountryModel

interface IAuthRepository {
    fun getCountries(): List<CountryModel>
}