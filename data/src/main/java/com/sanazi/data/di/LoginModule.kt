package com.sanazi.data.di

import com.sanazi.data.inputChecker.InputCheckerImpl
import com.sanazi.domain.InputChecker
import dagger.Module
import dagger.Provides

@Module
class LoginModule {
    @Provides
    fun provideInputChecker(): InputChecker = InputCheckerImpl()
}