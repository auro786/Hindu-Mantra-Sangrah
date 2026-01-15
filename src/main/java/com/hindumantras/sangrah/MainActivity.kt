package com.hindumantras.sangrah

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.GridLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration

class MainActivity : AppCompatActivity() {

    private val browseOptions = listOf(
        BrowseOption("deity", "Browse by Deity", "🕉️", "Find mantras by Hindu deities"),
        BrowseOption("occasion", "Browse by Occasion", "🎊", "Mantras for special occasions"),
        BrowseOption("purpose", "Browse by Purpose", "🎯", "Find by specific purpose"),
        BrowseOption("type", "Browse by Type", "📿", "Different types of mantras")
    )

    private lateinit var adView: AdView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.elevation = 0f
        title = "Hindu Mantras Sangrah"

        // Initialize AdMob
        initializeAds()

        setupBrowseCards()
        setupBottomNavigation()
    }

//    private fun initializeAds() {
//        // ✅ This is all you need for emulator
//        val testDeviceIds = listOf(
//            AdRequest.DEVICE_ID_EMULATOR
//        )
//
//        val configuration = RequestConfiguration.Builder()
//            .setTestDeviceIds(testDeviceIds)
//            .build()
//        MobileAds.setRequestConfiguration(configuration)
//
//        // Initialize Mobile Ads SDK
//        MobileAds.initialize(this) { initializationStatus ->
//            Log.d("MainActivity", "✅ AdMob SDK initialized")
//        }
//
//        // Initialize AdManager
//        AdManager.initialize(this)
//
//        // Load banner ad
//        adView = findViewById(R.id.adView)
//        val adRequest = AdRequest.Builder().build()
//
//        adView.adListener = object : com.google.android.gms.ads.AdListener() {
//            override fun onAdLoaded() {
//                Log.d("MainActivity", "✅ Banner ad loaded")
//            }
//
//            override fun onAdFailedToLoad(error: com.google.android.gms.ads.LoadAdError) {
//                Log.e("MainActivity", "❌ Banner failed: ${error.code} - ${error.message}")
//            }
//        }
//
//        adView.loadAd(adRequest)
//    }

    private fun initializeAds() {
        // Initialize Mobile Ads SDK
        MobileAds.initialize(this) { initializationStatus ->
            Log.d("MainActivity", "✅ AdMob SDK initialized")
        }

        // Initialize AdManager
        AdManager.initialize(this)

        // Load banner ad
        adView = findViewById(R.id.adView)
        val adRequest = AdRequest.Builder().build()

        adView.adListener = object : com.google.android.gms.ads.AdListener() {
            override fun onAdLoaded() {
                Log.d("MainActivity", "✅ Banner ad loaded")
            }

            override fun onAdFailedToLoad(error: com.google.android.gms.ads.LoadAdError) {
                Log.e("MainActivity", "❌ Banner failed: ${error.code} - ${error.message}")
            }
        }

        adView.loadAd(adRequest)
    }



    private fun setupBrowseCards() {
        val gridLayout = findViewById<GridLayout>(R.id.gridBrowseOptions)
        gridLayout.removeAllViews()

        browseOptions.forEach { option ->
            val card = layoutInflater.inflate(R.layout.item_browse_option, gridLayout, false) as CardView

            card.findViewById<TextView>(R.id.tvOptionIcon).text = option.icon
            card.findViewById<TextView>(R.id.tvOptionName).text = option.name
            card.findViewById<TextView>(R.id.tvOptionDescription).text = option.description

            card.setOnClickListener {
                val intent = Intent(this, BrowseCategoryActivity::class.java)
                intent.putExtra("BROWSE_TYPE", option.id)
                intent.putExtra("BROWSE_TITLE", option.name)
                startActivity(intent)
            }

            gridLayout.addView(card)
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    false
                }
                R.id.nav_favorites -> {
                    startActivity(Intent(this, FavoritesActivity::class.java))
                    false
                }
                R.id.nav_about -> {
                    startActivity(Intent(this, AboutActivity::class.java))
                    false
                }
                else -> false
            }
        }
    }

    override fun onResume() {
        super.onResume()
        adView.resume()
    }

    override fun onPause() {
        super.onPause()
        adView.pause()
    }

    override fun onDestroy() {
        super.onDestroy()
        adView.destroy()
    }
}
