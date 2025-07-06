package ru.otus.daggerhomework

import android.app.Application
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component
interface ApplicationComponent {

    @Component.Factory
    interface Factory {
        fun build(@BindsInstance application: Application): ApplicationComponent
    }
}