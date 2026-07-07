package com.infinity.ludo.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.infinity.ludo.model.Player

@Dao
interface PlayerDao {
    @Insert
    suspend fun insertPlayer(player: Player)

    @Query("SELECT * FROM player WHERE id = :id")
    suspend fun getPlayer(id: Int): Player?
}
