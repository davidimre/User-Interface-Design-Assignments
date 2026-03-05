package com.example.assessment2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import android.util.Log

class ImagesAdapter(private val onImageClick: (String) -> Unit) : RecyclerView.Adapter<ImagesAdapter.ImageViewHolder>() {

    private var images = listOf<String>()
    private var favorites = mutableSetOf<String>() // Stores favorite image URLs

    // Constructor to pass the current favorite images
    fun submitList(images: List<String>, favorites: Set<String>) {
        Log.d("ImagesAdapter", "Images: $images, Favorites: $favorites")
        this.images = images
        this.favorites = favorites.toMutableSet()  // Update with current favorites
        notifyDataSetChanged()  // Notify the adapter to update the UI
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_image, parent, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val imageUrl = images[position]
        holder.bind(imageUrl)
    }

    override fun getItemCount(): Int = images.size

    inner class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.imageView)
        private val starIcon: ImageView = itemView.findViewById(R.id.starIcon)

        fun bind(imageUrl: String) {
            // Load image using Glide
            Glide.with(itemView.context).load(imageUrl).into(imageView)

            // Show filled star if the image is in favorites
            updateStarIcon(imageUrl)

            // Set the image click listener (for opening in full screen, or any other purpose)
            itemView.setOnClickListener {
                onImageClick(imageUrl)
            }

            // Set long-click listener to show options menu for adding/removing from favorites
            itemView.setOnLongClickListener {
                showOptionsMenu(imageUrl)
                true
            }
        }

        // Updates the star icon based on whether the image is in favorites
        private fun updateStarIcon(imageUrl: String) {
            if (favorites.contains(imageUrl)) {
                starIcon.setImageResource(R.drawable.ic_star) // Filled star
            } else {
                starIcon.setImageResource(R.drawable.ic_star_border) // Empty star
            }
        }

        // Show a PopupMenu when long-clicked
        private fun showOptionsMenu(imageUrl: String) {
            val popupMenu = PopupMenu(itemView.context, itemView)
            popupMenu.menuInflater.inflate(R.menu.image_options_menu, popupMenu.menu)

            // Set the menu item click listener
            popupMenu.setOnMenuItemClickListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.add_to_favorites -> {
                        if (favorites.contains(imageUrl)) {
                            favorites.remove(imageUrl)
                            updateStarIcon(imageUrl)
                        } else {
                            favorites.add(imageUrl)
                            updateStarIcon(imageUrl)
                        }
                        true
                    }
                    else -> false
                }
            }
            popupMenu.show()
        }
    }
}
