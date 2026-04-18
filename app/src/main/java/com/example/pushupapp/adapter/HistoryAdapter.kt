package com.example.pushupapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.pushupapp.data.WorkoutSession
import com.example.pushupapp.databinding.ItemWorkoutHistoryBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class HistoryAdapter : ListAdapter<WorkoutSession, HistoryAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWorkoutHistoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemWorkoutHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("MMM dd, yyyy  HH:mm", Locale.getDefault())

        fun bind(session: WorkoutSession) {
            binding.tvPushUpCount.text = "${session.pushUpCount} push-ups"
            binding.tvDate.text = dateFormat.format(Date(session.timestamp))
            binding.tvDuration.text = formatDuration(session.durationSeconds)
        }

        private fun formatDuration(seconds: Long): String {
            val mins = TimeUnit.SECONDS.toMinutes(seconds)
            val secs = seconds % 60
            return if (mins > 0) "${mins}m ${secs}s" else "${secs}s"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<WorkoutSession>() {
        override fun areItemsTheSame(oldItem: WorkoutSession, newItem: WorkoutSession) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: WorkoutSession, newItem: WorkoutSession) =
            oldItem == newItem
    }
}
