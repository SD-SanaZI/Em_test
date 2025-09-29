package com.sanazi.em_test.presentation.di

import android.content.Context
import com.sanazi.data.di.DataModule
import com.sanazi.em_test.presentation.bar.ListFragment
import dagger.BindsInstance
import dagger.Component


@Component(modules = [DataModule::class])
interface ApplicationComponent{
    fun inject(listFragment: ListFragment)

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): ApplicationComponent
    }
}