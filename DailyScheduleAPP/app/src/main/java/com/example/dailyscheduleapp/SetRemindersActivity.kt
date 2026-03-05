package com.example.dailyscheduleapp

import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class SetRemindersActivity : AppCompatActivity() {
    private val reminderTimes = mutableMapOf<String, String>() // Map to store reminder times

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_set_reminders)

        // Load saved reminder times
        loadReminderTimes()

        // Back button functionality
        val backButton: Button = findViewById(R.id.backButton)
        backButton.setOnClickListener {
            saveReminderTimes() // Save reminder times
            val resultIntent = Intent()
            resultIntent.putExtra("reminderTimes", HashMap(reminderTimes))
            setResult(RESULT_OK, resultIntent)
            finish()
        }

        // Add time picker dialog for each reminder button
        findViewById<Button>(R.id.setMedicationReminder).setOnClickListener {
            openTimePicker("Take medication") // Matches Task.title
        }

        findViewById<Button>(R.id.setMealReminder).setOnClickListener {
            openTimePicker("Eat breakfast") // Matches Task.title
        }

        findViewById<Button>(R.id.setWaterReminder).setOnClickListener {
            openTimePicker("Drink water") // Matches Task.title
        }

        findViewById<Button>(R.id.setDoctorReminder).setOnClickListener {
            openTimePicker("Doctor's Appointment") // Matches Task.title
        }

        findViewById<Button>(R.id.setWalkReminder).setOnClickListener {
            openTimePicker("Daily Walk") // Matches Task.title
        }

        findViewById<Button>(R.id.setNightReminder).setOnClickListener {
            openTimePicker("Nighttime Bathroom") // Matches Task.title
        }
    }

    private fun openTimePicker(reminderType: String) {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        // Open the time picker dialog
        TimePickerDialog(this, { _, selectedHour, selectedMinute ->
            // Format the time to include AM/PM
            val calendarInstance = Calendar.getInstance()
            calendarInstance.set(Calendar.HOUR_OF_DAY, selectedHour)
            calendarInstance.set(Calendar.MINUTE, selectedMinute)

            val amPm = if (calendarInstance.get(Calendar.AM_PM) == Calendar.AM) "AM" else "PM"
            val formattedTime = String.format("%02d:%02d %s", calendarInstance.get(Calendar.HOUR), selectedMinute, amPm)

            // Check for duplicate times
            if (reminderTimes.containsValue(formattedTime)) {
                Toast.makeText(this, "Time already set for another reminder!", Toast.LENGTH_SHORT).show()
                return@TimePickerDialog
            }

            // Store the selected time
            reminderTimes[reminderType] = formattedTime

            // Log the updated map
            println("Updated reminderTimes: $reminderTimes") // Debug log

            // Display the reminder type and formatted time in a Toast
            Toast.makeText(this, "$reminderType set for $formattedTime", Toast.LENGTH_SHORT).show()
        }, hour, minute, false).show()
    }

    private fun saveReminderTimes() {
        val sharedPreferences = getSharedPreferences("ReminderPrefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        for ((key, value) in reminderTimes) {
            editor.putString(key, value)
        }
        editor.apply()
        println("Reminder times saved: $reminderTimes") // Debug log
    }

    private fun loadReminderTimes() {
        val sharedPreferences = getSharedPreferences("ReminderPrefs", Context.MODE_PRIVATE)
        for (key in listOf(
            "Take medication",
            "Eat breakfast",
            "Drink water",
            "Doctor's Appointment",
            "Daily Walk",
            "Nighttime Bathroom"
        )) {
            sharedPreferences.getString(key, null)?.let { savedTime ->
                reminderTimes[key] = savedTime
            }
        }
        println("Reminder times loaded: $reminderTimes") // Debug log
    }
}
