package com.example.airplanebroadcast;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // forward to matovu001@github once you're done.
    AirplaneBroadcastReceiver mAirplaneBroadcastReceiver = new AirplaneBroadcastReceiver();
    ChargingBroadcastReceiver mChargingBroadcastReceiver = new ChargingBroadcastReceiver();
    WifiBroadcastReceiver mWifiBroadcastReceiver = new WifiBroadcastReceiver();

    public static TextView airplaneText;
    public static TextView chargingText;
    public static TextView wifiText;
    public static ImageView airplaneImg;
    public static ImageView chargingImg;
    public static ImageView wifiImg;
    public static boolean airplaneActive = false;
    public static boolean chargingActive = false;
    public static boolean wifiActive = false;
    public static int activeResult = 0;
    public static ConstraintLayout layout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        airplaneText = findViewById(R.id.textViewAirplane);
        chargingText = findViewById(R.id.textViewCharger);
        wifiText = findViewById(R.id.textViewWifi);
        airplaneImg = findViewById(R.id.imageViewAirplane);
        chargingImg = findViewById(R.id.imageViewCharger);
        wifiImg = findViewById(R.id.imageViewWifi);
        layout = findViewById(R.id.main);

        IntentFilter airplaneFilter = new IntentFilter();
        airplaneFilter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        IntentFilter chargingFilter = new IntentFilter();
        chargingFilter.addAction(Intent.ACTION_POWER_CONNECTED);
        chargingFilter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        IntentFilter wifiFilter = new IntentFilter();
        wifiFilter.addAction(WifiManager.WIFI_STATE_CHANGED_ACTION);


        registerReceiver(mAirplaneBroadcastReceiver,airplaneFilter);
        registerReceiver(mChargingBroadcastReceiver,chargingFilter);
        registerReceiver(mWifiBroadcastReceiver,wifiFilter);

        colorUpdates();
    }

    public static void colorUpdates() {
        if (activeResult == 0) {
            layout.setBackgroundColor(android.graphics.Color.rgb(242,93,82));
        }
        else if (activeResult == 1) {
            layout.setBackgroundColor(android.graphics.Color.rgb(255,221,87));
        }
        else {
            layout.setBackgroundColor(android.graphics.Color.rgb(90,200,90));
        }
    }
}