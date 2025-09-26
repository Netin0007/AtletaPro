package com.example.atletapro.ui.logactivity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.atletapro.data.AthleteDao
import com.example.atletapro.data.WorkoutSession
import kotlinx.coroutines.launch

class LogActivityViewModel(private val dao: AthleteDao) : ViewModel() {

    fun saveWorkout(activityType: String, durationInMinutes: Int, intensity: Int) {
        //garante que a operação de escrita no banco não trave a tela.
        viewModelScope.launch {
            val newSession = WorkoutSession(
                dateTimestamp = System.currentTimeMillis(), // Pega a data e hora atual
                activityType = activityType,
                durationInMinutes = durationInMinutes,
                intensity = intensity
            )
            dao.insertWorkout(newSession)
        }
    }
}

class LogActivityViewModelFactory(private val dao: AthleteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LogActivityViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LogActivityViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}