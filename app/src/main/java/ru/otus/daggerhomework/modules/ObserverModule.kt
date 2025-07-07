package ru.otus.daggerhomework.modules

import dagger.Module
import dagger.Provides
import ru.otus.daggerhomework.ActivityScope
import ru.otus.daggerhomework.CommonObserver
import ru.otus.daggerhomework.CommonObserverImpl

@Module
class CommonObserverModule {

    @Provides
    @ActivityScope
    fun provideCommonObserver(): CommonObserver = CommonObserverImpl()
}