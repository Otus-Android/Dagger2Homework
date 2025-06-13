package ru.otus.daggerhomework.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
import ru.otus.daggerhomework.ProducerViewModel
import ru.otus.daggerhomework.ReceiverViewModel

@Module
interface ViewModelModule {

    @IntoMap
    @ViewModelKey(ProducerViewModel::class)
    @Binds
    fun bindProducerViewModel(viewModel: ProducerViewModel): ViewModel

    @IntoMap
    @ViewModelKey(ReceiverViewModel::class)
    @Binds
    fun bindReceiverViewModel(viewModel: ReceiverViewModel): ViewModel

}