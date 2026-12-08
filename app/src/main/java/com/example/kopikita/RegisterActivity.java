package com.example.kopikita;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etNama = findViewById(R.id.etRegNama);
        EditText etUsername = findViewById(R.id.etRegUsername);
        EditText etPassword = findViewById(R.id.etRegPassword);
        Spinner spinnerStatus = findViewById(R.id.spinnerRegStatus);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvKeLogin = findViewById(R.id.tvKeLogin);

        String[] daftarStatus = {"User", "Admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, daftarStatus);
        spinnerStatus.setAdapter(adapter);

        btnRegister.setOnClickListener(v -> {
            if (etNama.getText().toString().isEmpty() || etUsername.getText().toString().isEmpty() || etPassword.getText().toString().isEmpty()) {
                Toast.makeText(this, "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Registrasi berhasil! Silakan Login.", Toast.LENGTH_SHORT).show();
                finish(); // Kembali ke halaman Login
            }
        });

        tvKeLogin.setOnClickListener(v -> finish());
    }
}
