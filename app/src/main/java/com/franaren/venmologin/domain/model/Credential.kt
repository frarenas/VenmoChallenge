package com.franaren.venmologin.domain.model

data class Credential(
    val username: String,
    val password: String,
    val rememberMe: Boolean
)
