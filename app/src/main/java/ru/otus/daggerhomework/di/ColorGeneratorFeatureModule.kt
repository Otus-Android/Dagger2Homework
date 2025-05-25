package ru.otus.daggerhomework.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import ru.otus.daggerhomework.ColorGenerator
import ru.otus.daggerhomework.ColorGeneratorImpl
import ru.otus.daggerhomework.ColorObserver
import ru.otus.daggerhomework.ColorObserverImpl

@Module
interface ColorGeneratorFeatureModule {

    @Binds
    @ActivityScope
    fun bindColorGenerator(impl: ColorGeneratorImpl): ColorGenerator

    companion object {
        @Provides
        @ActivityScope
        fun colorObserver(): ColorObserver = ColorObserverImpl()
    }
}