package com.example.intentpraktikum;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second_tugas);

        TextView txtSecond = findViewById(R.id.txtSecond);
        Button btnBack = findViewById(R.id.btnBackMain);

        String nama = getIntent().getStringExtra(MainActivity.EXTRA_NAMA);
        String nim = getIntent().getStringExtra(MainActivity.EXTRA_NIM);
        txtSecond.setText("Halo, " + (nama != null ? nama : "-") + "\nNIM: " + (nim != null ? nim : "-"));

        btnBack.setOnClickListener(v -> finish());
    }
}
