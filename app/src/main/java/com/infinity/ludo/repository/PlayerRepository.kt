package com.infinity.ludo.repository

import com.infinity.ludo.database.PlayerDao

class PlayerRepository(private val playerDao: PlayerDao) {
    suspend fun getPlayer(id: Int) = playerDao.getPlayer(id)
    suspend fun savePlayer(player: Player) = playerDao.insertPlayer(player)
}
