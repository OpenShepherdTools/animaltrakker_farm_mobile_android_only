package com.weyr_associates.animaltrakkerfarmmobile

import android.app.Application
import android.util.Log
import com.weyr_associates.animaltrakkerfarmmobile.model.SavedEvaluation
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.EvaluationRepositoryImpl
import kotlinx.coroutines.runBlocking

class AnimalTrakkerApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        if (!AppDirectories.ensureAppDirectoriesExist(this)) {
            Log.w(TAG, "Failed to ensure the existence of the application directory structure.")
        }
        val savedEvaluation = runBlocking {
            EvaluationRepositoryImpl(DatabaseHandler.create(this@AnimalTrakkerApplication))
                .querySavedEvaluationById(SavedEvaluation.ID_OPTIMAL_AG_RAM_TEST)
        }
        somethingToDoWith(savedEvaluation)
    }

    private fun somethingToDoWith(evaluation: SavedEvaluation?) {
        println(evaluation?.name ?: "DOH!")
    }

    companion object {
        private val TAG = AnimalTrakkerApplication::class.java.simpleName
    }
}
