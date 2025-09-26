package com.example.atletapro

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.atletapro.databinding.ActivityProfileBinding
import com.example.atletapro.ui.profile.ProfileViewModel
import com.example.atletapro.ui.profile.ProfileViewModelFactory

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private val viewModel: ProfileViewModel by viewModels {
        ProfileViewModelFactory((application as App).database.athleteDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.profile.observe(this) { athleteProfile ->
            athleteProfile?.let {
                binding.textViewProfileName.text = it.name
                binding.textViewProfileAge.text = "${it.birthDate} anos"
                binding.textViewProfileMetrics.text = "${it.heightCm} cm / ${it.weightKg} kg"
            }
        }

        binding.buttonLogout.setOnClickListener {
            // CHAMA A FUNÇÃO DE LIMPEZA NO VIEWMODEL
            viewModel.logout()

            // Navega de volta para a tela de boas-vindas
            val intent = Intent(this, WelcomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

    }
}