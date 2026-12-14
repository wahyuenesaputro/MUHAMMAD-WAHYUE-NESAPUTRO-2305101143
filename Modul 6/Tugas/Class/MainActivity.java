package com.example.fragmentapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {
    private TextView tvStackCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas);

        tvStackCount = findViewById(R.id.tvStackCount);
        FragmentManager fm = getSupportFragmentManager();

        fm.addOnBackStackChangedListener(() ->
                tvStackCount.setText("BackStack Depth: " + fm.getBackStackEntryCount())
        );

        if (savedInstanceState == null) {
            fm.beginTransaction().replace(R.id.fragment_container, new FirstFragment()).commit();
        }

        findViewById(R.id.navFrag1).setOnClickListener(v -> navigateTo(new FirstFragment()));
        findViewById(R.id.navFrag2).setOnClickListener(v -> navigateTo(new SecondFragment()));
        findViewById(R.id.navFrag3).setOnClickListener(v -> navigateTo(new ThirdFragment()));
        findViewById(R.id.navFrag4).setOnClickListener(v -> navigateTo(new FourthFragment()));

        Button btnPop = findViewById(R.id.btnPopBack);
        btnPop.setOnClickListener(v -> {
            if (fm.getBackStackEntryCount() > 0) fm.popBackStack();
        });
    }

    private void navigateTo(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
