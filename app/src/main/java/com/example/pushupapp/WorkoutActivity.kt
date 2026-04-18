package com.example.pushupapp

import android.os.Bundle
import android.os.SystemClock
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.pushupapp.databinding.ActivityWorkoutBinding
import com.example.pushupapp.viewmodel.WorkoutViewModel

class WorkoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWorkoutBinding
    private val viewModel: WorkoutViewModel by viewModels()

    private var pushUpCount = 0
    private var startTime = 0L
    private var isWorkoutActive = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWorkoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        startWorkout()
        setupClickListeners()
    }

    private fun startWorkout() {
        pushUpCount = 0
        isWorkoutActive = true
        startTime = SystemClock.elapsedRealtime()
        binding.chronometer.base = startTime
        binding.chronometer.start()
        updateCounter()
    }

    private fun setupClickListeners() {
        binding.btnAdd.setOnClickListener {
            if (isWorkoutActive) {
                pushUpCount++
                updateCounter()
                animateCounter()
            }
        }

        binding.btnMinus.setOnClickListener {
            if (isWorkoutActive && pushUpCount > 0) {
                pushUpCount--
                updateCounter()
            }
        }

        binding.btnFinish.setOnClickListener {
            finishWorkout()
        }
    }

    private fun updateCounter() {
        binding.tvCounter.text = pushUpCount.toString()
    }

    private fun animateCounter() {
        binding.tvCounter.animate()
            .scaleX(1.2f)
            .scaleY(1.2f)
            .setDuration(100)
            .withEndAction {
                binding.tvCounter.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }.start()
    }

    private fun finishWorkout() {
        if (pushUpCount == 0) {
            AlertDialog.Builder(this)
                .setTitle("No push-ups recorded")
                .setMessage("Are you sure you want to finish without recording any push-ups?")
                .setPositiveButton("Finish") { _, _ -> saveAndExit() }
                .setNegativeButton("Continue", null)
                .show()
        } else {
            saveAndExit()
        }
    }

    private fun saveAndExit() {
        binding.chronometer.stop()
        isWorkoutActive = false
        val durationSeconds = (SystemClock.elapsedRealtime() - startTime) / 1000
        if (pushUpCount > 0) {
            viewModel.saveSession(pushUpCount, durationSeconds)
        }
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        binding.chronometer.stop()
    }
}
