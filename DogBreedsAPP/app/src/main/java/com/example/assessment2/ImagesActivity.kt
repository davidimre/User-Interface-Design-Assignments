package com.example.assessment2

import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.assessment2.FavoritesManager


class ImagesActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var loadingText: TextView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ImagesAdapter
    private lateinit var breed: String
    private lateinit var dogImagesViewModel: DogImagesViewModel
    private lateinit var loadMoreButton: Button
    private var currentPage = 1 // Keep track of the current page for loading more images

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_images)

        // Initialize Views
        progressBar = findViewById(R.id.progressBar)
        loadingText = findViewById(R.id.loadingText)
        recyclerView = findViewById(R.id.recyclerView)
        loadMoreButton = findViewById(R.id.loadMoreButton)

        // Get breed from intent
        breed = intent.getStringExtra("breed") ?: ""

        // Check if breed is available
        if (breed.isEmpty()) {
            Toast.makeText(this, "No breed selected", Toast.LENGTH_SHORT).show()
            finish()  // Close the activity if no breed was passed
            return
        }

        // Initialize the adapter and recyclerView
        adapter = ImagesAdapter { image ->
            // Toggle favorite status when an image is clicked
            if (FavoritesManager.isFavorite(this, image)) {
                removeFromFavorites(image)
            } else {
                addToFavorites(image)
            }
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Initialize DogImagesViewModel
        dogImagesViewModel = ViewModelProvider(this).get(DogImagesViewModel::class.java)

        // **Show loading spinner and message for loading images**
        showLoading(true)

        // Fetch the dog images after a delay for the selected breed
        Handler().postDelayed({
            dogImagesViewModel.fetchDogImages(breed, currentPage)
        }, 2000)  // Delay for at least 2 seconds to show loading animation

        // Observe images from DogImagesViewModel
        dogImagesViewModel.images.observe(this) { images ->
            // Hide loading spinner and message once images are loaded
            showLoading(false)

            // Check if the images are empty
            if (images.isEmpty()) {
                Toast.makeText(this, "No images found for breed: $breed", Toast.LENGTH_SHORT).show()
            } else {
                // Pass the images to the adapter and favorites list
                adapter.submitList(images, FavoritesManager.getFavorites(this))

                // Handle "Load More" button visibility
                loadMoreButton.visibility = if (images.isNotEmpty()) View.VISIBLE else View.GONE
            }
        }

        // Handle any error from DogImagesViewModel (if images couldn't be fetched)
        dogImagesViewModel.error.observe(this) { errorMessage ->
            showLoading(false)
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
        }

        // Handle "Load More" button click
        loadMoreButton.setOnClickListener {
            Log.d("ImagesActivity", "Load More Button Clicked, Page: $currentPage")
            currentPage++
            dogImagesViewModel.fetchDogImages(breed, currentPage)  // Increment page number
        }

    }

    private fun showLoading(isLoading: Boolean) {
        // Show or hide loading spinner and text based on the isLoading flag
        if (isLoading) {
            progressBar.visibility = View.VISIBLE
            loadingText.visibility = View.VISIBLE
            loadingText.text = "Loading images. Please wait..."
            recyclerView.visibility = View.GONE
        } else {
            progressBar.visibility = View.GONE
            loadingText.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }

    private fun addToFavorites(image: String) {
        FavoritesManager.addToFavorites(this, image)
        Toast.makeText(this, "Added to favorites", Toast.LENGTH_SHORT).show()
        adapter.notifyDataSetChanged() // Update the adapter to reflect the change
    }

    private fun removeFromFavorites(image: String) {
        FavoritesManager.removeFromFavorites(this, image)
        Toast.makeText(this, "Removed from favorites", Toast.LENGTH_SHORT).show()
        adapter.notifyDataSetChanged() // Update the adapter to reflect the change
    }

    // Override the back button press to show a confirmation dialog
    override fun onBackPressed() {
        val dialog = AlertDialog.Builder(this)
            .setMessage("You would like to navigate back to the breeds list?")
            .setPositiveButton("Yes") { _, _ -> super.onBackPressed() }
            .setNegativeButton("No", null)
            .create()
        dialog.show()
    }
}
