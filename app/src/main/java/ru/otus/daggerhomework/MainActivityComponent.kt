package ru.otus.daggerhomework

import android.app.Activity
import dagger.BindsInstance
import dagger.Component
import javax.inject.Scope

@ActivityScope
@Component(dependencies = [ApplicationComponent::class])
interface MainActivityComponent {

    @Component.Factory
    interface Builder {
        fun build(
            @BindsInstance activity: Activity,
            applicationComponent: ApplicationComponent
        ): MainActivityComponent
    }

    fun receiverComponent(): ReceiverFragmentComponent.Builder
    fun producerComponent(): ProducerFragmentComponent.Builder
}

@Scope
@Retention(value = AnnotationRetention.RUNTIME)
annotation class ActivityScope