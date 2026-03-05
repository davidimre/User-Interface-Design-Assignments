import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.assessment2.network.RetrofitInstance
import com.example.assessment2.ImageResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DogImagesViewModel : ViewModel() {

    private val _images = MutableLiveData<List<String>>()
    val images: LiveData<List<String>> get() = _images

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> get() = _error

    // Modify the function to accept 'page' as a parameter
    fun fetchDogImages(breed: String, page: Int) {
        RetrofitInstance.api.getBreedImages(breed, page).enqueue(object : Callback<ImageResponse> {
            override fun onResponse(call: Call<ImageResponse>, response: Response<ImageResponse>) {
                if (response.isSuccessful) {
                    val newImages = response.body()?.message ?: emptyList()
                    val currentImages = _images.value ?: emptyList()
                    _images.postValue(currentImages + newImages)  // Append new images
                } else {
                    _error.postValue("Failed to fetch images: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<ImageResponse>, t: Throwable) {
                _error.postValue("Failed to fetch images: ${t.message}")
            }
        })
    }

}

