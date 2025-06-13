package ru.otus.daggerhomework.di.component

import dagger.BindsInstance
import dagger.Subcomponent
import ru.otus.daggerhomework.ReceiverFragment
import ru.otus.daggerhomework.di.scope.FragmentScope

@FragmentScope
@Subcomponent
interface ReceiverFragmentComponent {
    fun inject(receiverFragment: ReceiverFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance fragment: ReceiverFragment): ReceiverFragmentComponent
    }
}