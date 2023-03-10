package com.dansys.lab01

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dansys.lab01.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {
    private lateinit var binding: FragmentFirstBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        binding = FragmentFirstBinding.inflate(layoutInflater)
        val view = binding.root

        binding.button1.setOnClickListener {
            binding.textView1.text = "Hello from button1!"
            Toast.makeText(getActivity(), "Нажата кнопка 1.", Toast.LENGTH_SHORT).show()
        }

        binding.button2.setOnClickListener {
            binding.textView2.text = "Hello from button2!"
            Toast.makeText(getActivity(), "Нажата кнопка 2.", Toast.LENGTH_SHORT).show()
        }

        return view
    }

    companion object {
        fun newInstance(): FirstFragment = FirstFragment()
    }
}
