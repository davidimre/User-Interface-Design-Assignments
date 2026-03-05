package com.example.assessment2

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    private lateinit var progressBar: ProgressBar
    private lateinit var loadingText: TextView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BreedsAdapter
    private lateinit var viewModel: BreedsViewModel // viewModel property

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        progressBar = findViewById(R.id.progressBar)
        loadingText = findViewById(R.id.loadingText)
        recyclerView = findViewById(R.id.recyclerView)

        // Initialize the viewModel
        viewModel = ViewModelProvider(this).get(BreedsViewModel::class.java)

        adapter = BreedsAdapter { breed ->
            val intent = Intent(this, ImagesActivity::class.java)
            intent.putExtra("breed", breed)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Set up the toolbar for the action bar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Simulate loading for 2 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            progressBar.visibility = View.GONE
            loadingText.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
            fetchBreeds()  // Fetch breeds after the 2-second delay
        }, 2000)
    }

    private fun fetchBreeds() {
        // Use Retrofit to fetch the list of dog breeds from the API
        viewModel.fetchBreeds() // Now viewModel is properly initialized
        viewModel.breeds.observe(this) { breeds ->
            adapter.submitList(breeds)
        }
    }

    // Inflate the menu in the toolbar
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.image_options_menu, menu)  // Make sure to use the correct menu XML
        return true
    }

    // Handle item selection from the menu
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.add_to_favorites -> {
                // Add breed to favorites logic here
                true
            }
            R.id.remove_from_favorites -> {
                // Remove breed from favorites logic here
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
