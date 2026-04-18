package com.example.pushupapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.pushupapp.data.AppDatabase
import com.example.pushupapp.data.WorkoutSession
import kotlinx.coroutines.launch

class WorkoutViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).workoutDao()

    val allSessions: LiveData<List<WorkoutSession>> = dao.getAllSessions()
    val totalPushUps: LiveData<Int?> = dao.getTotalPushUps()
    val bestSession: LiveData<Int?> = dao.getBestSession()
    val totalSessions: LiveData<Int> = dao.getTotalSessions()

    fun saveSession(pushUpCount: Int, durationSeconds: Long) {
        viewModelScope.launch {
            dao.insert(WorkoutSession(pushUpCount = pushUpCount, durationSeconds = durationSeconds))
        }
    }
}
