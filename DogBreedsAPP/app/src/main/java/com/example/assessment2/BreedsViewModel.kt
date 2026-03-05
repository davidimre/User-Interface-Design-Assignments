package com.example.assessment2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.assessment2.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import androidx.recyclerview.widget.RecyclerView


class BreedsViewModel : ViewModel() {

    // LiveData for breeds list that the UI will observe
    private val _breeds = MutableLiveData<List<String>>()
    val breeds: LiveData<List<String>> get() = _breeds

    // LiveData for error messages in case the network request fails
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> get() = _error

    // API service instance to fetch data
    private val apiService = RetrofitInstance.api

    // Fetch the list of dog breeds from the API
    fun fetchBreeds() {
        apiService.getBreeds().enqueue(object : Callback<BreedResponse> {
            override fun onResponse(call: Call<BreedResponse>, response: Response<BreedResponse>) {
                if (response.isSuccessful) {
                    // If the response is successful, update the breeds LiveData
                    // Safely extract the breed keys and convert them into a list
                    _breeds.value = response.body()?.message?.keys?.toList() ?: emptyList()
                } else {
                    // Set error message if the response is not successful
                    _error.value = "Failed to fetch breeds: ${response.message()}"
                }
            }

            override fun onFailure(call: Call<BreedResponse>, t: Throwable) {
                // Handle failure (network error, timeout, etc.) and set error message
                _error.value = "Error: ${t.message}" // Log the exception message
            }
        })
    }
}
