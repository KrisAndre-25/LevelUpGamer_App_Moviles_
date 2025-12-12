package com.example.levelupgamer_

import android.app.Application
import com.example.levelupgamer_.data.AppContainer
import com.example.levelupgamer_.data.AppDataContainer

class LevelUpApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
