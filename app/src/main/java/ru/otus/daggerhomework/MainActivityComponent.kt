package ru.otus.daggerhomework

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import javax.inject.Qualifier
import javax.inject.Scope

@Component(dependencies = [ApplicationComponent::class],
    modules = [MainActivityModule::class]
)
@ActivityScope
interface MainActivityComponent {

    fun getColorGenerator(): ColorGenerator

    fun getEventReader(): EventsReader

    fun getEventWriter(): EventsWriter

    @ApplicationContext
    fun provideContext(): Context

    @ActivityContext
    fun provideActivityContext(): Context

    @Component.Factory
    interface Factory{
        fun create(
          @ActivityContext @BindsInstance context: Context,
            applicationComponent: ApplicationComponent
        ): MainActivityComponent
    }
}

@Qualifier
annotation class ActivityContext

@Scope
annotation class ActivityScope