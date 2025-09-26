package com.example.atletapro.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [AthleteProfile::class, WorkoutSession::class, Exercise::class], version = 4, exportSchema = false) // Versão aumentada para 4
abstract class AppDatabase : RoomDatabase() {

    abstract fun athleteDao(): AthleteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "atleta_pro_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback(private val scope: CoroutineScope) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch {
                    prepopulateExercises(database.athleteDao())
                }
            }
        }

        suspend fun prepopulateExercises(dao: AthleteDao) {
            val exercises = listOf(
                // Futebol
                Exercise(id = 1, title = "Aquecimento Essencial Pré-Futebol", description = "Prepare sua musculatura para o jogo • 7 min", category = "Futebol", youtubeVideoId = "48gKFkB_afM"),
                Exercise(id = 2, title = "7 Alongamentos Pós-Futebol", description = "Foque na recuperação das pernas e glúteos • 10 min", category = "Futebol", youtubeVideoId = "chQww-_ZqG4"),

                // Futsal
                Exercise(id = 3, title = "Mobilidade para Jogadores de Futsal", description = "Ganhe agilidade e previna lesões • 8 min", category = "Futsal", youtubeVideoId = "f7880b_45E4"),
                Exercise(id = 4, title = "Alongamento Pós-Jogo de Futsal", description = "Relaxe a musculatura da quadra • 12 min", category = "Futsal", youtubeVideoId = "L8_p4G3GzX8"),

                // Vôlei
                Exercise(id = 5, title = "Sessão de Alongamento Completo Pós-Vôlei", description = "Relaxe o corpo todo após o jogo • 9 min", category = "Vôlei", youtubeVideoId = "xt1-T0-OnQ4"),
                Exercise(id = 6, title = "Prevenção de Lesões: Ombros e Braços", description = "Exercícios para a musculatura superior • 11 min", category = "Vôlei", youtubeVideoId = "T6HWDkxedFQ"),

                // Handebol
                Exercise(id = 7, title = "Alongamentos para Braços e Ombros", description = "Foco na musculatura de arremesso • 2 min", category = "Handebol", youtubeVideoId = "EIcKsApoUYY"),
                Exercise(id = 8, title = "Fortalecimento para Prevenção de Lesões", description = "Exercícios para joelhos e core • 10 min", category = "Handebol", youtubeVideoId = "J1cWltKkUVk"),

                // Crossfit
                Exercise(id = 9, title = "Mobilidade para o Corpo Todo (Recovery Day)", description = "Ideal para dias de descanso ou pós-WOD • 6 min", category = "Crossfit", youtubeVideoId = "aITLq0FxjmA"),
                Exercise(id = 10, title = "Mobilidade Articular para LPO", description = "Prepare quadril e tornozelos • 15 min", category = "Crossfit", youtubeVideoId = "j69MHiC8efM"),

                // Beach Tennis
                Exercise(id = 11, title = "4 Exercícios de Mobilidade para Ombro", description = "Previna dores e melhore seu smash • 6 min", category = "Beach Tennis", youtubeVideoId = "AdBdstaMAJw"),
                Exercise(id = 12, title = "Aquecimento Rápido Pré-Jogo", description = "Ative seu corpo para a partida • 2 min", category = "Beach Tennis", youtubeVideoId = "cBwQk0FI8nc")
            )
            dao.insertAllExercises(exercises)
        }
    }
}