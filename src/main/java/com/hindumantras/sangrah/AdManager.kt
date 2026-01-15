package com.hindumantras.sangrah

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

object AdManager {

    private const val TAG = "AdManager"
    private var interstitialAd: InterstitialAd? = null
    private var mantrasViewedCount = 0
    private var isLoadingAd = false

    fun initialize(context: Context) {
        Log.d(TAG, "🚀 Initializing AdManager")
        loadInterstitialAd(context)
    }

    private fun loadInterstitialAd(context: Context) {
        if (isLoadingAd) {
            Log.d(TAG, "⏭️ Ad is already loading")
            return
        }

        isLoadingAd = true
        val adRequest = AdRequest.Builder().build()

        Log.d(TAG, "📥 Loading interstitial ad...")

        InterstitialAd.load(
            context,
            AdConfig.INTERSTITIAL_AD_ID,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    Log.d(TAG, "✅ Interstitial ad loaded successfully")
                    interstitialAd = ad
                    isLoadingAd = false
                    setupAdCallbacks()
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    Log.e(TAG, "❌ Failed to load interstitial ad: ${loadAdError.code} - ${loadAdError.message}")
                    interstitialAd = null
                    isLoadingAd = false
                }
            }
        )
    }

    private fun setupAdCallbacks() {
        interstitialAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                Log.d(TAG, "✅ Ad was dismissed - resetting counter")
                interstitialAd = null
                mantrasViewedCount = 0  // ✅ Reset ONLY when ad is dismissed
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                Log.e(TAG, "❌ Ad failed to show: ${adError.code} - ${adError.message}")
                interstitialAd = null
                mantrasViewedCount = 0  // ✅ Reset even if ad fails to show
            }

            override fun onAdShowedFullScreenContent() {
                Log.d(TAG, "👁️ Ad showed fullscreen content")
            }
        }
    }

    fun onMantraViewed(activity: Activity) {
        mantrasViewedCount++
        Log.d(TAG, "📖 Mantra viewed! Count: $mantrasViewedCount / ${AdConfig.MANTRAS_BEFORE_INTERSTITIAL}")

        if (mantrasViewedCount >= AdConfig.MANTRAS_BEFORE_INTERSTITIAL) {
            Log.d(TAG, "🎯 Threshold reached! Attempting to show ad...")
            showInterstitialAd(activity)
            // ✅ DON'T reset here! Reset happens in callbacks after ad shows/fails
        } else {
            Log.d(TAG, "⏳ Need ${AdConfig.MANTRAS_BEFORE_INTERSTITIAL - mantrasViewedCount} more views")
        }
    }

    private fun showInterstitialAd(activity: Activity) {
        if (interstitialAd != null) {
            Log.d(TAG, "🎬 Displaying interstitial ad")
            interstitialAd?.show(activity)
            // Load next ad after showing
            loadInterstitialAd(activity)
        } else {
            Log.w(TAG, "⚠️ Interstitial ad not ready yet! Will show after next load.")
            // Don't reset counter - let it accumulate until ad is ready
            loadInterstitialAd(activity)
        }
    }

    fun resetCounter() {
        mantrasViewedCount = 0
        Log.d(TAG, "🔄 Counter manually reset")
    }
}
