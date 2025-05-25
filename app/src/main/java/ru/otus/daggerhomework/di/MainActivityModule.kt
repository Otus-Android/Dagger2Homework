package ru.otus.daggerhomework.di

import dagger.Binds
import dagger.Module
import ru.otus.daggerhomework.ColorGenerator
import ru.otus.daggerhomework.ColorGeneratorImpl

@Module
interface MainActivityModule {

    @Binds
    @ActivityScope
    fun bindColorGenerator(impl: ColorGeneratorImpl): ColorGenerator
}
