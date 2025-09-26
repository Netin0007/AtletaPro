package com.example.atletapro.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.atletapro.data.WorkoutSession
import com.example.atletapro.databinding.ListItemWorkoutBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WorkoutHistoryAdapter : ListAdapter<WorkoutSession, WorkoutHistoryAdapter.WorkoutViewHolder>(WorkoutDiffCallback()) {

    class WorkoutViewHolder(val binding: ListItemWorkoutBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ListItemWorkoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WorkoutViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        val workout = getItem(position)
        holder.binding.apply {
            textViewActivityType.text = workout.activityType
            textViewDuration.text = "${workout.durationInMinutes} min"
            // Formata a data
            val sdf = SimpleDateFormat("dd 'de' MMMM, yyyy", Locale("pt", "BR"))
            textViewDate.text = sdf.format(Date(workout.dateTimestamp))
        }
    }
}

// saber o que mudou na lista de forma eficiente
class WorkoutDiffCallback : DiffUtil.ItemCallback<WorkoutSession>() {
    override fun areItemsTheSame(oldItem: WorkoutSession, newItem: WorkoutSession): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: WorkoutSession, newItem: WorkoutSession): Boolean {
        return oldItem == newItem
    }
}