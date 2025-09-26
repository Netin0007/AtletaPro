package com.example.atletapro

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.atletapro.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonConfirmRegister.setOnClickListener {
            // leva para a próxima etapa do cadastro,
            // a tela de Onboarding (perfil detalhado).
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
        }
    }
}