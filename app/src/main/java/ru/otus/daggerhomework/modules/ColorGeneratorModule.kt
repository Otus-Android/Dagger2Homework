package ru.otus.daggerhomework.modules

import dagger.Module
import dagger.Provides
import ru.otus.daggerhomework.ColorGenerator
import ru.otus.daggerhomework.ColorGeneratorImpl

@Module
class ColorGeneratorModule {

    @Provides
    fun provideColorGenerator(): ColorGenerator = ColorGeneratorImpl()
}