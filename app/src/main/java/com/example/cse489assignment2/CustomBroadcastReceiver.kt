package com.example.cse489assignment2

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class CustomBroadcastReceiver(
    private val onMessageReceived: (String) -> Unit
) : BroadcastReceiver() {

    companion object {
        const val ACTION_CUSTOM_MESSAGE = "com.example.cse489assignment2.ACTION_CUSTOM_MESSAGE"
        const val EXTRA_TEXT = "extra_text"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_CUSTOM_MESSAGE) {
            val text = intent.getStringExtra(EXTRA_TEXT) ?: ""
            onMessageReceived(text)
        }
    }
}
