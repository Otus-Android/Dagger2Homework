package ru.otus.daggerhomework

import dagger.Subcomponent

@ProducerFragmentScope
@Subcomponent(
    modules = [ColorGenModule::class])
interface ProducerFragmentComponent {

    @Subcomponent.Factory
    interface Factory {
        fun create(): ProducerFragmentComponent
    }

    fun inject(fragment: ProducerFragment)
}
