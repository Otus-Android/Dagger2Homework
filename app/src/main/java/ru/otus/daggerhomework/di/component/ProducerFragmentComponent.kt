package ru.otus.daggerhomework.di.component

import dagger.BindsInstance
import dagger.Subcomponent
import ru.otus.daggerhomework.ProducerFragment
import ru.otus.daggerhomework.di.scope.FragmentScope

@FragmentScope
@Subcomponent
interface ProducerFragmentComponent {

    fun inject(producerFragment: ProducerFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance fragment: ProducerFragment): ProducerFragmentComponent
    }
}