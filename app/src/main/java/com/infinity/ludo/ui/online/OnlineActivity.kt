package com.infinity.ludo.ui.online

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.infinity.ludo.databinding.ActivityOnlineBinding

class OnlineActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOnlineBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnlineBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        // Setup online features
    }
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
