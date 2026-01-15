package com.hindumantras.sangrah

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BrowseCategoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_browse_category)

        val browseType = intent.getStringExtra("BROWSE_TYPE") ?: ""
        val browseTitle = intent.getStringExtra("BROWSE_TITLE") ?: ""

        title = browseTitle
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val categories = when (browseType) {
            "deity" -> MantraDatabase.getDeityCategories()
            "occasion" -> MantraDatabase.getOccasionCategories()
            "purpose" -> MantraDatabase.getPurposeCategories()
            "type" -> MantraDatabase.getTypeCategories()
            else -> emptyList()
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewCategories)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = SimpleCategoryAdapter(categories) { categoryId ->
            val intent = Intent(this, MantraListActivity::class.java)
            intent.putExtra("BROWSE_TYPE", browseType)
            intent.putExtra("CATEGORY_ID", categoryId)
            intent.putExtra("CATEGORY_NAME", categories.find { it.id == categoryId }?.name ?: "")
            startActivity(intent)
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
