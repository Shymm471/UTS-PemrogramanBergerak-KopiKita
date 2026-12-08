package com.example.kopikita;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class BerandaFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        TextView tvBannerInfo = view.findViewById(R.id.tvBannerInfo);
        Button btnKatalog = view.findViewById(R.id.btnFiturKatalog);
        Button btnKelolaMenu = view.findViewById(R.id.btnFiturKelolaMenu);
        Button btnLaporan = view.findViewById(R.id.btnFiturLaporan);

        boolean isAdmin = MainActivity.currentStatus.equalsIgnoreCase("Admin");

        if (isAdmin) {
            tvBannerInfo.setText("Mode ADMIN: Anda memiliki akses penuh ke seluruh fitur KopiKita.");
        } else {
            tvBannerInfo.setText("Mode USER: Anda hanya dapat mengakses katalog menu & pesanan.");
        }

        // Fitur 1: Bisa diakses semua
        btnKatalog.setOnClickListener(v ->
                Toast.makeText(getActivity(), "Menu: Es Kopi Susu (18k), Latte (22k), Matcha (24k)", Toast.LENGTH_LONG).show());

        // Fitur 2: Khusus Admin
        btnKelolaMenu.setOnClickListener(v -> {
            if (isAdmin) {
                Toast.makeText(getActivity(), "Akses Diterima: Membuka halaman Kelola Menu...", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getActivity(), "Akses Ditolak! Fitur ini khusus Admin.", Toast.LENGTH_SHORT).show();
            }
        });

        // Fitur 3: Khusus Admin
        btnLaporan.setOnClickListener(v -> {
            if (isAdmin) {
                Toast.makeText(getActivity(), "Laporan Hari Ini: 120 Pesanan | Omzet Rp 2.450.000", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getActivity(), "Akses Ditolak! Fitur ini khusus Admin.", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
