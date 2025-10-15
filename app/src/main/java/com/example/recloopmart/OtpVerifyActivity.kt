package com.example.recloopmart

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.databinding.ActivityOtpVerifyBinding
import com.example.recloopmart.viewmodel.OtpViewModel

class OtpVerifyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOtpVerifyBinding
    private val viewModel: OtpViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOtpVerifyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupOtpInputs()

        binding.btnVerify.setOnClickListener {
            viewModel.verify { ok ->
                if (ok) {
                    Toast.makeText(this, "Xác minh thành công", Toast.LENGTH_SHORT).show()
                    val i = android.content.Intent(this, HomeActivity::class.java)
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(i)
                    overridePendingTransition(0,0)
                } else {
                    Toast.makeText(this, "Mã OTP không hợp lệ", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnResend.setOnClickListener {
            Toast.makeText(this, "Đã gửi lại OTP", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupOtpInputs() {
        val boxes = listOf(binding.et1, binding.et2, binding.et3, binding.et4, binding.et5, binding.et6)

        fun moveFocus(index: Int) {
            if (index in boxes.indices) boxes[index].requestFocus()
        }

        boxes.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    val text = s?.toString() ?: ""
                    if (text.length == 1) {
                        viewModel.appendDigit(text.first())
                        moveFocus(index + 1)
                    }
                }
            })
            editText.setOnKeyListener { _, keyCode, event ->
                if (event.action == android.view.KeyEvent.ACTION_DOWN && keyCode == android.view.KeyEvent.KEYCODE_DEL) {
                    if (editText.text.isNullOrEmpty() && index > 0) {
                        boxes[index - 1].requestFocus()
                        boxes[index - 1].setText("")
                        viewModel.removeLast()
                        true
                    } else false
                } else false
            }
        }
    }
}


