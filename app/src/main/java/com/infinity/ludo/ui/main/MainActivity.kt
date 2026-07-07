package com.infinity.ludo.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.infinity.ludo.R
import com.infinity.ludo.databinding.ActivityMainBinding
import com.infinity.ludo.ui.about.AboutActivity
import com.infinity.ludo.ui.game.GameActivity
import com.infinity.ludo.ui.lobby.LobbyActivity
import com.infinity.ludo.ui.online.OnlineActivity
import com.infinity.ludo.ui.profile.ProfileActivity
import com.infinity.ludo.ui.settings.SettingsActivity
import com.infinity.ludo.ui.statistics.StatisticsActivity
import com.infinity.ludo.util.Preferences
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Check first launch
        if (Preferences.isFirstLaunch(this)) {
            // show intro / permission dialog
            Preferences.setFirstLaunch(this, false)
        }

        binding.btnPlayOffline.setOnClickListener {
            startActivity(Intent(this, GameActivity::class.java).apply {
                putExtra("mode", "OFFLINE")
            })
        }
        binding.btnPlayOnline.setOnClickListener {
            startActivity(Intent(this, OnlineActivity::class.java))
        }
        binding.btnTournament.setOnClickListener {
            // TODO: tournament
        }
        binding.btnDailyRewards.setOnClickListener {
            // TODO: daily rewards
        }
        binding.btnEvents.setOnClickListener {
            // TODO: events
        }
        binding.btnFriends.setOnClickListener {
            // TODO: friends
        }
        binding.btnShop.setOnClickListener {
            // TODO: shop
        }
        binding.btnInventory.setOnClickListener {
            // TODO: inventory
        }
        binding.btnAchievements.setOnClickListener {
            // TODO: achievements
        }
        binding.btnLeaderboard.setOnClickListener {
            // TODO: leaderboard
        }
        binding.btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        binding.btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        binding.btnStatistics.setOnClickListener {
            startActivity(Intent(this, StatisticsActivity::class.java))
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_about -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }
            R.id.action_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
