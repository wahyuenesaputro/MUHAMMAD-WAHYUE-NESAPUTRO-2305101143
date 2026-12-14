package com.example.myactivityapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private static final String KEY_LOG = "saved_log";
    private static final String KEY_COUNT = "saved_count";

    private TextView tvCounter;
    private TextView tvLogOutput;
    private EditText etNote;
    private int eventCount = 0;
    private final StringBuilder logBuilder = new StringBuilder();

    private void recordEvent(String method) {
        eventCount++;
        Log.d(TAG, method + " called (#" + eventCount + ")");
        logBuilder.append("#").append(eventCount).append(" ").append(method).append("\n");
        if (tvCounter != null) tvCounter.setText("Total Transisi: " + eventCount);
        if (tvLogOutput != null) tvLogOutput.setText(logBuilder.toString());
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas);

        tvCounter = findViewById(R.id.tvCounter);
        tvLogOutput = findViewById(R.id.tvLogOutput);
        etNote = findViewById(R.id.etNote);

        if (savedInstanceState != null) {
            eventCount = savedInstanceState.getInt(KEY_COUNT, 0);
            logBuilder.append(savedInstanceState.getString(KEY_LOG, ""));
        }
        recordEvent("onCreate");
    }

    @Override
    protected void onStart() {
        super.onStart();
        recordEvent("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        recordEvent("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        recordEvent("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        recordEvent("onStop");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_COUNT, eventCount);
        outState.putString(KEY_LOG, logBuilder.toString());
        Log.d(TAG, "onSaveInstanceState preserved state");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy called");
    }
}
