package com.sanazi.data.inputChecker

import android.util.Patterns
import com.sanazi.domain.InputChecker
import com.sanazi.domain.model.Response
import javax.inject.Inject

class InputCheckerImpl @Inject constructor(): InputChecker {
    override fun check(email: String, password: String): Response {
        return if(Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            if (password.isNotEmpty()) Response.Success
            else Response.Error("Wrong password")
        } else Response.Error("Wrong email")
    }
}