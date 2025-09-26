package com.example.atletapro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

//a classe é uma tabela no banco de dados.
@Entity(tableName = "workout_sessions")
data class WorkoutSession(
    // Chave primária que se auto-incrementa a cada novo treino salvo.
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // data como um número Long (timestamp) para facilitar a ordenação.
    val dateTimestamp: Long,

    // As informações que o usuário insere na tela de LogActivity
    val activityType: String,
    val durationInMinutes: Int,
    val intensity: Int // Nível de esforço de 1 a 10
)