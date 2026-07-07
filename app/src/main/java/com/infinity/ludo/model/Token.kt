package com.infinity.ludo.model

data class Token(val id: Int, val playerId: Int, val color: String) {
    var position: Int = -1 // -1 means at home, 0..51 for path, 52..57 for home stretch? 
    var isHome: Boolean = false
    var isFinished: Boolean = false
}
