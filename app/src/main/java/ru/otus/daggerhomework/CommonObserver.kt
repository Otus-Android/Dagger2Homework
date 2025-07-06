package ru.otus.daggerhomework

import kotlinx.coroutines.channels.Channel
import javax.inject.Inject

class CommonObserverImpl @Inject constructor() : CommonObserver {
    override val channel: Channel<Int> = Channel(Channel.BUFFERED)

    override suspend fun sendColor(color: Int) {
        channel.send(color)
    }
}

interface CommonObserver {
    val channel: Channel<Int>
    suspend fun sendColor(color: Int)
}