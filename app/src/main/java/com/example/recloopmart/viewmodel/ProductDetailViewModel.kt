package com.example.recloopmart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.recloopmart.data.Product
import com.example.recloopmart.data.ProductRepository

class ProductDetailViewModel : ViewModel() {
    private val repository = ProductRepository()
    private val _product = MutableLiveData<Product?>()
    val product: LiveData<Product?> = _product
    private val _favorite = MutableLiveData(false)
    val favorite: LiveData<Boolean> = _favorite

    fun load(productId: String) {
        _product.value = repository.getProductById(productId)
    }

    fun toggleFavorite() {
        _favorite.value = !(_favorite.value ?: false)
    }
}


