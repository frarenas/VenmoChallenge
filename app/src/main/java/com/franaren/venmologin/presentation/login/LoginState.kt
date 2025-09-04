package com.franaren.venmologin.presentation.login

data class LoginState(
    val loading: Boolean = false,
    val message: String? = null
)
