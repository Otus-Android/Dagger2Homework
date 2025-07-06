package ru.otus.daggerhomework

import android.app.Application

class App : Application() {

    val component: ApplicationComponent by lazy {
        DaggerApplicationComponent.factory().build(this)
    }
}