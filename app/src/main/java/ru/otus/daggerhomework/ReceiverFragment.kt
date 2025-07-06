package ru.otus.daggerhomework

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.ColorInt
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import javax.inject.Inject

class ReceiverFragment : Fragment() {

    lateinit var receiverFragmentComponent: ReceiverFragmentComponent

    @Inject
    lateinit var vmFactory: ReceiverViewModel.Factory

    private val model: ReceiverViewModel by viewModels { vmFactory }

    private val colorObserver = Observer<Int> { color ->
        populateColor(color)
    }

    private lateinit var frame: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        receiverFragmentComponent = (requireActivity() as MainActivity).receiverFragmentComponent
        receiverFragmentComponent.inject(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_receiver, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        frame = view.findViewById(R.id.frame)
        model.observeColors()
        initObserver()
    }

    private fun initObserver() {
        model.color.observe(viewLifecycleOwner, colorObserver)
    }

    fun populateColor(@ColorInt color: Int) {
        frame.setBackgroundColor(color)
    }
}