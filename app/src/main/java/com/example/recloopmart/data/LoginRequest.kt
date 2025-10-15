package com.example.recloopmart.data

/**
 * Data class đại diện cho request đăng nhập
 */
data class LoginRequest(
    val emailOrUsername: String,
    val password: String
)

