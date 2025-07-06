package ru.otus.daggerhomework

import android.content.Context
import dagger.BindsInstance
import dagger.Subcomponent
import ru.otus.daggerhomework.modules.ColorGeneratorModule
import ru.otus.daggerhomework.modules.CommonObserverModule

@Subcomponent(
    modules = [CommonObserverModule::class, ColorGeneratorModule::class]
)
interface ProducerFragmentComponent {

    @Subcomponent.Builder
    interface Builder {
        fun context(@BindsInstance context: Context): Builder
        fun build(): ProducerFragmentComponent
    }

    fun inject(producerFragment: ProducerFragment)
}