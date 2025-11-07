package com.example.myseventhandroid;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // TabLayout
        TabLayout tabLayout = findViewById(R.id.tab_layout);
        tabLayout.setTabMode(TabLayout.MODE_SCROLLABLE);
        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);

        // Tambahkan tab
        tabLayout.addTab(tabLayout.newTab().setText("Home"));
        tabLayout.addTab(tabLayout.newTab().setText("Menu"));
        tabLayout.addTab(tabLayout.newTab().setText("Reservasi"));
        tabLayout.addTab(tabLayout.newTab().setText("Promo"));
        tabLayout.addTab(tabLayout.newTab().setText("Profil"));

        // ViewPager
        final ViewPager viewPager = findViewById(R.id.pager);
        final PagerAdapter adapter = new PagerAdapter(getSupportFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(adapter);

        // Sinkronisasi swipe ViewPager <-> TabLayout
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));

        // Listener untuk tebal + garis bawah
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());

                // Buat teks tab aktif jadi bold
                TextView textView = new TextView(MainActivity.this);
                textView.setText(tab.getText());
                textView.setTypeface(null, Typeface.BOLD);
                textView.setTextColor(Color.WHITE);
                textView.setTextSize(16);
                tab.setCustomView(textView);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                // Kembalikan normal saat tidak aktif
                TextView textView = new TextView(MainActivity.this);
                textView.setText(tab.getText());
                textView.setTypeface(null, Typeface.NORMAL);
                textView.setTextColor(Color.LTGRAY);
                textView.setTextSize(15);
                tab.setCustomView(textView);
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // Tidak perlu diubah
            }
        });

        // Set tab pertama (Home) langsung bold saat pertama kali buka
        TabLayout.Tab firstTab = tabLayout.getTabAt(0);
        if (firstTab != null) {
            TextView textView = new TextView(MainActivity.this);
            textView.setText(firstTab.getText());
            textView.setTypeface(null, Typeface.BOLD);
            textView.setTextColor(Color.WHITE);
            textView.setTextSize(16);
            firstTab.setCustomView(textView);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
