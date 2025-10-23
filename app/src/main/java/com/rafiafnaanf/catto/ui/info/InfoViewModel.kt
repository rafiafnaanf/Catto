package com.rafiafnaanf.catto.ui.info

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class InfoViewModel : ViewModel() {
    private val _text = MutableLiveData<String>().apply {
        value = """
            This application is powered by the following amazing APIs:

            Cat as a service (cataas.com) for providing endless cat images.
            Meowfacts (meowfacts.herokuapp.com) for providing interesting cat facts.
            
            
            
            
            
            
            
            
            
            
            😺😸😹😻😼 
            Developed with ❤️ for cats 
            😽🙀😿😾🐱
        """.trimIndent()
    }
    val text: LiveData<String> = _text
}