package com.infinity.ludo.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.infinity.ludo.model.Statistics

@Dao
interface StatisticsDao {
    @Insert
    suspend fun insertStatistics(statistics: Statistics)

    @Query("SELECT * FROM statistics WHERE id = 1")
    suspend fun getStatistics(): Statistics?
}
