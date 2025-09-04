package com.franaren.venmologin.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.franaren.venmologin.domain.model.Credential
import com.franaren.venmologin.domain.usecase.GetCredentialsUseCase
import com.franaren.venmologin.domain.usecase.LoginUseCase
import com.franaren.venmologin.domain.usecase.SaveCredentialsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val saveCredentialsUseCase: SaveCredentialsUseCase,
    private val getCredentialsUseCase: GetCredentialsUseCase
) : ViewModel() {

    init {
        getCredentials()
    }

    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState

    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _rememberMe = MutableStateFlow(false)
    val rememberMe: StateFlow<Boolean> = _rememberMe

    fun login() {
        viewModelScope.launch {
            _loginState.update { it.copy(loading = true) }
            try {
                val credentials = Credential(
                    _username.value,
                    _password.value,
                    _rememberMe.value
                )
                val loginResult = loginUseCase(
                    credentials
                )
                _loginState.update { it.copy(loading = false, message = loginResult) }
                saveCredentialsUseCase(credentials)
            } catch (e: Exception) {
                _loginState.update { it.copy(loading = false, message = e.message) }
            }
        }
    }

    fun getCredentials() {
        viewModelScope.launch {
            try {
                val credentials = getCredentialsUseCase()
                _username.update { credentials.username }
                _password.update { credentials.password }
                _rememberMe.update { credentials.rememberMe }
            } catch (_: Exception) {
                _loginState.update {
                    it.copy(
                        loading = false,
                        message = "We cannot get the save credentials. Log in again."
                    )
                }
            }
        }
    }

    fun onUsernameChange(username: String) {
        _username.update { username }
    }

    fun onPasswordChange(password: String) {
        _password.update { password }
    }

    fun onRememberMeChange(rememberMeChecked: Boolean) {
        _rememberMe.update { rememberMeChecked }
    }

    fun onClearMessage() {
        _loginState.update { it.copy(message = null) }
    }
}
