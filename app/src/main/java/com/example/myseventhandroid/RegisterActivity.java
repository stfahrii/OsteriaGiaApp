package com.example.myseventhandroid;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText nama, email, password;
    Button btnRegister;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        sp = getSharedPreferences("USER_DATA", MODE_PRIVATE);

        nama = findViewById(R.id.etNama);
        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            sp.edit()
                    .putString("nama", nama.getText().toString())
                    .putString("email", email.getText().toString())
                    .putString("password", password.getText().toString())
                    .apply();

            Toast.makeText(this,
                    "Register berhasil",
                    Toast.LENGTH_SHORT).show();

            finish();

        });

    }
}