package com.example.otpauthapp.data

import timber.log.Timber

data class OtpData(
    val otp: String,
    val timestamp: Long,
    var attempts: Int
)

class OtpManager {

    private val otpStore = mutableMapOf<String, OtpData>()
    private val expiryTime = 60_000L
    private val maxAttempts = 3

    fun generateOtp(email: String): String {
        val otp = (100000..999999).random().toString()
        otpStore[email] = OtpData(
            otp = otp,
            timestamp = System.currentTimeMillis(),
            attempts = 0
        )
        Timber.d("OTP generated for $email")
        return otp
    }

    fun verifyOtp(email: String, enteredOtp: String): Boolean {
        val data = otpStore[email] ?: return false

        if (System.currentTimeMillis() - data.timestamp > expiryTime) {
            Timber.d("OTP expired for $email")
            otpStore.remove(email)
            return false
        }

        if (data.attempts >= maxAttempts) {
            Timber.d("OTP attempts exceeded for $email")
            otpStore.remove(email)
            return false
        }

        data.attempts++

        return if (data.otp == enteredOtp) {
            Timber.d("OTP validation success for $email")
            otpStore.remove(email)
            true
        } else {
            Timber.d("OTP validation failure for $email")
            false
        }
    }
}
