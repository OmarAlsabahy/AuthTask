package com.example.authapp.Repositories.Classes

import com.example.authapp.Models.CountryModel
import com.example.authapp.R
import com.example.authapp.Repositories.Interfaces.IAuthRepository

class AuthRepository: IAuthRepository {
    override fun getCountries(): List<CountryModel> {
        return listOf(
            CountryModel(name = "UK", icon = R.drawable.uk_flag, countryCode = "+44"),
            CountryModel(name = "USA", icon = R.drawable.usa_flag, countryCode = "+1"),
            CountryModel(name = "Egypt", icon = R.drawable.egypt_flag, countryCode = "+20")
        )
    }
}