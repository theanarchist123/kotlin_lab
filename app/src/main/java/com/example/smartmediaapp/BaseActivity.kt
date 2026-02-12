package com.example.smartmediaapp

import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.smartmediaapp.receivers.SystemEventReceiver

open class BaseActivity : AppCompatActivity() {
    private val systemReceiver = SystemEventReceiver()

    override fun onStart() {
        super.onStart()
        val filter = IntentFilter()
        filter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED)
        filter.addAction(Intent.ACTION_BATTERY_LOW)
        filter.addAction(ConnectivityManager.CONNECTIVITY_ACTION)
        registerReceiver(systemReceiver, filter)
    }

    override fun onStop() {
        super.onStop()
        try {
            unregisterReceiver(systemReceiver)
        } catch (e: IllegalArgumentException) {
            // Receiver not registered
        }
    }
}
