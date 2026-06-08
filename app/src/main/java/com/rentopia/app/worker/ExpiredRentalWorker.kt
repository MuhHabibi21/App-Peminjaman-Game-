package com.rentopia.app.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.rentopia.app.RentopiaApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ExpiredRentalWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val repository = (applicationContext as RentopiaApp).repository
            repository.checkExpiredRentals()
            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}
