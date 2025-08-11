package com.example.telephony;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.widget.Toast;

public class CallReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Retrieve the call state from the incoming intent
        String state = intent.getStringExtra(TelephonyManager.EXTRA_STATE);

        // Check the call state and display a corresponding toast message
        if (state.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
            // The phone is currently ringing
            Toast.makeText(context, "Phone is ringing", Toast.LENGTH_LONG).show();
        }
        if (state.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
            // A call has been answered or is in progress
            Toast.makeText(context, "Call Answered", Toast.LENGTH_LONG).show();
        }
        if (state.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
            // The call has ended or is disconnected
            Toast.makeText(context, "Call disconnected", Toast.LENGTH_LONG).show();
        }
    }
}


