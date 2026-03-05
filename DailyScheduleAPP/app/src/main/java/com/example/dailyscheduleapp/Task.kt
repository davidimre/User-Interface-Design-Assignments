package com.example.dailyscheduleapp

data class Task(
    val title: String, // Remains immutable
    var time: String,  // Change this to 'var' to allow updates
    var isCompleted: Boolean
)

