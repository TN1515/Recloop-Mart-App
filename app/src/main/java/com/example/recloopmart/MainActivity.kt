package com.example.recloopmart

import android.os.Bundle
import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.data.LoginResult
import com.example.recloopmart.databinding.ActivityMainBinding
import com.example.recloopmart.viewmodel.LoginViewModel

/**
 * MainActivity - Màn hình đăng nhập
 * Implement theo mô hình MVVM
 * - View: Activity này và layout XML
 * - ViewModel: LoginViewModel
 * - Model: LoginRequest, LoginResult, LoginValidation
 */
class MainActivity : AppCompatActivity() {

    // ViewBinding - thay thế findViewById
    private lateinit var binding: ActivityMainBinding

    // ViewModel - khởi tạo bằng viewModels() delegate
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inflate layout sử dụng ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup UI
        setupUI()
        
        // Observe ViewModel
        observeViewModel()
    }

    /**
     * Thiết lập UI và event listeners
     */
    private fun setupUI() {
        // Click listener cho nút đăng nhập
        binding.btnLogin.setOnClickListener {
            handleLogin()
        }

        // Click listener cho link đăng ký
        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Clear errors khi user bắt đầu nhập
        binding.etEmail.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                binding.tilEmail.error = null
            }
        }

        binding.etPassword.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                binding.tilPassword.error = null
            }
        }
    }

    /**
     * Observe các LiveData từ ViewModel
     */
    private fun observeViewModel() {
        // Observe login result
        viewModel.loginResult.observe(this) { result ->
            when (result) {
                is LoginResult.Loading -> {
                    showLoading(true)
                }
                is LoginResult.Success -> {
                    showLoading(false)
                    showMessage(result.message)
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                }
                is LoginResult.Error -> {
                    showLoading(false)
                    showMessage(result.message)
                }
                is LoginResult.Idle -> {
                    showLoading(false)
                }
            }
        }

        // Observe validation state
        viewModel.validationState.observe(this) { validation ->
            binding.tilEmail.error = validation.emailError
            binding.tilPassword.error = validation.passwordError
        }
    }

    /**
     * Xử lý đăng nhập
     */
    private fun handleLogin() {
        val email = binding.etEmail.text?.toString()?.trim() ?: ""
        val password = binding.etPassword.text?.toString()?.trim() ?: ""

        // ViewModel sẽ handle validation và login logic
        viewModel.login(email, password)
    }

    

    /**
     * Hiển thị/ẩn loading indicator
     */
    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.btnLogin.isEnabled = !isLoading
        binding.etEmail.isEnabled = !isLoading
        binding.etPassword.isEnabled = !isLoading
    }

    /**
     * Hiển thị thông báo
     */
    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Reset state khi destroy
        viewModel.resetLoginState()
    }
}