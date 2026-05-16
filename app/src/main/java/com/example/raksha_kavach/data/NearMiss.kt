package com.example.raksha_kavach.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "near_miss")
data class NearMiss(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val task: String,
    val description: String,
    val timestamp: Long
)
