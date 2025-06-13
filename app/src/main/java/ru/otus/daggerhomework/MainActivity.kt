package ru.otus.daggerhomework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import ru.otus.daggerhomework.di.ColorEvent
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    val component by lazy {
        (application as App).component
            .provideMainActivityComponent()
            .create(this)
    }

    @Inject
    lateinit var colorEvent: ColorEvent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        component.inject(this)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .add(R.id.main, ProducerFragment())
                .add(R.id.main, ReceiverFragment())
                .commit()
        }
    }
}