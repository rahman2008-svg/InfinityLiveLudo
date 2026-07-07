package com.infinity.ludo.ui.gameover

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.infinity.ludo.databinding.ActivityGameOverBinding

class GameOverActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameOverBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameOverBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
