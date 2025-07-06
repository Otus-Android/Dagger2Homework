package ru.otus.daggerhomework

import dagger.Subcomponent

@Subcomponent
interface ReceiverFragmentComponent {

    @Subcomponent.Builder
    interface Builder {
        fun build(): ReceiverFragmentComponent
    }
}