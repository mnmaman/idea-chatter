package com.mnmaman.ideachatter.screen.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mnmaman.ideachatter.R
import com.mnmaman.ideachatter.screen.MainAppScreen

var currentScreen by mutableStateOf("Signup")

@Composable
fun SignupPage() {
    var phoneNumber by remember {
        mutableStateOf("")
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = phoneNumber,
                onValueChange = {
                    phoneNumber = it
                },
                placeholder = { Text("Enter the phone number") },
                singleLine = true
            )

            Button(
                onClick = { currentScreen = "Main" },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.app_secondary_color)
                )
            ) {
                Text("Continue")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignupScreen() {
    when (currentScreen) {
        "Signup" -> SignupPage()
        "Main" -> MainAppScreen()
    }
}