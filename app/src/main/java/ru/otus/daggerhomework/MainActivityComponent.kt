package ru.otus.daggerhomework

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import dagger.Module
import dagger.Provides
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Qualifier

@MainActivityScope
@Component(
    modules = [ColorModule::class, MainActivityModule::class])
interface MainActivityComponent {

    @Component.Factory
    interface Factory {
        fun build(@BindsInstance appContext: Context,
                  @BindsInstance activity: MainActivity): MainActivityComponent
    }

    fun producerComponent(): ProducerFragmentComponent.Factory

    fun receiverComponent(): ReceiverFragmentComponent.Factory
}

@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class MainActivityContext

@Module
object MainActivityModule {
    @Provides
    @MainActivityContext
    fun getMainActivityContext(activity: MainActivity): Context = activity

}

@Module
class ColorModule {

    @Provides
    @MainActivityScope
    fun colorState(activity: MainActivity) : ColorState = activity

    @Provides
    @MainActivityScope
    fun colorSetter(activity: MainActivity) : ColorSaver = activity
}

interface ColorSaver{
    fun saveColor(color: Int)
}

interface ColorState{
    val color: StateFlow<Int>
}
