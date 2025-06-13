package ru.otus.daggerhomework.di.component

import android.app.Application
import android.content.Context
import dagger.Module
import dagger.Provides
import ru.otus.daggerhomework.di.ApplicationContext
import ru.otus.daggerhomework.di.scope.ApplicationScope

@Module
interface ApplicationModule {

    companion object {
        @Provides
        @ApplicationScope
        @ApplicationContext
        fun provideApplicationContext(application: Application): Context {
            return application.applicationContext
        }
    }
}