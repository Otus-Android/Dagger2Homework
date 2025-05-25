package ru.otus.daggerhomework.di

import dagger.Module
import ru.otus.daggerhomework.ColorGenerator
import ru.otus.daggerhomework.ColorGeneratorImpl

@Module
class ProducerFragmentModule {

    @FragmentScope
    fun colorGenerator(): ColorGenerator = ColorGeneratorImpl()
}