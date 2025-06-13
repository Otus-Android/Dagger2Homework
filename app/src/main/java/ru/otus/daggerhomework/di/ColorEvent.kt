package ru.otus.daggerhomework.di

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import ru.otus.daggerhomework.di.scope.ActivityScope
import javax.inject.Inject

@ActivityScope
class ColorEvent @Inject constructor() {
    private val _event: MutableSharedFlow<Int> =  MutableSharedFlow(extraBufferCapacity = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)
    val event: SharedFlow<Int> = _event.asSharedFlow()
    fun send (color: Int) {
        _event.tryEmit(color)
    }
}