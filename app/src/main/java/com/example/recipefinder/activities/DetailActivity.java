package com.example.recipefinder.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.recipefinder.R;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView img = findViewById(R.id.img);
        ImageView btnBack = findViewById(R.id.btnBack);

        TextView title = findViewById(R.id.title);
        TextView ingredients = findViewById(R.id.ingredients);
        TextView notes = findViewById(R.id.notes);

        title.setText(getIntent().getStringExtra("name"));
        ingredients.setText(getIntent().getStringExtra("ing"));
        notes.setText(getIntent().getStringExtra("notes"));

        Glide.with(this)
                .load(getIntent().getIntExtra("img",0))
                .into(img);

        // ⭐ BACK BUTTON
        btnBack.setOnClickListener(v -> finish());
    }
}
