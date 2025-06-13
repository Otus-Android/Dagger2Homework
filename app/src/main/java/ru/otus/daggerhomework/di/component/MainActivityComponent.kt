package ru.otus.daggerhomework.di.component

import android.content.Context
import dagger.Binds
import dagger.BindsInstance
import dagger.Module
import dagger.Provides
import dagger.Subcomponent
import ru.otus.daggerhomework.ColorGenerator
import ru.otus.daggerhomework.ColorGeneratorImpl
import ru.otus.daggerhomework.MainActivity
import ru.otus.daggerhomework.di.ActivityContext
import ru.otus.daggerhomework.di.ViewModelModule
import ru.otus.daggerhomework.di.scope.ActivityScope

@ActivityScope
@Subcomponent(modules = [MainActivityModule::class, ViewModelModule::class])
interface MainActivityComponent {

    fun inject(mainActivity: MainActivity)

    fun producerFragmentComponent(): ProducerFragmentComponent.Factory
    fun receiverFragmentComponent(): ReceiverFragmentComponent.Factory

    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance activity: MainActivity): MainActivityComponent
    }
}

@Module
interface MainActivityModule {
    @Binds
    fun bindColorGenerator(impl: ColorGeneratorImpl): ColorGenerator

    companion object {
        @Provides
        @ActivityScope
        @ActivityContext
        fun provideActivityContext(activity: MainActivity): Context {
            return activity
        }
    }
}