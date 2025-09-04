package com.franaren.venmologin.domain.usecase

import com.franaren.venmologin.data.repository.LoginRepository
import com.franaren.venmologin.domain.model.Credential
import javax.inject.Inject

class SaveCredentialsUseCase @Inject constructor(
    val repository: LoginRepository
) {
    suspend operator fun invoke(credential: Credential) {
        try {
            if (credential.rememberMe) {
                repository.saveCredentials(credential)
            } else {
                repository.cleanCredentials()
            }
        } catch (_: Exception) {}
    }
}
