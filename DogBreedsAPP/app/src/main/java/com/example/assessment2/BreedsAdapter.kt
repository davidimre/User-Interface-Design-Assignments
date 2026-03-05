package com.example.assessment2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView


class BreedsAdapter(private val onBreedClick: (String) -> Unit) :
    RecyclerView.Adapter<BreedsAdapter.BreedViewHolder>() {

    private var breeds = listOf<String>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BreedViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_breed, parent, false)
        return BreedViewHolder(view)
    }

    override fun onBindViewHolder(holder: BreedViewHolder, position: Int) {
        val breed = breeds[position]
        holder.bind(breed)
    }

    override fun getItemCount(): Int = breeds.size

    fun submitList(breeds: List<String>) {
        this.breeds = breeds
        notifyDataSetChanged()
    }

    inner class BreedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val breedName: TextView = itemView.findViewById(R.id.breedName)

        fun bind(breed: String) {
            breedName.text = breed
            itemView.setOnClickListener { onBreedClick(breed) }
        }
    }
}
