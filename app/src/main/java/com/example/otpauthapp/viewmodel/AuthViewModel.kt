package com.example.otpauthapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.otpauthapp.data.OtpManager
import timber.log.Timber

class AuthViewModel : ViewModel() {

    private val otpManager = OtpManager()

    var state = AuthState()
        private set

    fun updateEmail(email: String) {
        state = state.copy(email = email, error = null)
    }

    fun updateOtp(otp: String) {
        state = state.copy(otp = otp, error = null)
    }

    fun sendOtp() {
        otpManager.generateOtp(state.email)
        Timber.d("OTP generated")
    }

    fun verifyOtp() {
        val success = otpManager.verifyOtp(state.email, state.otp)
        state = if (success) {
            state.copy(
                isLoggedIn = true,
                sessionStartTime = System.currentTimeMillis(),
                error = null
            )
        } else {
            Timber.d("OTP validation failed")
            state.copy(error = "Invalid or expired OTP")
        }
    }

    fun logout() {
        Timber.d("Logout")
        state = AuthState()
    }
}
