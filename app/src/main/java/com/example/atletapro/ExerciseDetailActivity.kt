package com.example.atletapro

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.atletapro.data.Exercise
import com.example.atletapro.databinding.ActivityExerciseDetailBinding
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener

class ExerciseDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExerciseDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExerciseDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Adiciona o YouTubePlayerView ao ciclo de vida da Activity
        lifecycle.addObserver(binding.youtubePlayerView)

        val exercise = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("EXTRA_EXERCISE", Exercise::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("EXTRA_EXERCISE") as? Exercise
        }

        exercise?.let {
            binding.textViewDetailTitle.text = it.title
            binding.textViewDetailInfo.text = it.description
            binding.textViewDetailDescription.text = "Instruções detalhadas para '${it.title}' aparecerão aqui."

            // --- LÓGICA DO PLAYER DO YOUTUBE ---
            binding.youtubePlayerView.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                override fun onReady(youTubePlayer: YouTubePlayer) {
                    // Pega o ID do vídeo do objeto Exercise
                    val videoId = it.youtubeVideoId
                    // Carrega e toca o vídeo
                    youTubePlayer.loadVideo(videoId, 0f)
                }
            })
        }
    }
}