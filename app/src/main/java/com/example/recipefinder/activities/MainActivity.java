package com.example.recipefinder.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.recipefinder.R;
import com.example.recipefinder.fragments.FavFragment;
import com.example.recipefinder.fragments.HomeFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    Fragment home = new HomeFragment();
    Fragment fav = new FavFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView nav = findViewById(R.id.bottomNav);

        load(home);

        nav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_home)
                load(home);
            else
                load(fav);

            return true;
        });
    }

    private void load(Fragment f) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frame, f)
                .commit();
    }
}
