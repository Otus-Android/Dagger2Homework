package ru.otus.daggerhomework

import android.app.Activity
import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import ru.otus.daggerhomework.di.ActivityContext
import ru.otus.daggerhomework.di.ApplicationContext
import ru.otus.daggerhomework.di.ColorEvent
import javax.inject.Inject

class ProducerViewModel @Inject constructor (
    private val colorEvent: ColorEvent,
    private val colorGenerator: ColorGenerator,
    @ActivityContext private val context: Context
) : ViewModel() {

    fun generateColor() {
        if (context !is Activity) throw RuntimeException("Activity context is required")
        Toast.makeText(context, "Color sent", Toast.LENGTH_LONG).show()

        colorEvent.send(colorGenerator.generateColor())
    }
}