package com.example.cse489assignment2

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.cse489assignment2.databinding.ActivitySecondBinding
import com.example.cse489assignment2.fragments.BroadcastReceiverFragment.Companion.EXTRA_BROADCAST_TYPE
import com.example.cse489assignment2.fragments.BroadcastReceiverFragment.Companion.TYPE_BATTERY
import com.example.cse489assignment2.fragments.BroadcastReceiverFragment.Companion.TYPE_CUSTOM

class SecondActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_MESSAGE = "extra_message"
    }

    private lateinit var binding: ActivitySecondBinding
    private var broadcastType = TYPE_CUSTOM

    // System receiver for ACTION_BATTERY_CHANGED (must be registered dynamically,
    // manifest registration of this implicit broadcast is blocked since API 26)
    private val batteryReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            if (level >= 0 && scale > 0) {
                val percent = (level * 100) / scale
                binding.tvBatteryLevel.text = "Battery: $percent%"
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        broadcastType = intent.getIntExtra(EXTRA_BROADCAST_TYPE, TYPE_CUSTOM)

        if (broadcastType == TYPE_CUSTOM) {
            binding.layoutCustom.visibility = android.view.View.VISIBLE
            binding.btnNext.setOnClickListener {
                val message = binding.etMessage.text.toString()
                val i = Intent(this, ThirdActivity::class.java)
                i.putExtra(EXTRA_MESSAGE, message)
                startActivity(i)
            }
        } else {
            // TYPE_BATTERY: nothing to input, we just listen and display.
            // Third activity does nothing for this branch (per spec), so we stop here.
            binding.layoutBattery.visibility = android.view.View.VISIBLE
        }
    }

    override fun onResume() {
        super.onResume()
        if (broadcastType == TYPE_BATTERY) {
            // Register the receiver only while the Activity is visible - avoids leaks/battery drain
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(batteryReceiver, IntentFilter(Intent.ACTION_BATTERY_CHANGED), RECEIVER_EXPORTED)
            } else {
                registerReceiver(batteryReceiver, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            }
        }
    }

    override fun onPause() {
        super.onPause()
        if (broadcastType == TYPE_BATTERY) {
            unregisterReceiver(batteryReceiver)
        }
    }
}
