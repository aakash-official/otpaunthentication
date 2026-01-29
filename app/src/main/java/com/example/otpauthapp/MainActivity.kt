package com.example.otpauthapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.otpauthapp.ui.theme.OtpAuthAppTheme
import com.example.otpauthapp.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OtpAuthAppTheme {
                val viewModel: AuthViewModel = viewModel()
                val state = viewModel.state

                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    if (!state.isLoggedIn) {
                        LoginScreen(
                            modifier = Modifier.padding(padding),
                            viewModel = viewModel
                        )
                    } else {
                        SessionScreen(
                            modifier = Modifier.padding(padding),
                            viewModel = viewModel
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel
) {
    val state = viewModel.state

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = state.email,
            onValueChange = viewModel::updateEmail,
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = viewModel::sendOtp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Send OTP")
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = state.otp,
            onValueChange = viewModel::updateOtp,
            label = { Text("OTP") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = viewModel::verifyOtp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Verify OTP")
        }

        state.error?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(it, color = Color.Red)
        }
    }
}

@Composable
fun SessionScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel
) {
    val startTime = viewModel.state.sessionStartTime ?: return
    var elapsedSeconds by remember { mutableStateOf(0L) }

    LaunchedEffect(startTime) {
        while (true) {
            elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000
            delay(1000)
        }
    }

    val minutes = elapsedSeconds / 60
    val seconds = elapsedSeconds % 60

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Session Duration: %02d:%02d".format(minutes, seconds))

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = viewModel::logout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}
