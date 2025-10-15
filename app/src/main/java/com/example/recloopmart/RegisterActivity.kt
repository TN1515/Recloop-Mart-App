package com.example.recloopmart

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        binding.btnRegister.setOnClickListener {
            handleRegister()
        }
        binding.tvLoginLink.setOnClickListener {
            finish() // back to login
        }
    }

    private fun handleRegister() {
        val fullName = binding.etFullName.text?.toString()?.trim() ?: ""
        val email = binding.etEmail.text?.toString()?.trim() ?: ""
        val password = binding.etPassword.text?.toString()?.trim() ?: ""
        val confirm = binding.etConfirmPassword.text?.toString()?.trim() ?: ""

        // Minimal local validation for demo
        var hasError = false
        if (fullName.isBlank()) { binding.tilFullName.error = getString(R.string.full_name_error); hasError = true } else binding.tilFullName.error = null
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) { binding.tilEmail.error = getString(R.string.email_invalid_error); hasError = true } else binding.tilEmail.error = null
        if (password.length < 6) { binding.tilPassword.error = getString(R.string.password_min_error); hasError = true } else binding.tilPassword.error = null
        if (confirm != password) { binding.tilConfirmPassword.error = getString(R.string.confirm_password_mismatch); hasError = true } else binding.tilConfirmPassword.error = null

        if (hasError) return

        showLoading(true)
        // Simulate registering then navigate to OTP verify
        binding.root.postDelayed({
            showLoading(false)
            val i = android.content.Intent(this, OtpVerifyActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }, 800)
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.btnRegister.isEnabled = !isLoading
        binding.etFullName.isEnabled = !isLoading
        binding.etEmail.isEnabled = !isLoading
        binding.etPassword.isEnabled = !isLoading
        binding.etConfirmPassword.isEnabled = !isLoading
    }
}
