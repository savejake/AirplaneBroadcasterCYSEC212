package com.example.airplanebroadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.widget.Toast;

public class WifiBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        if (intent.getAction().equals(WifiManager.WIFI_STATE_CHANGED_ACTION)) {
            int wifiState = intent.getIntExtra(
                    WifiManager.EXTRA_WIFI_STATE,
                    WifiManager.WIFI_STATE_UNKNOWN
            );

            if (wifiState == WifiManager.WIFI_STATE_ENABLED) {
                Toast.makeText(context,"Phone is connected to Wifi.",Toast.LENGTH_LONG).show();
                if (!MainActivity.wifiActive) {
                    MainActivity.wifiActive = true;
                    MainActivity.activeResult++;
                    MainActivity.wifiText.setText("Wifi: Active");
                    MainActivity.wifiImg.setImageResource(R.drawable.quiz2wifi);
                    MainActivity.colorUpdates();
                }

            } else if (wifiState == WifiManager.WIFI_STATE_DISABLED) {
                Toast.makeText(context,"Phone is no longer connected to Wifi.",Toast.LENGTH_LONG).show();
                if (MainActivity.wifiActive) {
                    MainActivity.wifiActive = false;
                    MainActivity.activeResult--;
                    MainActivity.wifiText.setText("Wifi: Inactive");
                    MainActivity.wifiImg.setImageResource(R.drawable.quiz2nowifi);
                    MainActivity.colorUpdates();
                }
            }
        }
    }
}
