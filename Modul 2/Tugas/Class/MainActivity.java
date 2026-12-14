package com.example.praktikum2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tugas);

        EditText etCatatan = findViewById(R.id.entry);
        Button btnOk = findViewById(R.id.ok);
        Button btnCancel = findViewById(R.id.cancel);
        TextView tvStatus = findViewById(R.id.tvStatus);
        GridView gridView = findViewById(R.id.grid_view);

        gridView.setAdapter(new ImageAdapter(this));
        gridView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, "Memilih item galeri ke-" + (position + 1), Toast.LENGTH_SHORT).show()
        );

        btnOk.setOnClickListener(v -> {
            String teks = etCatatan.getText().toString().trim();
            if (!teks.isEmpty()) {
                tvStatus.setText("Catatan tersimpan: " + teks);
                Toast.makeText(this, "Input disimpan: " + teks, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Silakan isi input terlebih dahulu", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancel.setOnClickListener(v -> {
            etCatatan.setText("");
            tvStatus.setText("Input dibersihkan");
        });
    }
}
