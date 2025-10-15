package com.example.recloopmart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recloopmart.data.LoginRequest
import com.example.recloopmart.data.LoginResult
import com.example.recloopmart.data.LoginValidation
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * ViewModel cho màn hình đăng nhập
 * Quản lý logic nghiệp vụ và state của UI theo mô hình MVVM
 */
class LoginViewModel : ViewModel() {

    // LiveData cho kết quả đăng nhập - UI sẽ observe
    private val _loginResult = MutableLiveData<LoginResult>(LoginResult.Idle)
    val loginResult: LiveData<LoginResult> = _loginResult

    // LiveData cho validation errors
    private val _validationState = MutableLiveData<LoginValidation>()
    val validationState: LiveData<LoginValidation> = _validationState

    /**
     * Validate input fields
     */
    fun validateInput(email: String, password: String): Boolean {
        var emailError: String? = null
        var passwordError: String? = null

        if (email.isBlank()) {
            emailError = "Vui lòng nhập email hoặc tên đăng nhập"
        }

        if (password.isBlank()) {
            passwordError = "Vui lòng nhập mật khẩu"
        } else if (password.length < 6) {
            passwordError = "Mật khẩu phải có ít nhất 6 ký tự"
        }

        val validation = LoginValidation(emailError, passwordError)
        _validationState.value = validation

        return validation.isValid()
    }

    /**
     * Xử lý đăng nhập
     * Sử dụng coroutine để mô phỏng async operation
     */
    fun login(email: String, password: String) {
        // Validate trước khi đăng nhập
        if (!validateInput(email, password)) {
            return
        }

        // Bắt đầu quá trình đăng nhập
        _loginResult.value = LoginResult.Loading

        viewModelScope.launch {
            try {
                // Mô phỏng API call - trong thực tế sẽ gọi repository
                delay(2000) // Simulate network delay

                // Demo logic: accept any login with password length >= 6
                // Trong thực tế, gọi API hoặc repository ở đây
                val loginRequest = LoginRequest(email, password)
                
                // Mô phỏng kiểm tra đăng nhập
                if (password.length >= 6) {
                    _loginResult.value = LoginResult.Success("Đăng nhập thành công!")
                } else {
                    _loginResult.value = LoginResult.Error("Đăng nhập thất bại. Vui lòng kiểm tra lại thông tin.")
                }

            } catch (e: Exception) {
                _loginResult.value = LoginResult.Error("Có lỗi xảy ra: ${e.message}")
            }
        }
    }

    /**
     * Reset login state về Idle
     */
    fun resetLoginState() {
        _loginResult.value = LoginResult.Idle
    }

    /**
     * Clear validation errors
     */
    fun clearValidationErrors() {
        _validationState.value = LoginValidation()
    }
}

