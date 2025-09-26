package com.example.atletapro.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AthleteDao {

    // --- Comandos do Perfil ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: AthleteProfile)

    @Query("SELECT * FROM athlete_profile LIMIT 1")
    suspend fun getProfile(): AthleteProfile?

    @Query("SELECT * FROM athlete_profile LIMIT 1")
    fun getProfileAsLiveData(): LiveData<AthleteProfile?>

    // --- Comandos dos Treinos ---
    @Insert
    suspend fun insertWorkout(session: WorkoutSession)

    @Query("SELECT * FROM workout_sessions ORDER BY dateTimestamp DESC")
    fun getAllWorkouts(): Flow<List<WorkoutSession>>

    @Query("SELECT * FROM workout_sessions ORDER BY dateTimestamp DESC LIMIT 1")
    suspend fun getLatestWorkout(): WorkoutSession?

    // --- Comandos dos Exercícios ---
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllExercises(exercises: List<Exercise>)

    @Query("SELECT * FROM exercises ORDER BY title ASC")
    fun getAllExercises(): Flow<List<Exercise>>

    @Query("SELECT * FROM exercises WHERE UPPER(TRIM(category)) = UPPER(TRIM(:category))")
    fun getExercisesByCategory(category: String): Flow<List<Exercise>>

    // --- NOVAS FUNÇÕES PARA O LOGOUT ---
    @Query("DELETE FROM athlete_profile")
    suspend fun clearProfile()

    @Query("DELETE FROM workout_sessions")
    suspend fun clearWorkouts()
}