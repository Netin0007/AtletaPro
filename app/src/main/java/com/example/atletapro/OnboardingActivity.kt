package com.example.atletapro

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.atletapro.databinding.ActivityOnboardingBinding
import com.example.atletapro.ui.onboarding.OnboardingViewModel
import com.example.atletapro.ui.onboarding.OnboardingViewModelFactory

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    private val viewModel: OnboardingViewModel by viewModels {
        OnboardingViewModelFactory(
            (application as App).database.athleteDao()
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide() // Garante que a barra de título não apareça
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSave.setOnClickListener {
            val name = binding.editTextName.text.toString()
            val birthDate = binding.editTextBirthDate.text.toString()
            val height = binding.editTextHeight.text.toString().toIntOrNull() ?: 0
            val weight = binding.editTextWeight.text.toString().toDoubleOrNull() ?: 0.0

            viewModel.saveProfile(name, birthDate, height, weight)

            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}