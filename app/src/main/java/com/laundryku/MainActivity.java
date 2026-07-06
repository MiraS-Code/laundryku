package com.laundryku;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.laundryku.ui.HomeFragment;
import com.laundryku.ui.PesananFragment;
import com.laundryku.ui.ProfilFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // 1. Set halaman pertama kali terbuka adalah HomeFragment
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        }

        // 2. Logika perpindahan halaman saat Bottom Nav diklik
        bottomNav.setOnNavigationItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            // Samakan ID ini dengan yang ada di res/menu/bottom_nav_menu.xml
            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (item.getItemId() == R.id.nav_pesanan) {
                selectedFragment = new PesananFragment();
            } else if (item.getItemId() == R.id.nav_profil) {
                selectedFragment = new ProfilFragment();
            }

            // Eksekusi pergantian fragment di dalam container
            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }

            return true;
        });
    }
}