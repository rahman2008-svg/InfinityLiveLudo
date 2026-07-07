package com.infinity.ludo.engine

import kotlin.random.Random

object DiceEngine {
    fun roll(): Int = Random.nextInt(1, 7)
}
