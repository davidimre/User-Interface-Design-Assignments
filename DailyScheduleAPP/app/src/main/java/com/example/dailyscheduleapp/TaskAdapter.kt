package com.example.dailyscheduleapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val taskList: List<Task>,
    private val onTaskChecked: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val taskIcon: ImageView = view.findViewById(R.id.taskIcon) // Matches the ImageView ID in the layout
        val taskTitle: TextView = view.findViewById(R.id.taskTitle) // Correct ID for the task title
        val taskTime: TextView = view.findViewById(R.id.taskTime) // Correct ID for the task time
        val taskCheckbox: CheckBox = view.findViewById(R.id.taskCheckbox) // Correct ID for the checkbox
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task_card, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]
        holder.taskTitle.text = task.title // Updated to taskTitle
        holder.taskTime.text = task.time
        holder.taskCheckbox.isChecked = task.isCompleted

        // Handle checkbox changes
        holder.taskCheckbox.setOnCheckedChangeListener { _, isChecked ->
            task.isCompleted = isChecked
            onTaskChecked(task)
        }
    }


    override fun getItemCount(): Int {
        return taskList.size
    }
}

