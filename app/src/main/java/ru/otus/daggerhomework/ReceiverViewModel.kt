package ru.otus.daggerhomework

import android.app.Activity
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class ReceiverViewModel(
    private val commonObserver: CommonObserver,
    private val context: Context
) : ViewModel() {

    private val _color = MutableLiveData<Int>()
    val color get() = _color

    fun observeColors() = viewModelScope.launch {
        if (context !is Activity) throw RuntimeException("Activity context is required")
        Toast.makeText(context, "Color received", Toast.LENGTH_LONG).show()
        commonObserver.channel.receiveAsFlow().collect { color ->
            Log.e("VIKA", "color= $color")
            _color.postValue(color)
        }
    }

    class Factory @Inject constructor(
        private val commonObserver: CommonObserver,
        private val context: Context
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = ReceiverViewModel(
            commonObserver, context
        ) as T
    }
}