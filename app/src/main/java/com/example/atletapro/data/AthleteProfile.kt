package com.example.atletapro.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "athlete_profile")
data class AthleteProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 1,
    val name: String,
    val birthDate: String,
    val heightCm: Int,
    val weightKg: Double
)