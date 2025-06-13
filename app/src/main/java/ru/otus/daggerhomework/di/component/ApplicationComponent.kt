package ru.otus.daggerhomework.di.component

import android.app.Application
import dagger.BindsInstance
import dagger.Component
import ru.otus.daggerhomework.di.scope.ApplicationScope

@ApplicationScope
@Component(modules = [ApplicationModule::class])
interface ApplicationComponent {

    fun provideMainActivityComponent(): MainActivityComponent.Factory

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance application: Application): ApplicationComponent
    }
}