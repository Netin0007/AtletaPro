package com.example.atletapro.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.atletapro.data.AthleteDao
import com.example.atletapro.data.AthleteProfile
import kotlinx.coroutines.runBlocking

class ProfileViewModel(private val dao: AthleteDao) : ViewModel() {
    val profile: LiveData<AthleteProfile?> = dao.getProfileAsLiveData()

    fun logout() {
        runBlocking {
            dao.clearProfile()
            dao.clearWorkouts()
        }
    }
}

class ProfileViewModelFactory(private val dao: AthleteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProfileViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}