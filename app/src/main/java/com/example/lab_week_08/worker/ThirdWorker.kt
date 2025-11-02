package com.example.lab_week_08

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class ThirdWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        // Ambil data input menggunakan key
        val id = inputData.getString(INPUT_DATA_ID)

        // Simulasikan pekerjaan yang sedang dilakukan
        Thread.sleep(2000) // Tunda selama 2 detik
        Log.d("ThirdWorker", "Third process with id $id is complete.")

        // Tandai bahwa pekerjaan selesai dengan sukses
        return Result.success()
    }

    // Companion object untuk menyimpan konstanta
    companion object {
        const val INPUT_DATA_ID = "INPUT_DATA_ID"
    }
}
