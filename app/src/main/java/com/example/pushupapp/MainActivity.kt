package com.example.pushupapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.pushupapp.databinding.ActivityMainBinding
import com.example.pushupapp.viewmodel.WorkoutViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: WorkoutViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        observeStats()
        setupClickListeners()
    }

    private fun observeStats() {
        viewModel.totalPushUps.observe(this) { total ->
            binding.tvTotalPushUps.text = (total ?: 0).toString()
        }
        viewModel.bestSession.observe(this) { best ->
            binding.tvBestSession.text = (best ?: 0).toString()
        }
        viewModel.totalSessions.observe(this) { count ->
            binding.tvTotalSessions.text = count.toString()
        }
    }

    private fun setupClickListeners() {
        binding.btnStartWorkout.setOnClickListener {
            startActivity(Intent(this, WorkoutActivity::class.java))
        }
        binding.btnViewHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
    }
}
