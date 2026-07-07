package com.infinity.ludo.model

data class Statistics(
    val gamesPlayed: Int,
    val wins: Int,
    val losses: Int,
    val draws: Int,
    val averageTime: Long,
    val highestWinStreak: Int,
    val fastestWin: Long
)
