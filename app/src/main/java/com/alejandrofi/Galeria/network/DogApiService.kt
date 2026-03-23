package com.alejandrofi.Galeria.network

import com.alejandrofi.Galeria.model.ImagenModel
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://api.thedogapi.com/v1/"

// Configuramos Json para que ignore datos del servidor que no pusimos en ImagenModel
private val json = Json { ignoreUnknownKeys = true }

private val retrofit = Retrofit.Builder()
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()

interface DogApiService {
    @GET("images/search?limit=10")
    suspend fun getDogs(): List<ImagenModel>
}

object DogApi {
    val retrofitService: DogApiService by lazy {
        retrofit.create(DogApiService::class.java)
    }
}