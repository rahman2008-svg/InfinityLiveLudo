package com.infinity.ludo.model

data class Profile(
    val username: String,
    val avatar: String,
    val level: Int,
    val xp: Long,
    val coins: Long,
    val gems: Long,
    val country: String,
    val rank: Int,
    val totalWins: Int,
    val totalMatches: Int,
    val winRate: Float,
    val longestStreak: Int
)
