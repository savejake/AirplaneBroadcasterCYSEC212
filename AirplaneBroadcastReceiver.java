package com.example.airplanebroadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class AirplaneBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String intentAction = intent.getAction();

        switch (intentAction) {
            case Intent.ACTION_AIRPLANE_MODE_CHANGED:
                boolean isOn=intent.getBooleanExtra("state",false);
                if (isOn && !MainActivity.airplaneActive) {
                    Toast.makeText(context,"Phone is now in airplane mode.",Toast.LENGTH_LONG).show();
                    MainActivity.airplaneActive = true;
                    MainActivity.activeResult++;
                    MainActivity.airplaneText.setText("Airplane: Active");
                    MainActivity.airplaneImg.setImageResource(R.drawable.quiz2airplane);
                } else if (!isOn && MainActivity.airplaneActive) {
                    Toast.makeText(context,"Phone is now longer in airplane mode.",Toast.LENGTH_LONG).show();
                    MainActivity.airplaneActive = false;
                    MainActivity.activeResult--;
                    MainActivity.airplaneText.setText("Airplane: Inactive");
                    MainActivity.airplaneImg.setImageResource(R.drawable.quiz2noairplane);
                }
                MainActivity.colorUpdates();
                break;
            default:
                Toast.makeText(context,"Airplane status unknown.",Toast.LENGTH_LONG).show();
        }
    }
}
