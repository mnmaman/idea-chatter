package com.mnmaman.ideachatter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.mnmaman.ideachatter.screen.auth.SignupScreen
import com.mnmaman.ideachatter.screen.splash.SplashScreen
import com.mnmaman.ideachatter.ui.theme.IdeaChatterTheme
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreen() {
    IdeaChatterTheme {
        var showSignup by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) {
            delay(3000.milliseconds)
            showSignup = true
        }

        if (showSignup) {
            SignupScreen()
        } else {
            SplashScreen()
        }
    }
}