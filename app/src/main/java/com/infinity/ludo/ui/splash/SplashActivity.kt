package com.infinity.ludo.ui.splash

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.infinity.ludo.databinding.ActivitySplashBinding
import com.infinity.ludo.ui.main.MainActivity

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Animate logo and dice
        binding.logoImageView.animate()
            .scaleX(1.2f).scaleY(1.2f)
            .setDuration(1000)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .setListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    // start dice roll animation
                    binding.diceImageView.animate()
                        .rotationBy(720f)
                        .setDuration(800)
                        .start()
                }
            })
            .start()

        // Simulate loading progress
        val progressRunnable = object : Runnable {
            override fun run() {
                if (binding.progressBar.progress < 100) {
                    binding.progressBar.progress += 5
                    Handler(Looper.getMainLooper()).postDelayed(this, 50)
                } else {
                    // Navigate to main
                    startActivity(Intent(this@SplashActivity, MainActivity::class.java))
                    finish()
                }
            }
        }
        Handler(Looper.getMainLooper()).postDelayed(progressRunnable, 500)
    }
}
