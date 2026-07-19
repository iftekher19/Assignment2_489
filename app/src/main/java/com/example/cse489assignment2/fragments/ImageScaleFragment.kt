package com.example.cse489assignment2.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.cse489assignment2.databinding.FragmentImageScaleBinding


class ImageScaleFragment : Fragment() {

    private var _binding: FragmentImageScaleBinding? = null
    private val binding get() = _binding!!

    private var scaleFactor = 1f
    private lateinit var scaleGestureDetector: ScaleGestureDetector

    companion object {
        private const val IMAGE_URL =
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e"
        private const val MIN_SCALE = 0.5f
        private const val MAX_SCALE = 5f
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentImageScaleBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Glide.with(this)
            .load(IMAGE_URL)
            .into(binding.ivScalable)

        scaleGestureDetector = ScaleGestureDetector(requireContext(), ScaleListener())

        binding.ivScalable.setOnTouchListener { v, event ->
            scaleGestureDetector.onTouchEvent(event)
            if (event.action == MotionEvent.ACTION_UP) v.performClick()
            true
        }
    }

    private inner class ScaleListener : ScaleGestureDetector.SimpleOnScaleGestureListener() {
        override fun onScale(detector: ScaleGestureDetector): Boolean {
            scaleFactor *= detector.scaleFactor
            scaleFactor = scaleFactor.coerceIn(MIN_SCALE, MAX_SCALE)
            binding.ivScalable.scaleX = scaleFactor
            binding.ivScalable.scaleY = scaleFactor
            return true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
