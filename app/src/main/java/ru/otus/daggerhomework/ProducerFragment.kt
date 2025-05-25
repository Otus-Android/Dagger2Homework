package ru.otus.daggerhomework

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import ru.otus.daggerhomework.di.DaggerProducerFragmentComponent
import ru.otus.daggerhomework.di.ProducerFragmentComponent
import ru.otus.daggerhomework.di.ProducerFragmentComponentDependencies

class ProducerFragment : Fragment() {

    private lateinit var producerFragmentComponent: ProducerFragmentComponent

    private lateinit var viewModel: ProducerViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val dependencies = object : ProducerFragmentComponentDependencies {
            override val colorGenerator: ColorGenerator =
                (requireActivity() as MainActivityComponentProvider)
                    .provideMainActivityComponent()
                    .colorGenerator()

            override val producerViewModel: ProducerViewModel =
                (requireActivity() as MainActivityComponentProvider)
                    .provideMainActivityComponent()
                    .producerViewModel()
        }

        producerFragmentComponent = DaggerProducerFragmentComponent.factory()
            .create(dependencies)

        viewModel = producerFragmentComponent.producerVM()

        return inflater.inflate(R.layout.fragment_producer, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.button).setOnClickListener {
            viewModel.generateColor()
        }
    }
}