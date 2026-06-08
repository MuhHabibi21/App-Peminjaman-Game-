package com.rentopia.app

import android.app.Application
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.rentopia.app.data.SessionManager
import com.rentopia.app.data.local.AppDatabase
import com.rentopia.app.data.repository.AppRepository
import com.rentopia.app.worker.ExpiredRentalWorker
import java.util.concurrent.TimeUnit

class RentopiaApp : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }
    val sessionManager by lazy { SessionManager(this) }
    val repository by lazy { AppRepository(database.appDao(), sessionManager) }

    override fun onCreate() {
        super.onCreate()
        setupWorker()
    }

    private fun setupWorker() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
            .build()

        val workRequest = PeriodicWorkRequestBuilder<ExpiredRentalWorker>(
            15, TimeUnit.MINUTES
        )
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "ExpiredRentalCheck",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}
