package ru.otus.daggerhomework

import dagger.Subcomponent

@Subcomponent
interface ProducerFragmentComponent {

    @Subcomponent.Builder
    interface Builder {
        fun build(): ProducerFragmentComponent
    }
}