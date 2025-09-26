package com.example.atletapro.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.atletapro.data.AthleteDao

class HistoryViewModel(dao: AthleteDao) : ViewModel() {
    // O ViewModel garante que os dados sejam observados corretamente.
    val allWorkouts = dao.getAllWorkouts()
}

class HistoryViewModelFactory(private val dao: AthleteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HistoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HistoryViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}