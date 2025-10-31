package com.example.lab_week_08

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class FirstWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    // This is the code that will be executed when the worker is started.
    override fun doWork(): Result {
        // Retrieve the input data using the key
        val id = inputData.getString(INPUT_DATA_ID)

        // Simulate some work being done
        Thread.sleep(2000) // Sleep for 2 seconds
        Log.d("FirstWorker", "First process with id $id is complete.")

        // Indicate that the work finished successfully
        return Result.success()
    }

    // A companion object to hold constants for the class.
    companion object {
        const val INPUT_DATA_ID = "INPUT_DATA_ID"
    }
}