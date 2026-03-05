package com.example.assessment2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.assessment2.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class ImagesViewModel : ViewModel() {
    private val _images = MutableLiveData<List<String>>()
    val images: LiveData<List<String>> get() = _images

    private val allImages = mutableListOf<String>()
    private var currentIndex = 0

    // Access the apiService through RetrofitInstance
    private val apiService = RetrofitInstance.api

    // Get the size of all images
    fun getAllImagesSize(): Int {
        return allImages.size
    }

    // Fetch images for the breed, with pagination (passing page number)
    fun fetchImages(breed: String, page: Int) {
        apiService.getBreedImages(breed, page).enqueue(object : Callback<ImageResponse> {
            override fun onResponse(call: Call<ImageResponse>, response: Response<ImageResponse>) {
                if (response.isSuccessful) {
                    // If successful, clear the previous images and add the new batch
                    if (page == 1) {  // Only clear the list when it's the first page
                        allImages.clear()
                    }
                    val newImages = response.body()?.message ?: emptyList()
                    allImages.addAll(newImages)  // Add the new batch of images to the existing list
                    currentIndex = allImages.size
                    loadMoreImages()  // Load the next set of images
                }
            }

            override fun onFailure(call: Call<ImageResponse>, t: Throwable) {
                // Handle failure
            }
        })
    }

    // Load more images (pagination logic)
    fun loadMoreImages() {
        val nextBatch = allImages.drop(currentIndex).take(6)  // Adjust batch size (6 in this case)
        currentIndex += nextBatch.size
        _images.value = _images.value.orEmpty() + nextBatch  // Append new batch to existing list
    }
}

