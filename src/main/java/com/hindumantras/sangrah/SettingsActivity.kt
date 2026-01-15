package com.hindumantras.sangrah

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


import android.content.Context
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    private lateinit var fontSizeSeekBar: SeekBar
    private lateinit var fontSizePreview: TextView
    private lateinit var themeRadioGroup: RadioGroup
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Connect UI elements
        fontSizeSeekBar = findViewById(R.id.fontSizeSeekBar)
        fontSizePreview = findViewById(R.id.fontSizePreview)
        themeRadioGroup = findViewById(R.id.themeRadioGroup)
        saveButton = findViewById(R.id.saveButton)

        // Load saved settings
        loadSettings()

        // Font size slider
        fontSizeSeekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val fontSize = progress + 16 // Min size 16sp
                fontSizePreview.textSize = fontSize.toFloat()
                fontSizePreview.text = "Preview Text - ${fontSize}sp"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Save button
        saveButton.setOnClickListener {
            saveSettings()
            Toast.makeText(this, "Settings Saved! ✓", Toast.LENGTH_SHORT).show()
            finish() // Go back to main screen
        }
    }

    private fun loadSettings() {
        val prefs = getSharedPreferences("MantraSettings", Context.MODE_PRIVATE)

        // Load font size
        val fontSize = prefs.getInt("fontSize", 24)
        fontSizeSeekBar.progress = fontSize - 16
        fontSizePreview.textSize = fontSize.toFloat()
        fontSizePreview.text = "Preview Text - ${fontSize}sp"

        // Load theme
        val isDark = prefs.getBoolean("isDarkTheme", false)
        if (isDark) {
            findViewById<RadioButton>(R.id.darkTheme).isChecked = true
        } else {
            findViewById<RadioButton>(R.id.lightTheme).isChecked = true
        }
    }

    private fun saveSettings() {
        val prefs = getSharedPreferences("MantraSettings", Context.MODE_PRIVATE)
        val editor = prefs.edit()

        // Save font size
        val fontSize = fontSizeSeekBar.progress + 16
        editor.putInt("fontSize", fontSize)

        // Save theme
        val isDark = findViewById<RadioButton>(R.id.darkTheme).isChecked
        editor.putBoolean("isDarkTheme", isDark)

        editor.apply()
    }
}
