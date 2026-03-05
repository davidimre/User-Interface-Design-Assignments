package com.example.assessment2

data class ImageResponse(
    val message: List<String>,  // List of image URLs
    val status: String
)

data class BreedResponse(
    val message: Map<String, List<String>>,  // Breed and their associated images
    val status: String
)
