package com.hindumantras.sangrah

import android.content.Context
import android.content.SharedPreferences

object FavoritesManager {

    private const val PREFS_NAME = "MantraFavorites"
    private const val KEY_FAVORITES = "favorites"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun isFavorite(context: Context, mantraId: Int): Boolean {
        val favorites = getFavoriteIds(context)
        return favorites.contains(mantraId)
    }

    fun toggleFavorite(context: Context, mantraId: Int) {
        val prefs = getPrefs(context)
        val favorites = getFavoriteIds(context).toMutableSet()

        if (favorites.contains(mantraId)) {
            favorites.remove(mantraId)
        } else {
            favorites.add(mantraId)
        }

        prefs.edit()
            .putStringSet(KEY_FAVORITES, favorites.map { it.toString() }.toSet())
            .apply()
    }

    fun getFavoriteIds(context: Context): Set<Int> {
        val prefs = getPrefs(context)
        val stringSet = prefs.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
        return stringSet.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun getFavorites(context: Context): List<Mantra> {
        val favoriteIds = getFavoriteIds(context)
        return MantraDatabase.mantras.filter { favoriteIds.contains(it.id) }
    }
}
