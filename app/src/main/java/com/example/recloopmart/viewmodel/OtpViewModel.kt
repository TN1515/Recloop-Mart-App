package com.example.recloopmart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class OtpViewModel : ViewModel() {
    private val _otp = MutableLiveData("")
    val otp: LiveData<String> = _otp

    private val _isVerifying = MutableLiveData(false)
    val isVerifying: LiveData<Boolean> = _isVerifying

    fun appendDigit(d: Char) {
        val current = _otp.value ?: ""
        if (current.length < 6 && d.isDigit()) _otp.value = current + d
    }

    fun removeLast() {
        val current = _otp.value ?: return
        if (current.isNotEmpty()) _otp.value = current.dropLast(1)
    }

    fun verify(onDone: (Boolean) -> Unit) {
        _isVerifying.value = true
        // Fake verify: accept any 6 digits
        val ok = (_otp.value?.length == 6)
        onDone(ok)
        _isVerifying.value = false
    }
}


