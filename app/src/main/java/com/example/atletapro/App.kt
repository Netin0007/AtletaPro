package com.example.atletapro

import android.app.Application
import com.example.atletapro.data.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class App : Application() {
    // Cria um escopo
    private val applicationScope = CoroutineScope(SupervisorJob())

    // Usa 'lazy' para que o banco de dados só seja criado quando for acessado pela primeira vez
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this, applicationScope) }
}