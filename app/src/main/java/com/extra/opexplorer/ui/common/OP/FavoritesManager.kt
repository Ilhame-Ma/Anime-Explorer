package com.extra.opexplorer.ui.common.OP

import android.content.Context
import com.extra.opexplorer.data.model.OP.Fruit
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object FavoritesManager {

    private const val PREFS_NAME = "onepiece_favorites"
    private const val KEY_FRUITS = "favorite_fruits"

    fun addFavorite(context: Context, fruit: Fruit) {
        val favorites = getFavorites(context).toMutableList()
        if (favorites.none { it.id == fruit.id }) {
            favorites.add(fruit)
        }
        saveFavorites(context, favorites)
    }

    fun removeFavorite(context: Context, fruit: Fruit) {
        val favorites = getFavorites(context).toMutableList()
        favorites.removeAll { it.id == fruit.id }
        saveFavorites(context, favorites)
    }

    fun getFavorites(context: Context): List<Fruit> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_FRUITS, null) ?: return emptyList()
        val type = object : TypeToken<List<Fruit>>() {}.type
        return Gson().fromJson(json, type)
    }

    private fun saveFavorites(context: Context, fruits: List<Fruit>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(fruits)
        prefs.edit().putString(KEY_FRUITS, json).apply()
    }

    fun isFavorite(context: Context, fruit: Fruit): Boolean {
        return getFavorites(context).any { it.id == fruit.id }
    }

}