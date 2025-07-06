package ru.otus.daggerhomework

import android.content.Context
import dagger.BindsInstance
import dagger.Subcomponent
import ru.otus.daggerhomework.modules.CommonObserverModule

@Subcomponent(
    modules = [CommonObserverModule::class]
)
interface ReceiverFragmentComponent {

    @Subcomponent.Builder
    interface Builder {
        fun context(@BindsInstance context: Context): Builder
        fun build(): ReceiverFragmentComponent
    }

    fun inject(receiverFragment: ReceiverFragment)
}