package com.example.atletapro

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.atletapro.databinding.ActivityHomeBinding
import com.example.atletapro.ui.home.HomeViewModel
import com.example.atletapro.ui.home.HomeViewModelFactory
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    // --- INICIALIZAÇÃO ---
    private lateinit var binding: ActivityHomeBinding

    // Inicia o HomeViewModel, o "cérebro" desta tela.
    private val viewModel: HomeViewModel by viewModels {
        HomeViewModelFactory(
            (application as App).database.athleteDao()
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // Observa o nome do usuário para a saudação
        lifecycleScope.launch {
            viewModel.userName.collect { name ->
                binding.textViewGreeting.text = "Olá, $name!"
            }
        }

        // Observa o status de recuperação
        lifecycleScope.launch {
            viewModel.recoveryStatus.collect { status ->
                binding.textViewRecoveryValue.text = status
            }
        }

        // Observa a sugestão do dia
        lifecycleScope.launch {
            viewModel.suggestionText.collect { suggestion ->
                binding.textViewSuggestionText.text = suggestion
            }
        }



        // Configura o clique no botão do menu da barra de ferramentas (Toolbar)
        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_profile -> {
                    // Abre a tela de Perfil
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    true // Indica que o clique foi tratado
                }
                else -> false
            }
        }

        // Botão principal para registrar uma nova atividade
        binding.buttonLogActivity.setOnClickListener {
            val intent = Intent(this, LogActivity::class.java)
            startActivity(intent)
        }

        // Botão de acesso rápido para a Biblioteca de Exercícios
        binding.buttonExerciseLibrary.setOnClickListener {
            val intent = Intent(this, ExerciseLibraryActivity::class.java)
            startActivity(intent)
        }

        // Botão de acesso rápido para o Histórico de Atividades
        binding.buttonHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }
    }
}