package com.franaren.venmologin.domain.usecase

import com.franaren.venmologin.data.repository.LoginRepository
import com.franaren.venmologin.domain.model.Credential
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    val repository: LoginRepository
) {
    suspend operator fun invoke(credential: Credential): String {
        if (credential.username.isEmpty()) {
            throw Exception("Username is mandatory.")
        }
        if (credential.password.isEmpty()) {
            throw Exception("Password is mandatory.")
        }
        return repository.login(credential)
    }
}
