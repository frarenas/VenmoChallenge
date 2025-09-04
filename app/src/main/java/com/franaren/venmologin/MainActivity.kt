package com.franaren.venmologin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.franaren.venmologin.presentation.login.LoginScreen
import com.franaren.venmologin.ui.theme.VenmoLoginTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VenmoLoginTheme {
                LoginScreen()
            }
        }
    }
}
