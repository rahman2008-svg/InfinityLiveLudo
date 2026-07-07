package com.infinity.ludo.ui.win

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.infinity.ludo.databinding.ActivityWinBinding

class WinActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWinBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWinBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
