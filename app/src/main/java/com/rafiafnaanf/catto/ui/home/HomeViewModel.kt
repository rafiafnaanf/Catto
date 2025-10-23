package com.rafiafnaanf.catto.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafiafnaanf.catto.data.CatRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repository = CatRepository()

    private val _catImageUrls = MutableLiveData<List<String>>(emptyList())
    val catImageUrls: LiveData<List<String>> = _catImageUrls

    private var isLoading = false

    init {
        loadMoreCats(1)
    }

    fun loadMoreCats(count: Int = 1) {
        if (isLoading) return

        isLoading = true
        viewModelScope.launch {
            val currentList = _catImageUrls.value ?: emptyList()
            val newList = repository.getRandomCatImageUrls(count)
            _catImageUrls.value = currentList + newList
            isLoading = false
        }
    }
}