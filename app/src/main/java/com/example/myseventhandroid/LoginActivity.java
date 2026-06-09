package com.example.myseventhandroid;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button btnLogin;
    TextView btnRegister;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sp = getSharedPreferences("USER_DATA", MODE_PRIVATE);

        // Jika sudah login
        if (sp.getBoolean("isLogin", false)) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }

        setContentView(R.layout.activity_login);

        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.tvRegister);

        btnLogin.setOnClickListener(v -> {

            String inputEmail = email.getText().toString().trim();
            String inputPassword = password.getText().toString().trim();

            String savedEmail = sp.getString("email", "");
            String savedPassword = sp.getString("password", "");

            if (inputEmail.equals(savedEmail)
                    && inputPassword.equals(savedPassword)) {

                sp.edit()
                        .putBoolean("isLogin", true)
                        .apply();

                Toast.makeText(this,
                        "Login berhasil",
                        Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, MainActivity.class));
                finish();

            } else {

                Toast.makeText(this,
                        "Email atau Password salah",
                        Toast.LENGTH_SHORT).show();

            }

        });

        btnRegister.setOnClickListener(v -> {

            startActivity(
                    new Intent(this, RegisterActivity.class)
            );

        });

    }
}