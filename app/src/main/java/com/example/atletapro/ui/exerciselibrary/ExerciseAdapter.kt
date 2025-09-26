package com.example.atletapro.ui.exerciselibrary

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.atletapro.ExerciseDetailActivity
import com.example.atletapro.R
import com.example.atletapro.data.Exercise
import com.example.atletapro.databinding.ListItemExerciseBinding

class ExerciseAdapter : ListAdapter<Exercise, ExerciseAdapter.ExerciseViewHolder>(ExerciseDiffCallback()) {

    inner class ExerciseViewHolder(val binding: ListItemExerciseBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val binding = ListItemExerciseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ExerciseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        val exercise = getItem(position)
        holder.binding.apply {
            textViewExerciseTitle.text = exercise.title
            textViewExerciseInfo.text = exercise.description
            imageViewThumbnail.setImageResource(R.drawable.ic_launcher_background)
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ExerciseDetailActivity::class.java).apply {
                putExtra("EXTRA_EXERCISE", exercise)
            }
            context.startActivity(intent)
        }
    }
}

class ExerciseDiffCallback : DiffUtil.ItemCallback<Exercise>() {
    override fun areItemsTheSame(oldItem: Exercise, newItem: Exercise): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Exercise, newItem: Exercise): Boolean {
        return oldItem == newItem
    }
}