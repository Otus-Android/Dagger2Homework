package ru.otus.daggerhomework

import android.app.Activity
import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import javax.inject.Inject

class ProducerViewModel(
    private val commonObserver: CommonObserver,
    private val colorGenerator: ColorGenerator,
    private val context: Context
) : ViewModel() {

    fun generateColor() = viewModelScope.launch {
        if (context !is Activity) throw RuntimeException("Activity context is required")
        Toast.makeText(context, "Color sent", Toast.LENGTH_LONG).show()
        commonObserver.sendColor(colorGenerator.generateColor())
    }

    class Factory @Inject constructor(
        private val commonObserver: CommonObserver,
        private val colorGenerator: ColorGenerator,
        private val context: Context
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = ProducerViewModel(
            commonObserver, colorGenerator, context
        ) as T
    }
}