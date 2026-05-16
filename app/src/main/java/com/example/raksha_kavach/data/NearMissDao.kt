package com.example.raksha_kavach.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NearMissDao {
    @Insert
    suspend fun insert(nearMiss: NearMiss): Long

    @Query("SELECT * FROM near_miss ORDER BY timestamp DESC")
    fun getAllNearMisses(): Flow<List<NearMiss>>
}
