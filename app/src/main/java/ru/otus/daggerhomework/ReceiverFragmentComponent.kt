package ru.otus.daggerhomework

import dagger.Subcomponent

@ReceiverFragmentScope
@Subcomponent()
interface ReceiverFragmentComponent {

    @Subcomponent.Factory
    interface Factory {
        fun create(): ReceiverFragmentComponent
    }

    fun inject(fragment: ReceiverFragment)

}
