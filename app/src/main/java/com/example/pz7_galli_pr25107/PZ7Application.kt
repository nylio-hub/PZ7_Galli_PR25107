package com.example.pz7_galli_pr25107

import android.app.Application
import com.example.pz7_galli_pr25107.data.di.AppContainer


class PZ7Application : Application() {


    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
