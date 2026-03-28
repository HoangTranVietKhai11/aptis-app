package com.aptismaster.app

import android.app.Application
import com.aptismaster.app.data.local.AppDatabase
import com.aptismaster.app.data.local.PreferenceManager

class AptisApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val preferenceManager: PreferenceManager by lazy { PreferenceManager(this) }

    override fun onCreate() {
        super.onCreate()
        instance = this
        // Initialize things here
    }

    companion object {
        lateinit var instance: AptisApplication
            private set
    }
}
