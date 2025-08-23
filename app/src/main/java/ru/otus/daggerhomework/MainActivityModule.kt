package ru.otus.daggerhomework

import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
interface MainActivityModule {

    @Binds
    @ActivityScope
    fun bindColorGenerator(colorGeneratorImpl: ColorGeneratorImpl): ColorGenerator

    @Binds
    @ActivityScope
    fun bindEventWriter(eventsWriter: EventsWriterReader): EventsWriter

    @Binds
    @ActivityScope
    fun bindEventReader(eventsReader: EventsWriterReader): EventsReader

    companion object{

        @Provides
        @ActivityScope
        fun provideEventsReaderWriter() = EventsWriterReader()
    }
}