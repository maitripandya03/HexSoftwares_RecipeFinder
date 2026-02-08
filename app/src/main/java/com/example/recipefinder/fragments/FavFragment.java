package com.example.recipefinder.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;

import com.example.recipefinder.R;
import com.example.recipefinder.adapters.RecipeAdapter;
import com.example.recipefinder.models.Recipe;

import java.util.*;

public class FavFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        SharedPreferences sp =
                getContext().getSharedPreferences("fav", Context.MODE_PRIVATE);

        Map<String, ?> all = sp.getAll();

        List<Recipe> list = new ArrayList<>();

        for (String key : all.keySet()) {

            if (key.endsWith("_name")) {

                String base = key.replace("_name", "");

                String name = sp.getString(base + "_name", "");
                String ing = sp.getString(base + "_ing", "");
                String notes = sp.getString(base + "_notes", "");   // ⭐ NEW
                int img = sp.getInt(base + "_img", 0);

                list.add(new Recipe(name, ing, notes, img)); // ⭐ 4 params
            }
        }

        recyclerView.setAdapter(new RecipeAdapter(getContext(), list));

        return view;
    }
}
