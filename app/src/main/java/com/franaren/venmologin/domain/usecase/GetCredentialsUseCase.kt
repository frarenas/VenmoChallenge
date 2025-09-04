package com.franaren.venmologin.domain.usecase

import com.franaren.venmologin.data.repository.LoginRepository
import com.franaren.venmologin.domain.model.Credential
import javax.inject.Inject

class GetCredentialsUseCase @Inject constructor(
    val repository: LoginRepository
) {
    suspend operator fun invoke(): Credential {
        return repository.getCredentials()
    }
}
