package com.infinity.ludo.engine

import android.content.Context
import android.media.SoundPool
import android.os.Build
import com.infinity.ludo.R

class SoundEngine(context: Context) {
    private val soundPool = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        SoundPool.Builder().setMaxStreams(5).build()
    } else {
        SoundPool(5, android.media.AudioManager.STREAM_MUSIC, 0)
    }
    private var diceSoundId: Int = 0
    private var winnerSoundId: Int = 0
    private var buttonSoundId: Int = 0

    init {
        diceSoundId = soundPool.load(context, R.raw.dice_roll, 1)
        winnerSoundId = soundPool.load(context, R.raw.winner, 1)
        buttonSoundId = soundPool.load(context, R.raw.button, 1)
    }

    fun playDiceRoll() {
        soundPool.play(diceSoundId, 1f, 1f, 0, 0, 1f)
    }

    fun playWinner() {
        soundPool.play(winnerSoundId, 1f, 1f, 0, 0, 1f)
    }

    fun playButton() {
        soundPool.play(buttonSoundId, 1f, 1f, 0, 0, 1f)
    }

    fun release() {
        soundPool.release()
    }
}
