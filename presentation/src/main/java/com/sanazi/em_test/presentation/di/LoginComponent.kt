package com.sanazi.em_test.presentation.di

import com.sanazi.data.di.LoginModule
import com.sanazi.em_test.presentation.login.LoginViewModel
import dagger.Component

@Component(modules = [LoginModule::class])
interface LoginComponent{
    fun inject(loginViewModel: LoginViewModel)
}