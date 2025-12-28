package com.example.a2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ScreenReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        Toast.makeText(context, "Receiver اجرا شد", Toast.LENGTH_SHORT).show();

        String action = intent.getAction();
        String type = "";

        if (Intent.ACTION_SCREEN_ON.equals(action))
            type = "SCREEN_ON";
        else if (Intent.ACTION_SCREEN_OFF.equals(action))
            type = "SCREEN_OFF";
        else if (Intent.ACTION_USER_PRESENT.equals(action))
            type = "USER_PRESENT";

        String time = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss",
                Locale.getDefault()).format(new Date());

        AppDatabase.getInstance(context)
                .logDao()
                .insert(new LogEntity(type, time));
    }
    }
