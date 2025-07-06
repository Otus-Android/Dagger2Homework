package ru.otus.daggerhomework.modules

import dagger.Module
import dagger.Provides
import ru.otus.daggerhomework.CommonObserver
import ru.otus.daggerhomework.CommonObserverImpl

@Module
class CommonObserverModule {

    @Provides
    fun provideCommonObserver(): CommonObserver = CommonObserverImpl()
}