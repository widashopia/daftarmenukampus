package com.example.daftarmenukampus;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView tvDetailNama = findViewById(R.id.tvDetailNama);
        TextView tvDetailHarga = findViewById(R.id.tvDetailHarga);
        Button btnKembali = findViewById(R.id.btnKembali);

        // Menangkap data yang dikirim dari Intent di HomeFragment
        Intent intent = getIntent();
        if (intent != null) {
            String namaMenu = intent.getStringExtra("NAMA_MENU");
            String hargaMenu = intent.getStringExtra("HARGA_MENU");

            tvDetailNama.setText(namaMenu);
            tvDetailHarga.setText(hargaMenu);
        }

        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Menutup halaman detail dan kembali ke halaman sebelumnya
            }
        });
    }
}
