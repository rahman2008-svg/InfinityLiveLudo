package com.infinity.ludo.model

data class Player(val name: String, val color: String, val id: Int = 0) {
    var tokens: MutableList<Token> = mutableListOf()
    var finished: Boolean = false
    var rank: Int = 0
}
