package ru.otus.daggerhomework.di

import dagger.Component
import ru.otus.daggerhomework.ColorGenerator
import ru.otus.daggerhomework.ProducerViewModel


interface ProducerFragmentComponentDependencies {
    val colorGenerator: ColorGenerator
    val producerViewModel: ProducerViewModel
}

@FragmentScope
@Component(
    modules = [ProducerFragmentModule::class],
    dependencies = [ProducerFragmentComponentDependencies::class]
)
interface ProducerFragmentComponent {

    @Component.Factory
    interface Factory {
        fun create(dependencies: ProducerFragmentComponentDependencies): ProducerFragmentComponent
    }

    fun colorGenerator(): ColorGenerator
    fun producerVM(): ProducerViewModel
}

