package com.myshift.app

import android.app.Application
import timber.log.Timber

class MyShiftApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize Timber for logging
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        
        Timber.i("MyShift Application started")
    }
}
