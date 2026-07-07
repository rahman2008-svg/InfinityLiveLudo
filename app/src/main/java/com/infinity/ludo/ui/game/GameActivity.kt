package com.infinity.ludo.ui.game

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.content.res.Configuration
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.infinity.ludo.databinding.ActivityGameBinding
import com.infinity.ludo.engine.GameEngine
import com.infinity.ludo.engine.SoundEngine
import com.infinity.ludo.model.Player
import com.infinity.ludo.util.Constants
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GameActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding
    private lateinit var gameEngine: GameEngine
    private lateinit var soundEngine: SoundEngine

    private var gameMode = Constants.GAME_MODE_OFFLINE // default

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        soundEngine = SoundEngine(this)
        gameEngine = GameEngine(this, binding.ludoBoardView)

        // Retrieve mode
        gameMode = intent.getStringExtra("mode") ?: Constants.GAME_MODE_OFFLINE

        // Setup players (example: 4 players for offline)
        val players = listOf(
            Player("Player 1", "#FF0000"),
            Player("Player 2", "#00FF00"),
            Player("Player 3", "#0000FF"),
            Player("Player 4", "#FFFF00")
        )
        gameEngine.initializeGame(players, gameMode)

        // Listen for dice roll
        binding.btnRollDice.setOnClickListener {
            if (gameEngine.isMyTurn()) {
                rollDice()
            } else {
                Toast.makeText(this, "Not your turn", Toast.LENGTH_SHORT).show()
            }
        }

        // Listen for token selection (from board view)
        binding.ludoBoardView.setOnTokenClickListener { token ->
            gameEngine.handleTokenClick(token)
        }

        // Back button
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Update UI when turn changes
        lifecycleScope.launch {
            gameEngine.turnFlow.collect { turn ->
                binding.tvCurrentTurn.text = "Turn: ${turn.name}"
            }
        }
    }

    private fun rollDice() {
        soundEngine.playDiceRoll()
        binding.diceView.rollDice { value ->
            // Dice roll finished
            gameEngine.onDiceRolled(value)
            // Update dice value display
            binding.tvDiceValue.text = value.toString()
            // Move token automatically if possible
            gameEngine.moveTokenIfPossible()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        soundEngine.release()
    }
}
