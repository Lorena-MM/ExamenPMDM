package com.utad.examenPMDM.data

import com.utad.examenPMDM.model.Pais
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("v3.1/region/europe?fields=translations,capital,latlng,borders,flags,population")
    suspend fun getEurope(): Response<List<Pais>>

    @GET("v3.1/region/america?fields=translations,capital,latlng,borders,flags,population")
    suspend fun getAmerica(): Response<List<Pais>>

    @GET("v3.1/region/asia?fields=translations,capital,latlng,borders,flags,population")
    suspend fun getAsia(): Response<List<Pais>>

    @GET("v3.1/region/africa?fields=translations,capital,latlng,borders,flags,population")
    suspend fun getAfrica(): Response<List<Pais>>

    @GET("products/v3.1/region/oceania?fields=translations,capital,latlng,borders,flags,population")
    suspend fun getOceania(): Response<List<Pais>>

    @GET("pais/{capital}")
    suspend fun getPaisDetalle(@Path("capital") capital: String): Response<Pais>
}