package com.example.atletapro.ui.onboarding // Note que o package está correto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.atletapro.data.AthleteDao
import com.example.atletapro.data.AthleteProfile
import kotlinx.coroutines.launch

class OnboardingViewModel(private val dao: AthleteDao) : ViewModel() {

    fun saveProfile(name: String, birthDate: String, heightCm: Int, weightKg: Double) {
        viewModelScope.launch {
            val profile = AthleteProfile(
                name = name,
                birthDate = birthDate,
                heightCm = heightCm,
                weightKg = weightKg
            )
            dao.upsertProfile(profile)
        }
    }
}

class OnboardingViewModelFactory(private val dao: AthleteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OnboardingViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return OnboardingViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}