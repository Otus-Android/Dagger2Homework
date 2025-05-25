package ru.otus.daggerhomework.di

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import ru.otus.daggerhomework.ColorGenerator
import ru.otus.daggerhomework.ColorObserver
import ru.otus.daggerhomework.ProducerViewModel


@ActivityScope
@Component(
    modules = [ColorGeneratorFeatureModule::class],
    dependencies = [ApplicationComponent::class]
)
interface MainActivityComponent {
    fun colorObserver(): ColorObserver
    fun colorGenerator(): ColorGenerator
    fun producerViewModel(): ProducerViewModel

    @Component.Factory
    interface Factory {
        fun build(
            @BindsInstance context: Context,
            appComponent: ApplicationComponent
        ): MainActivityComponent
    }
}