package com.example.dailyscheduleapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var taskAdapter: TaskAdapter
    private lateinit var tasks: MutableList<Task>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Initialize tasks and load saved times
        tasks = mutableListOf(
            Task("Take medication", "9:00 AM", false),
            Task("Eat breakfast", "9:30 AM", false),
            Task("Drink water", "10:10 AM", false),
            Task("Doctor's Appointment", "12:00 PM", false),
            Task("Daily Walk", "4:00 PM", false),
            Task("Nighttime Bathroom", "8:00 PM", false)
        )
        loadReminderTimes() // Load saved times

        // Set up adapter
        taskAdapter = TaskAdapter(tasks) { task ->
            println("Task updated: $task")
        }
        recyclerView.adapter = taskAdapter

        // Floating Action Button to go to the Set Reminders page
        val editButton: FloatingActionButton = findViewById(R.id.editButton)
        editButton.setOnClickListener {
            val intent = Intent(this, SetRemindersActivity::class.java)
            startActivityForResult(intent, 1) // Request code 1
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1 && resultCode == RESULT_OK) {
            val updatedTimes = data?.getSerializableExtra("reminderTimes") as? HashMap<String, String>
            if (updatedTimes != null) {
                tasks.forEach { task ->
                    updatedTimes[task.title]?.let { newTime ->
                        task.time = newTime
                    }
                }
                taskAdapter.notifyDataSetChanged()
            }
        }
    }

    private fun loadReminderTimes() {
        val sharedPreferences = getSharedPreferences("ReminderPrefs", Context.MODE_PRIVATE)
        tasks.forEach { task ->
            sharedPreferences.getString(task.title, task.time)?.let { savedTime ->
                task.time = savedTime
            }
        }
        println("Reminder times loaded: $tasks") // Debug log
    }
}