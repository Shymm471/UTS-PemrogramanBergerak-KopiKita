package com.example.kopikita;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    public static String currentUsername = "User";
    public static String currentStatus = "User";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvHaloUser = findViewById(R.id.tvHaloUser);
        TextView tvStatusUser = findViewById(R.id.tvStatusUser);
        Button btnLogout = findViewById(R.id.btnLogout);
        Button btnNavBeranda = findViewById(R.id.btnNavBeranda);
        Button btnNavPesanan = findViewById(R.id.btnNavPesanan);
        Button btnNavProfil = findViewById(R.id.btnNavProfil);

        String user = getIntent().getStringExtra("USERNAME");
        String status = getIntent().getStringExtra("STATUS");
        if (user != null) currentUsername = user;
        if (status != null) currentStatus = status;

        tvHaloUser.setText("Halo, " + currentUsername);
        tvStatusUser.setText("Status: " + currentStatus);

        gantiFragment(new BerandaFragment());

        btnNavBeranda.setOnClickListener(v -> gantiFragment(new BerandaFragment()));
        btnNavPesanan.setOnClickListener(v -> gantiFragment(new PesananFragment()));
        btnNavProfil.setOnClickListener(v -> gantiFragment(new ProfilFragment()));

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Berhasil Logout", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void gantiFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
