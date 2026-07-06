package com.laundryku.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.laundryku.MainActivity;
import com.laundryku.R;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Validasi sederhana: input tidak boleh kosong
            if (!username.isEmpty() && !password.isEmpty()) {
                // Pindah dari LoginActivity ke MainActivity
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);

                // Menutup LoginActivity agar ketika user klik 'back' di HP tidak kembali ke halaman login
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "Username dan Password wajib diisi!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}