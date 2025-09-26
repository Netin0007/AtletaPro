package com.example.atletapro

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.atletapro.databinding.ActivityRecoveryProtocolBinding

class RecoveryProtocolActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRecoveryProtocolBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecoveryProtocolBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Recebe os dados que a LogActivity enviou
        val activityType = intent.getStringExtra("EXTRA_ACTIVITY_TYPE") ?: "Seu Treino"
        val duration = intent.getIntExtra("EXTRA_DURATION", 0)

        // 2. personalizar a tela
        binding.textViewSubtitle.text = "Baseado no seu treino de $activityType ($duration min)"

        // 3. Lógica simples para mudar o protocolo (primeiro passo de "IA")
        when {
            activityType.contains("corrida", ignoreCase = true) || activityType.contains("futebol", ignoreCase = true) -> {
                binding.checkboxStretch.text = "Realizar Alongamentos para Pernas"
                // Futuramente, podemos adicionar mais itens de checklist aqui
            }
            activityType.contains("musculação", ignoreCase = true) || activityType.contains("handebol", ignoreCase = true) -> {
                binding.checkboxStretch.text = "Realizar Alongamentos para Tronco e Braços"
            }
            else -> {
                binding.checkboxStretch.text = "Realizar Alongamentos Gerais para o Corpo Todo"
            }
        }

        binding.buttonFinishRecovery.setOnClickListener {
            // Ao concluir, o usuário volta para a tela principal (Home)
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        binding.buttonViewStretchingVideos.setOnClickListener {
            // Ação para abrir a biblioteca de exercícios, agora enviando o filtro
            val intent = Intent(this, ExerciseLibraryActivity::class.java).apply {
                putExtra("EXTRA_FILTER_CATEGORY", activityType)
            }
            startActivity(intent)
        }
    }
}