package com.rafiafnaanf.catto.ui.funfact

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rafiafnaanf.catto.data.CatRepository
import kotlinx.coroutines.launch

class FunfactViewModel : ViewModel() {

    private val repository = CatRepository()

    private val _funFactText = MutableLiveData<String>()
    val funFactText: LiveData<String> = _funFactText

    init {
        // Load the first fact when the ViewModel is created
        fetchNewFact()
    }

    fun fetchNewFact() {
        // Set a loading message while we fetch
        _funFactText.value = "Loading a new fact..."
        viewModelScope.launch {
            _funFactText.value = repository.getMeowFactText()
        }
    }
}