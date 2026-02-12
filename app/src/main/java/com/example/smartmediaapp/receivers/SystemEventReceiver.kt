package com.example.smartmediaapp.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.widget.Toast

class SystemEventReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        when (action) {
            Intent.ACTION_AIRPLANE_MODE_CHANGED -> {
                val isAirplaneModeOn = intent.getBooleanExtra("state", false)
                val msg = if (isAirplaneModeOn) "Airplane Mode ON" else "Airplane Mode OFF"
                Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
            }
            Intent.ACTION_BATTERY_LOW -> {
                Toast.makeText(context, "Battery Low!", Toast.LENGTH_LONG).show()
            }
            ConnectivityManager.CONNECTIVITY_ACTION -> {
                val noConnectivity = intent.getBooleanExtra(ConnectivityManager.EXTRA_NO_CONNECTIVITY, false)
                val msg = if (noConnectivity) "Network Disconnected" else "Network Connected"
                // To avoid spamming on start, you might check if initial sticky broadcast, but for lab it's fine.
                Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
            }
        }
    }
}
