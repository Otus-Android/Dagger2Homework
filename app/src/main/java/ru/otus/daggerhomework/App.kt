package ru.otus.daggerhomework

import android.app.Application
import ru.otus.daggerhomework.di.component.DaggerApplicationComponent

class App :Application() {

    val component by lazy {
        DaggerApplicationComponent.factory().create(this)
    }
}