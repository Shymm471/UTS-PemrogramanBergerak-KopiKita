package com.example.kopikita;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsername = findViewById(R.id.etLoginUsername);
        EditText etPassword = findViewById(R.id.etLoginPassword);
        Spinner spinnerStatus = findViewById(R.id.spinnerLoginStatus);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnReset = findViewById(R.id.btnReset);
        TextView tvKeRegister = findViewById(R.id.tvKeRegister);

        // Isi pilihan Spinner: User atau Admin
        String[] daftarStatus = {"User", "Admin"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, daftarStatus);
        spinnerStatus.setAdapter(adapter);

        // Tombol Login
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String status = spinnerStatus.getSelectedItem().toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username dan Password wajib diisi!", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                intent.putExtra("USERNAME", username);
                intent.putExtra("STATUS", status);
                startActivity(intent);
                finish();
            }
        });

        // Tombol Reset
        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spinnerStatus.setSelection(0);
            Toast.makeText(this, "Form direset", Toast.LENGTH_SHORT).show();
        });

        // Link ke Halaman Register
        tvKeRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }
}
