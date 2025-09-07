package ru.otus.daggerhomework

import android.graphics.Color
import androidx.annotation.ColorInt
import dagger.Binds
import dagger.Module
import java.util.Random
import javax.inject.Inject

@Module
interface ColorGenModule {

    @Binds
    fun colorGenerator(impl: ColorGeneratorImpl) : ColorGenerator

}

interface ColorGenerator {

    @ColorInt
    fun generateColor(): Int
}

class ColorGeneratorImpl @Inject constructor(): ColorGenerator {

    override fun generateColor(): Int {
        val rnd = Random()
        return Color.argb(255, rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256))
    }
}