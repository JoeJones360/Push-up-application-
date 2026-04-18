package com.example.pushupapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_sessions")
data class WorkoutSession(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val pushUpCount: Int,
    val durationSeconds: Long,
    val timestamp: Long = System.currentTimeMillis()
)
