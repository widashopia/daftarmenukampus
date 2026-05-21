package com.example.daftarmenukampus;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_home);

            // Menampilkan HomeFragment pertama kali
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new HomeFragment())
                    .commit();

            Button btnNavHome = findViewById(R.id.btnNavHome);
            Button btnNavProfile = findViewById(R.id.btnNavProfile);

            // Logika sederhana untuk ganti Fragment (bisa kamu tambahkan ProfileFragment nanti)
            btnNavHome.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, new HomeFragment())
                            .commit();
                }
            });
        }
}
