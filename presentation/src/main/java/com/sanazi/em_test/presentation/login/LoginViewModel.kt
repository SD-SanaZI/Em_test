package com.sanazi.em_test.presentation.login

import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.sanazi.em_test.R
import com.sanazi.domain.InputChecker
import com.sanazi.domain.model.Response
import com.sanazi.em_test.presentation.di.DaggerLoginComponent
import javax.inject.Inject

class LoginViewModel : ViewModel() {
    @Inject lateinit var inputChecker: InputChecker

    fun login(view: View, navController: NavController) {
        DaggerLoginComponent.create().inject(this)
        val response = inputChecker.check(
            view.findViewById<EditText>(R.id.emailInput).text.toString(),
            view.findViewById<EditText>(R.id.passInput).text.toString(),
        )
        when (response) {
            is Response.Error -> Toast.makeText(
                view.context,
                response.massage,
                Toast.LENGTH_SHORT
            ).show()

            Response.Success -> {
                navController.popBackStack()
                navController.navigate(R.id.barFragment)
            }
        }
    }
}