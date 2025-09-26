package com.example.atletapro.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.atletapro.data.AthleteDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class HomeViewModel(private val dao: AthleteDao) : ViewModel() {

    private val _userName = MutableStateFlow("Atleta")
    val userName = _userName.asStateFlow()

    private val _recoveryStatus = MutableStateFlow("100%")
    val recoveryStatus = _recoveryStatus.asStateFlow()

    private val _suggestionText = MutableStateFlow("Carregando sugestão...")
    val suggestionText = _suggestionText.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val profile = dao.getProfile()
            profile?.let { _userName.value = it.name }

            val latestWorkout = dao.getLatestWorkout()
            if (latestWorkout == null) {
                _recoveryStatus.value = "100%"
                _suggestionText.value = "Você está totalmente recuperado! É um ótimo dia para começar a registrar seus treinos."
            } else {
                val hoursSinceWorkout = TimeUnit.MILLISECONDS.toHours(
                    System.currentTimeMillis() - latestWorkout.dateTimestamp
                )
                val intensity = latestWorkout.intensity

                // 1. O ponto de partida da recuperação agora é mais severo.
                // O máximo que você pode estar recuperado logo após um treino é 70% (se a intensidade for 1).
                // Um treino de intensidade 10 te deixa com apenas 10% de recuperação.
                val baseRecovery = 70 - (intensity * 6)

                // 2. A recuperação aumenta com o tempo que passa.
                var recoveryPercent = baseRecovery + (hoursSinceWorkout * 3)

                // 3. Garante que o valor nunca seja negativo ou passe de 100%.
                if (recoveryPercent < 0) recoveryPercent = 0
                if (recoveryPercent > 100) recoveryPercent = 100

                _recoveryStatus.value = "${recoveryPercent.toInt()}%"

                // A lógica de sugestão continua a mesma, mas agora com dados mais realistas
                _suggestionText.value = when {
                    recoveryPercent >= 90 -> "Sua recuperação está ótima! É um excelente dia para um treino de alta intensidade e buscar novos recordes."
                    recoveryPercent in 60..89 -> "Você está bem recuperado. Um treino moderado ou focado em técnica seria ideal para hoje."
                    recoveryPercent in 40..59 -> "Seu corpo ainda está se recuperando. Considere um treino leve ou uma sessão de recuperação ativa."
                    else -> "Seu corpo precisa de descanso. O ideal hoje é focar em alongamentos leves e hidratação. A recuperação é parte do treino!"
                }
            }
        }
    }
}

class HomeViewModelFactory(private val dao: AthleteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}