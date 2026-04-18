package com.example.pushupapp.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WorkoutDao {

    @Insert
    suspend fun insert(session: WorkoutSession)

    @Query("SELECT * FROM workout_sessions ORDER BY timestamp DESC")
    fun getAllSessions(): LiveData<List<WorkoutSession>>

    @Query("SELECT SUM(pushUpCount) FROM workout_sessions")
    fun getTotalPushUps(): LiveData<Int?>

    @Query("SELECT MAX(pushUpCount) FROM workout_sessions")
    fun getBestSession(): LiveData<Int?>

    @Query("SELECT COUNT(*) FROM workout_sessions")
    fun getTotalSessions(): LiveData<Int>
}
