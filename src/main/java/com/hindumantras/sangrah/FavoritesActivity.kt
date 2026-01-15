package com.hindumantras.sangrah

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class FavoritesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        title = "My Favorites"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupBottomNavigation()
    }

    override fun onResume() {
        super.onResume()
        loadFavorites()
    }

    private fun loadFavorites() {
        val favorites = FavoritesManager.getFavorites(this)
        val emptyText = findViewById<TextView>(R.id.tvEmptyFavorites)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewFavorites)

        if (favorites.isEmpty()) {
            emptyText.visibility = TextView.VISIBLE
            recyclerView.visibility = RecyclerView.GONE
        } else {
            emptyText.visibility = TextView.GONE
            recyclerView.visibility = RecyclerView.VISIBLE

            recyclerView.layoutManager = LinearLayoutManager(this)
            recyclerView.adapter = MantraAdapter(favorites) { mantraId ->
                val intent = Intent(this, MantraDetailActivity::class.java)
                intent.putExtra("MANTRA_ID", mantraId)
                startActivity(intent)
            }
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_favorites

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    finish()
                    true
                }
                R.id.nav_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_favorites -> true
                R.id.nav_about -> {
                    startActivity(Intent(this, AboutActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
