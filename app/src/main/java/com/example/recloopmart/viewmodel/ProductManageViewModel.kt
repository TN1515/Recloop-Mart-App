package com.example.recloopmart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.recloopmart.data.Product
import com.example.recloopmart.data.ProductRepository
import com.example.recloopmart.data.ProductStatus

class ProductManageViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    fun load() {
        _products.value = repository.getProducts()
    }

    fun delete(product: Product) {
        _products.value = _products.value?.filter { it.id != product.id }
    }

    fun togglePublish(product: Product) {
        _products.value = _products.value?.map {
            if (it.id == product.id) {
                it.copy(
                    status = if (it.status == ProductStatus.PUBLISHED) ProductStatus.DRAFT else ProductStatus.PUBLISHED
                )
            } else it
        }
    }

    fun add(product: Product) {
        val current = _products.value ?: emptyList()
        _products.value = current + product
    }
}


