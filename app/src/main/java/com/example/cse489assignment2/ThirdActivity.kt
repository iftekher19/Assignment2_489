package com.example.cse489assignment2

import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.cse489assignment2.CustomBroadcastReceiver.Companion.ACTION_CUSTOM_MESSAGE
import com.example.cse489assignment2.CustomBroadcastReceiver.Companion.EXTRA_TEXT
import com.example.cse489assignment2.SecondActivity.Companion.EXTRA_MESSAGE
import com.example.cse489assignment2.databinding.ActivityThirdBinding

class ThirdActivity : AppCompatActivity() {

    private lateinit var binding: ActivityThirdBinding

    private val receiver = CustomBroadcastReceiver { message ->
        binding.tvReceivedMessage.text = "Received message: $message"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val messageFromSecondActivity = intent.getStringExtra(EXTRA_MESSAGE) ?: ""

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(receiver, IntentFilter(ACTION_CUSTOM_MESSAGE), RECEIVER_EXPORTED)
        } else {
            registerReceiver(receiver, IntentFilter(ACTION_CUSTOM_MESSAGE))
        }

        // Fire the broadcast carrying the text that came from SecondActivity.
        val broadcastIntent = Intent(ACTION_CUSTOM_MESSAGE)
        broadcastIntent.putExtra(EXTRA_TEXT, messageFromSecondActivity)
        // setPackage keeps this broadcast explicit/private to our own app (required on API 26+
        // for implicit broadcasts, and good practice for security in general)
        broadcastIntent.setPackage(packageName)
        sendBroadcast(broadcastIntent)
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(receiver)
    }
}
