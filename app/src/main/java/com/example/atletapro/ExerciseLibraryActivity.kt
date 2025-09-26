package com.example.atletapro

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.atletapro.databinding.ActivityExerciseLibraryBinding
import com.example.atletapro.ui.exerciselibrary.ExerciseAdapter
import com.example.atletapro.ui.exerciselibrary.ExerciseLibraryViewModel
import com.example.atletapro.ui.exerciselibrary.ExerciseLibraryViewModelFactory
import kotlinx.coroutines.launch

class ExerciseLibraryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExerciseLibraryBinding
    private val filterCategory: String? by lazy {
        intent.getStringExtra("EXTRA_FILTER_CATEGORY")
    }

    private val viewModel: ExerciseLibraryViewModel by viewModels {
        ExerciseLibraryViewModelFactory(
            (application as App).database.athleteDao(),
            filterCategory
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExerciseLibraryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.title = if (filterCategory.isNullOrBlank()) {
            "Biblioteca de Exercícios"
        } else {
            "Recuperação para $filterCategory"
        }

        val adapter = ExerciseAdapter()
        binding.recyclerViewExercises.adapter = adapter

        // Observa a lista de exercícios vinda do ViewModel
        lifecycleScope.launch {
            viewModel.exercises.collect { exerciseList ->
                // cuida de atualizar a lista de forma eficiente.
                adapter.submitList(exerciseList)
            }
        }
    }
}