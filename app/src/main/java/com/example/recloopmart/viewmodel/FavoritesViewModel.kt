package com.example.recloopmart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.recloopmart.data.FavoriteItem
import com.example.recloopmart.data.FavoritesRepository

class FavoritesViewModel : ViewModel() {
    private val repo = FavoritesRepository()
    private val _items = MutableLiveData<List<FavoriteItem>>()
    val items: LiveData<List<FavoriteItem>> = _items

    fun load() { _items.value = repo.load() }
}


