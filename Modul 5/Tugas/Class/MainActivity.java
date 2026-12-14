package com.example.intentpraktikum;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_NAMA = "EXTRA_NAMA";
    public static final String EXTRA_NIM = "EXTRA_NIM";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas);

        EditText etNama = findViewById(R.id.etNamaIntent);
        EditText etNim = findViewById(R.id.etNimIntent);
        Button btnOpenSecond = findViewById(R.id.btnOpenSecond);
        Button btnOpenBrowser = findViewById(R.id.btnOpenBrowser);
        Button btnShare = findViewById(R.id.btnShareProfil);

        etNama.setText("MUHAMMAD WAHYUE NESAPUTRO");
        etNim.setText("2305101143");

        btnOpenSecond.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra(EXTRA_NAMA, etNama.getText().toString().trim());
            intent.putExtra(EXTRA_NIM, etNim.getText().toString().trim());
            startActivity(intent);
        });

        btnOpenBrowser.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.unipma.ac.id"));
            startActivity(intent);
        });

        btnShare.setOnClickListener(v -> {
            String teks = "Mahasiswa: " + etNama.getText().toString() + " (" + etNim.getText().toString() + ")";
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, teks);
            startActivity(Intent.createChooser(shareIntent, "Bagikan Profil"));
        });
    }
}
