package com.sanazi.em_test.presentation

import android.app.Application
import com.sanazi.em_test.presentation.di.ApplicationComponent
import com.sanazi.em_test.presentation.di.DaggerApplicationComponent

class MyApplication: Application() {
    lateinit var appComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerApplicationComponent.factory().create(this)
    }
}