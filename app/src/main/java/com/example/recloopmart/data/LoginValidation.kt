package com.example.recloopmart.data

/**
 * Data class chứa kết quả validation của form đăng nhập
 */
data class LoginValidation(
    val emailError: String? = null,
    val passwordError: String? = null
) {
    fun isValid(): Boolean = emailError == null && passwordError == null
}

