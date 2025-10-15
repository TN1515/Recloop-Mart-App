package com.example.recloopmart.data

/**
 * Sealed class đại diện cho kết quả của quá trình đăng nhập
 */
sealed class LoginResult {
    data class Success(val message: String) : LoginResult()
    data class Error(val message: String) : LoginResult()
    object Loading : LoginResult()
    object Idle : LoginResult()
}

