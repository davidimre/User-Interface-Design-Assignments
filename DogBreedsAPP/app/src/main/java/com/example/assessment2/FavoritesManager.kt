package com.example.assessment2

import android.content.Context

    object FavoritesManager {
        private const val PREF_NAME = "favorites_prefs"
        private const val FAVORITES_KEY = "favorites"

        // Add image to favorites
        fun addToFavorites(context: Context, imageUrl: String) {
            val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            val favorites = getFavorites(context).toMutableSet()
            favorites.add(imageUrl)
            sharedPreferences.edit().putStringSet(FAVORITES_KEY, favorites).apply()
        }
        fun isFavorite(context: Context, imageUrl: String): Boolean {
            val favorites = getFavorites(context)
            return favorites.contains(imageUrl)
        }

        // Remove image from favorites
        fun removeFromFavorites(context: Context, imageUrl: String) {
            val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            val favorites = getFavorites(context).toMutableSet()
            favorites.remove(imageUrl)
            sharedPreferences.edit().putStringSet(FAVORITES_KEY, favorites).apply()
        }

        // Get list of favorites
        fun getFavorites(context: Context): Set<String> {
            val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            return sharedPreferences.getStringSet(FAVORITES_KEY, mutableSetOf()) ?: mutableSetOf()
        }
    }

