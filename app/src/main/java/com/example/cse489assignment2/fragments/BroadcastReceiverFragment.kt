package com.example.cse489assignment2.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.cse489assignment2.SecondActivity
import com.example.cse489assignment2.databinding.FragmentBroadcastReceiverBinding


class BroadcastReceiverFragment : Fragment() {

    companion object {
        const val EXTRA_BROADCAST_TYPE = "extra_broadcast_type"
        const val TYPE_CUSTOM = 0
        const val TYPE_BATTERY = 1
    }

    private var _binding: FragmentBroadcastReceiverBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBroadcastReceiverBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnProceed.setOnClickListener {
            val selectedType = binding.spinnerBroadcastType.selectedItemPosition

            val intent = Intent(requireContext(), SecondActivity::class.java)
            intent.putExtra(EXTRA_BROADCAST_TYPE, selectedType)
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null   // avoid leaking the view binding
    }
}
