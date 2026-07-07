package com.infinity.ludo.ui.settings

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.infinity.ludo.databinding.ActivitySettingsBinding
import com.infinity.ludo.util.Preferences

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Load settings
        binding.switchMusic.isChecked = Preferences.getMusicEnabled(this)
        binding.switchSound.isChecked = Preferences.getSoundEnabled(this)
        binding.switchVibration.isChecked = Preferences.getVibrationEnabled(this)

        binding.switchMusic.setOnCheckedChangeListener { _, isChecked ->
            Preferences.setMusicEnabled(this, isChecked)
        }
        binding.switchSound.setOnCheckedChangeListener { _, isChecked ->
            Preferences.setSoundEnabled(this, isChecked)
        }
        binding.switchVibration.setOnCheckedChangeListener { _, isChecked ->
            Preferences.setVibrationEnabled(this, isChecked)
        }

        // Language, Theme, etc.
        // ...
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
