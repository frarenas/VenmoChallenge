package com.franaren.venmologin.domain.usecase

import com.franaren.venmologin.data.repository.LoginRepository
import com.franaren.venmologin.domain.model.Credential
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.resetMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import kotlin.test.Test
import kotlin.test.assertFailsWith

class ValidatePasswordInputUseCaseTest {
    private lateinit var loginUseCase: LoginUseCase

    @MockK
    private lateinit var loginRepository: LoginRepository

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        loginUseCase = LoginUseCase(loginRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        unmockkAll()
    }

    @Test
    fun `login without username returns error`() = runBlocking {
        // Given
        val username = ""
        val password = "12345678"
        val credential = Credential(username, password, false)
        val error = "Username is mandatory."

        // When
        val exception = assertFailsWith<Exception> {
            loginUseCase(credential)
        }

        // Then
        assertEquals(error, exception.message)
    }

    @Test
    fun `login without password returns error`() = runBlocking {
        // Given
        val username = "user"
        val password = ""
        val credential = Credential(username, password, false)
        val error = "Password is mandatory."

        // When
        val exception = assertFailsWith<Exception> {
            loginUseCase(credential)
        }

        // Then
        assertEquals(error, exception.message)
    }

    @Test
    fun `login with right credentials`() = runBlocking {
        // Given
        val username = "user"
        val password = "12345678"
        val credential = Credential(username, password, false)
        val expectedResult = "Logged in"
        coEvery { loginRepository.login(credential) } returns expectedResult

        // When
        val result = loginUseCase(credential)

        // Then
        assertEquals(expectedResult, result)
    }
}
