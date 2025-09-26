package com.example.atletapro

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.atletapro.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // 1. Carrega as animações
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val slideInBottom = AnimationUtils.loadAnimation(this, R.anim.slide_in_bottom)

        // 2. Aplica as animações aos elementos da tela
        binding.textViewTitle.startAnimation(fadeIn)
        binding.textViewSubtitle.startAnimation(fadeIn)

        binding.buttonRegister.startAnimation(slideInBottom)
        binding.buttonLogin.startAnimation(slideInBottom)


        binding.buttonRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        binding.buttonLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}