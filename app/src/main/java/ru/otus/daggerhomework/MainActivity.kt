package ru.otus.daggerhomework

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Scope

@Scope
@Retention(AnnotationRetention.RUNTIME)
annotation class MainActivityScope()

class MainActivity() : FragmentActivity(), ColorSaver, ColorState
{
    private val _state = MutableStateFlow(Color.BLACK)

    override val color: StateFlow<Int> = _state

    override fun saveColor(color: Int) {
        _state.value = color
    }

    lateinit var component: MainActivityComponent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        component = DaggerMainActivityComponent.factory().build(applicationContext,this)
        try {
            setContentView(R.layout.activity_main)
        }
        catch (e: Exception) {
            println(e)
        }
    }
}

val MainActivity.Component: MainActivityComponent get() = this.component
