package com.sanazi.domain

import com.sanazi.domain.model.Response

interface InputChecker{
    fun check(email: String, password: String): Response
}