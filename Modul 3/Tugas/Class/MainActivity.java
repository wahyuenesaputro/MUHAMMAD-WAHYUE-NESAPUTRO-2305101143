package com.example.praktikum3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas);

        EditText etNama = findViewById(R.id.etNamaTugas);
        EditText etNim = findViewById(R.id.etNimTugas);
        Button btnSimpan = findViewById(R.id.btnSimpanTugas);
        GridView gridView = findViewById(R.id.grid_view);

        etNama.setText("MUHAMMAD WAHYUE NESAPUTRO");
        etNim.setText("2305101143");

        gridView.setAdapter(new ImageAdapter(this));
        gridView.setOnItemClickListener((parent, view, position, id) -> {
            new AlertDialog.Builder(this)
                    .setTitle("Detail Gambar")
                    .setMessage("Anda memilih asset pic_" + (position + 1) + " pada indeks " + position)
                    .setPositiveButton("Tutup", null)
                    .show();
        });

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String nim = etNim.getText().toString().trim();
            Toast.makeText(this, "Terverifikasi: " + nama + " (" + nim + ")", Toast.LENGTH_SHORT).show();
        });
    }
}
