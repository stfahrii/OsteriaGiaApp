package com.example.myseventhandroid;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class TabFragment5 extends Fragment {

    private TextView tvNama, tvEmail;
    private Button btnLogout;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.tab_fragment_5,
                container,
                false
        );

        // Ambil komponen dari XML
        tvNama = view.findViewById(R.id.txtNamaUser);
        tvEmail = view.findViewById(R.id.txtEmailUser);
        btnLogout = view.findViewById(R.id.btnLogout);

        // Ambil data dari SharedPreferences
        SharedPreferences sp = requireActivity().getSharedPreferences(
                "USER_DATA",
                getActivity().MODE_PRIVATE
        );

        String nama = sp.getString("nama", "Guest");
        String email = sp.getString("email", "-");

        // Tampilkan ke profil
        tvNama.setText(nama);
        tvEmail.setText(email);

        // Logout
        btnLogout.setOnClickListener(v -> {

            sp.edit()
                    .putBoolean("isLogin", false)
                    .apply();

            Intent intent = new Intent(
                    getActivity(),
                    LoginActivity.class
            );

            startActivity(intent);

            requireActivity().finish();
        });

        return view;
    }
}