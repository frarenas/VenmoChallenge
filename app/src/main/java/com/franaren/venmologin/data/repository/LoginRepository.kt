package com.franaren.venmologin.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.franaren.venmologin.domain.model.Credential
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LoginRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {

    suspend fun login(credential: Credential): String {
        delay(2000)
        return "Logged in"
    }

    suspend fun saveCredentials(credential: Credential) {
        dataStore.edit { preferences ->
            preferences[USERNAME] = credential.username
            preferences[PASSWORD] = credential.password
        }
    }

    suspend fun cleanCredentials() {
        dataStore.edit { preferences ->
            preferences.remove(USERNAME)
            preferences.remove(PASSWORD)
        }
    }

    suspend fun getCredentials(): Credential {
        val username =
            dataStore.data.map { preferences -> preferences[USERNAME] }.firstOrNull() ?: ""
        val password =
            dataStore.data.map { preferences -> preferences[PASSWORD] }.firstOrNull() ?: ""
        return Credential(username, password, true)
    }

    private companion object {
        val USERNAME = stringPreferencesKey("username")
        val PASSWORD = stringPreferencesKey("password")
    }
}
