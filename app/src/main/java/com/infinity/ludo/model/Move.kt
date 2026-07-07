package com.infinity.ludo.model

data class Move(val token: Token, val from: Int, val to: Int, val isCapture: Boolean = false)
