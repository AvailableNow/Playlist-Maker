package com.practicum.playlistmaker

import android.os.Bundle
import com.google.android.material.button.MaterialButton
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import android.content.Intent
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonSearch = findViewById<MaterialButton>(R.id.button_search)
        buttonSearch.setOnClickListener {
            val buttonSearchIntent = Intent(this,
                SearchActivity::class.java)
            startActivity(buttonSearchIntent)
        }


        val buttonMedia = findViewById<MaterialButton>(R.id.button_media)
        buttonMedia.setOnClickListener {
            val buttonMediaIntent = Intent(this, MediaActivity::class.java)
            startActivity(buttonMediaIntent)
        }

        val buttonSettings = findViewById<MaterialButton>(R.id.button_settings)
        buttonSettings.setOnClickListener {
            val buttonSettingsIntent = Intent(this, SettingsActivity::class.java)
            startActivity(buttonSettingsIntent)
        }

    }
}