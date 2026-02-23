package com.utad.examenPMDM.repository

import com.utad.examenPMDM.data.RetrofitClient

class PaisRepository {
    suspend fun getPais(category: String) = when (category) {
        "europa" -> RetrofitClient.apiService.getEurope()
        "america" -> RetrofitClient.apiService.getAmerica()
        "asia" -> RetrofitClient.apiService.getAsia()
        "africa" -> RetrofitClient.apiService.getAfrica()
        "oceania" -> RetrofitClient.apiService.getOceania()
        else -> RetrofitClient.apiService.getEurope()
    }

    suspend fun getPaisDetalle(capital: String) = RetrofitClient.apiService.getPaisDetalle(capital)
}