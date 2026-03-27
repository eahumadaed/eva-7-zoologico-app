package com.talento.evaluacionfinal.network

import com.talento.evaluacionfinal.data.AnimalDetailResponse
import com.talento.evaluacionfinal.data.AnimalSummaryResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ZooApiService {
    @GET("es/animales")
    suspend fun getAnimals(): List<AnimalSummaryResponse>

    @GET("es/animales/{id}")
    suspend fun getAnimalDetail(@Path("id") animalId: Int): AnimalDetailResponse
}
