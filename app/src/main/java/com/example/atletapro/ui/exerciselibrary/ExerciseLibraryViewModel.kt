package com.example.atletapro.ui.exerciselibrary

import android.util.Log
import androidx.lifecycle.*
import com.example.atletapro.data.AthleteDao
import com.example.atletapro.data.Exercise
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onEach

class ExerciseLibraryViewModel(dao: AthleteDao, filterCategory: String?) : ViewModel() {

    init {
        Log.d("AtletaProFilter", "ViewModel foi criado com o filtro: '$filterCategory'")
    }

    val exercises: Flow<List<Exercise>> = if (filterCategory.isNullOrBlank()) {
        Log.d("AtletaProFilter", "Filtro está VAZIO. Buscando todos os exercícios.")
        dao.getAllExercises()
    } else {
        Log.d("AtletaProFilter", "Filtro ATIVO: '$filterCategory'. Buscando por categoria.")
        dao.getExercisesByCategory(filterCategory)
    }.onEach { list ->
        Log.d("AtletaProFilter", "DAO retornou uma lista com ${list.size} exercícios.")
    }
}

class ExerciseLibraryViewModelFactory(
    private val dao: AthleteDao,
    private val filterCategory: String?
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExerciseLibraryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ExerciseLibraryViewModel(dao, filterCategory) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}