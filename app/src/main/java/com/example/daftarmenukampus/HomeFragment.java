package com.example.daftarmenukampus;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {
    // Data dummy sederhana untuk ListView
    String[] daftarMenu = {"Nasi Goreng Spesial", "Mie Ayam Spesial", "Nasi Ayam Katsu"};
    String[] daftarHarga = {"Rp 15.000", "Rp 12.000", "Rp 20.000"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        ListView listViewMenu = view.findViewById(R.id.listViewMenu);

        // Adapter sederhana bawaan Android agar cepat
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getActivity(), android.R.layout.simple_list_item_1, daftarMenu);
        listViewMenu.setAdapter(adapter);

        // Syarat: Menggunakan intent untuk berpindah halaman dan MENGIRIM DATA
        listViewMenu.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(getActivity(), DetailActivity.class);

                // Mengirim data ke halaman Detail
                intent.putExtra("NAMA_MENU", daftarMenu[position]);
                intent.putExtra("HARGA_MENU", daftarHarga[position]);

                startActivity(intent);
            }
        });

        return view;
    }
}
