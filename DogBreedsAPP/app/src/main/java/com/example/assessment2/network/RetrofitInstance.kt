package com.example.assessment2.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Callback


object RetrofitInstance {
    private const val BASE_URL = "https://dog.ceo/api/"

    val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: DogApiService = retrofit.create(DogApiService::class.java)
}
