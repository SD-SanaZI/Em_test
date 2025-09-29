package com.sanazi.domain.model

sealed interface Response{
    data object Success : Response
    class Error(val massage: String? = null): Response
}