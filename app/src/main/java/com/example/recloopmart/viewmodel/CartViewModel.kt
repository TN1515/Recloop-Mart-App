package com.example.recloopmart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.recloopmart.data.CartItem
import com.example.recloopmart.data.CartRepository

class CartViewModel : ViewModel() {
    private val repo = CartRepository()
    private val _items = MutableLiveData<List<CartItem>>()
    val items: LiveData<List<CartItem>> = _items

    fun load() { _items.value = repo.load() }
}


