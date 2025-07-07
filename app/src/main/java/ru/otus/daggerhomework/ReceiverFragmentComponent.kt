package ru.otus.daggerhomework

import android.app.Application
import dagger.BindsInstance
import dagger.Subcomponent

@Subcomponent(
    modules = []
)
interface ReceiverFragmentComponent {

    @Subcomponent.Builder
    interface Builder {
        fun context(@BindsInstance app: Application): Builder
        fun build(): ReceiverFragmentComponent
    }

    fun inject(receiverFragment: ReceiverFragment)
}