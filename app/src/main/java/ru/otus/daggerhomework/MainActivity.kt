package ru.otus.daggerhomework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    val mainActivityComponent: MainActivityComponent by lazy {
        DaggerMainActivityComponent.factory().build(this, application.component)
    }

    val producerFragmentComponent: ProducerFragmentComponent by lazy {
        mainActivityComponent.producerComponent().context(this).build()
    }

    val receiverFragmentComponent: ReceiverFragmentComponent by lazy {
        mainActivityComponent.receiverComponent().context(application).build()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}