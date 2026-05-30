package com.sv.amphibians

import android.app.Application
import com.sv.amphibians.data.AppContainer
import com.sv.amphibians.data.DefaultAppContainer

class AmphibiansApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}