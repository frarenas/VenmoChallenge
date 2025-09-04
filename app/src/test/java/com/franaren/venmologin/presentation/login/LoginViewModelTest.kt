package com.franaren.venmologin.presentation.login

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.franaren.venmologin.domain.model.Credential
import com.franaren.venmologin.domain.usecase.GetCredentialsUseCase
import com.franaren.venmologin.domain.usecase.LoginUseCase
import com.franaren.venmologin.domain.usecase.SaveCredentialsUseCase
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test


class LoginViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher(TestCoroutineScheduler())

    @MockK
    private lateinit var loginUseCase: LoginUseCase

    @MockK
    private lateinit var saveCredentialsUseCase: SaveCredentialsUseCase

    @MockK
    private lateinit var getCredentialsUseCase: GetCredentialsUseCase

    lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        MockKAnnotations.init(this)
        viewModel = LoginViewModel(loginUseCase, saveCredentialsUseCase, getCredentialsUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        unmockkAll()
    }

    @Test
    fun `login with right credentials`() = runTest(testDispatcher) {
        // Given
        val username = "user"
        val password = "12345678"
        val rememberMe = false
        val credentials = Credential(username, password, rememberMe)
        viewModel.onUsernameChange(username)
        viewModel.onPasswordChange(password)
        viewModel.onRememberMeChange(rememberMe)
        val state = LoginState(message = "Logged in")
        coEvery { loginUseCase(credentials) } returns "Logged in"
        coEvery { saveCredentialsUseCase(credentials) } returns Unit

        // When
        viewModel.login()
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertEquals(state, viewModel.loginState.value)
    }
}
