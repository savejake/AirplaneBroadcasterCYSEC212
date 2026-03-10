package com.example.airplanebroadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class ChargingBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String intentAction = intent.getAction();

        switch (intentAction) {
            case Intent.ACTION_POWER_CONNECTED:
                if (!MainActivity.chargingActive) {
                Toast.makeText(context, "Phone is now charging.", Toast.LENGTH_LONG).show();
                MainActivity.chargingActive = true;
                MainActivity.activeResult++;
                MainActivity.chargingText.setText("Charging: Active");
                MainActivity.chargingImg.setImageResource(R.drawable.quiz2charging);
                MainActivity.colorUpdates();
        }
                break;
            case Intent.ACTION_POWER_DISCONNECTED:
                if (MainActivity.chargingActive) {
                    MainActivity.chargingActive = false;
                    MainActivity.activeResult--;
                    Toast.makeText(context, "Phone is no longer charging.", Toast.LENGTH_LONG).show();
                    MainActivity.chargingText.setText("Charging: Inactive");
                    MainActivity.chargingImg.setImageResource(R.drawable.quiz2nocharging);
                    MainActivity.colorUpdates();
                }
                break;
            default:
                Toast.makeText(context,"Charging status unknown.",Toast.LENGTH_LONG).show();
        }
    }
}
