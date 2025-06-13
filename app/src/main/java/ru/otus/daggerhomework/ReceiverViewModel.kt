package ru.otus.daggerhomework

import android.app.Application
import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import ru.otus.daggerhomework.di.ApplicationContext
import ru.otus.daggerhomework.di.ColorEvent
import javax.inject.Inject

class ReceiverViewModel @Inject constructor(
    val colorEvent: ColorEvent,
    @ApplicationContext  private val context: Context
) : ViewModel() {

    fun observeColors() {
        if (context !is Application) throw RuntimeException("Application context is required")
        Toast.makeText(context, "Color received", Toast.LENGTH_LONG).show()
    }
}