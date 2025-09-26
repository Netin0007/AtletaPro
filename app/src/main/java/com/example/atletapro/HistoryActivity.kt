package com.example.atletapro

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.atletapro.databinding.ActivityHistoryBinding
import com.example.atletapro.ui.history.HistoryViewModel
import com.example.atletapro.ui.history.HistoryViewModelFactory
import com.example.atletapro.ui.history.WorkoutHistoryAdapter
import kotlinx.coroutines.launch

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private val viewModel: HistoryViewModel by viewModels {
        HistoryViewModelFactory((application as App).database.athleteDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // configura o adapter da lista
        val adapter = WorkoutHistoryAdapter()
        binding.recyclerViewHistory.adapter = adapter

        // Observa a lista de treinos que vem do ViewModel
        lifecycleScope.launch {
            viewModel.allWorkouts.collect { workoutList ->
                // Quando a lista de treinos muda, o adapter é atualizado
                adapter.submitList(workoutList)
            }
        }
    }
}