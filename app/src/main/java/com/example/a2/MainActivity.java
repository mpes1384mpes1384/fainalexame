package com.example.a2;

import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    RecyclerView rv;
    AppDatabase db;


    ScreenReceiver screenReceiver;
    NetworkReceiver networkReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);
        loadData("ALL");

        findViewById(R.id.btnFilter).setOnClickListener(v -> showDialog());


        screenReceiver = new ScreenReceiver();
        IntentFilter screenFilter = new IntentFilter();
        screenFilter.addAction("android.intent.action.SCREEN_ON");
        screenFilter.addAction("android.intent.action.SCREEN_OFF");
        screenFilter.addAction("android.intent.action.USER_PRESENT");
        registerReceiver(screenReceiver, screenFilter);


        networkReceiver = new NetworkReceiver();
        IntentFilter networkFilter = new IntentFilter();
        networkFilter.addAction(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkReceiver, networkFilter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(screenReceiver);
        unregisterReceiver(networkReceiver);
    }

    void loadData(String filter) {
        if (filter.equals("ALL"))
            rv.setAdapter(new LogAdapter(db.logDao().getAll()));
        else
            rv.setAdapter(new LogAdapter(db.logDao().getFiltered(filter)));
    }

    void showDialog() {
        View v = getLayoutInflater().inflate(R.layout.dialog_filter, null);
        RadioGroup rg = v.findViewById(R.id.radioGroup);

        new AlertDialog.Builder(this)
                .setTitle("فیلتر گزارش‌ها")
                .setView(v)
                .setPositiveButton("اعمال", (d, w) -> {
                    int id = rg.getCheckedRadioButtonId();
                    if (id == R.id.rbOn) loadData("SCREEN_ON");
                    else if (id == R.id.rbOff) loadData("SCREEN_OFF");
                    else if (id == R.id.rbInternetConnected) loadData("INTERNET_CONNECTED");
                    else if (id == R.id.rbInternetDisconnected) loadData("INTERNET_DISCONNECTED");
                    else loadData("ALL");
                })
                .show();
    }
}
