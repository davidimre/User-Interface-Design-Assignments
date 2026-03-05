package com.example.assessment2.network

import com.example.assessment2.BreedResponse
import com.example.assessment2.ImageResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DogApiService {

    // Endpoint for fetching the list of breeds
    @GET("breeds/list/all")
    fun getBreeds(): Call<BreedResponse>

    // Endpoint for fetching images of a specific breed
    @GET("breed/{breed}/images")
    fun getBreedImages(@Path("breed") breed: String, @Query("page") page: Int): Call<ImageResponse>

}
