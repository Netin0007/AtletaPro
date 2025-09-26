package com.example.atletapro

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.atletapro.databinding.ActivityLogBinding
import com.example.atletapro.ui.logactivity.LogActivityViewModel
import com.example.atletapro.ui.logactivity.LogActivityViewModelFactory

class LogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLogBinding

    // Inicia o nosso novo ViewModel
    private val viewModel: LogActivityViewModel by viewModels {
        LogActivityViewModelFactory(
            (application as App).database.athleteDao()
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSaveActivity.setOnClickListener {
            // 1. Coleta os dados que o usuário inseriu na tela
            val activityType = binding.editTextActivityType.text.toString()
            val duration = binding.editTextDuration.text.toString().toIntOrNull() ?: 0
            val intensity = binding.seekBarIntensity.progress

            // 2. Validação simples para não salvar treinos em branco
            if (activityType.isBlank() || duration <= 0) {
                Toast.makeText(this, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Usa o ViewModel para salvar o treino no banco de dados
            viewModel.saveWorkout(activityType, duration, intensity)

            val intent = Intent(this, RecoveryProtocolActivity::class.java).apply {
                putExtra("EXTRA_ACTIVITY_TYPE", activityType)
                putExtra("EXTRA_DURATION", duration)
            }
            startActivity(intent)
            finish()
        }
    }
}