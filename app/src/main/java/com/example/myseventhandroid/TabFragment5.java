package com.example.myseventhandroid;

import android.os.Bundle;
import androidx.fragment.app.Fragment; // gunakan AndroidX
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class TabFragment5 extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.tab_fragment_5, container, false);
    }
}