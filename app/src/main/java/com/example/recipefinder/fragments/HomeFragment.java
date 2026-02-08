package com.example.recipefinder.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recipefinder.R;
import com.example.recipefinder.adapters.RecipeAdapter;
import com.example.recipefinder.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    RecyclerView recyclerView;
    EditText etSearch;

    List<Recipe> allList = new ArrayList<>();
    List<Recipe> filteredList = new ArrayList<>();
    RecipeAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        etSearch = view.findViewById(R.id.etSearch);

        // ⭐ Layout manager
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // ⭐ Smooth scrolling improvement
        recyclerView.setHasFixedSize(true);

        // ===============================
        // ADD ALL RECIPES HERE
        // ===============================

        allList.add(new Recipe(
                "Pizza",
                "Cheese • Tomato • Onion • Capsicum • Olives • Sauce • Herbs",
                "1. Prepare dough\n2. Roll base\n3. Spread sauce\n4. Add veggies\n5. Add cheese\n6. Bake 15 min\n7. Slice & serve 🍕",
                R.drawable.pizza));

        allList.add(new Recipe(
                "Pasta",
                "Pasta • Tomato Sauce • Garlic • Cheese • Herbs • Olive Oil",
                "1. Boil pasta\n2. Heat oil\n3. Add garlic\n4. Add sauce\n5. Mix pasta\n6. Add cheese\n7. Serve hot 🍝",
                R.drawable.pasta));

        allList.add(new Recipe(
                "Burger",
                "Bun • Patty • Lettuce • Onion • Mayo • Cheese • Ketchup",
                "1. Toast buns\n2. Fry patty\n3. Melt cheese\n4. Add lettuce\n5. Add sauces\n6. Assemble\n7. Serve hot 🍔",
                R.drawable.burger));

        allList.add(new Recipe(
                "Sandwich",
                "Bread • Cheese • Tomato • Cucumber • Butter • Sauce",
                "1. Toast bread\n2. Spread butter\n3. Add veggies\n4. Add cheese\n5. Add sauce\n6. Grill\n7. Cut & serve 🥪",
                R.drawable.sandwich));

        allList.add(new Recipe(
                "Coffee",
                "Beans • Milk • Sugar • Cocoa • Cream",
                "1. Boil milk\n2. Add coffee\n3. Add sugar\n4. Stir well\n5. Add cream\n6. Garnish\n7. Serve ☕",
                R.drawable.coffee));


        allList.add(new Recipe(
                "Matcha",
                "Matcha Powder • Milk • Honey • Ice • Mint",
                "1. Mix powder\n2. Add hot water\n3. Stir smooth\n4. Add milk\n5. Add honey\n6. Add ice\n7. Serve 🍵",
                R.drawable.matcha));


        allList.add(new Recipe(
                "Tea",
                "Tea Leaves • Water • Lemon • Ginger • Sugar",
                "1. Boil water\n2. Add leaves\n3. Add ginger\n4. Simmer\n5. Add sugar\n6. Add lemon\n7. Serve hot 🍵",
                R.drawable.tea));

        // ===============================

        filteredList.addAll(allList);

        adapter = new RecipeAdapter(getContext(), filteredList);
        recyclerView.setAdapter(adapter);

        // 🔍 Search filter
        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                filter(s.toString());
            }

            @Override public void beforeTextChanged(CharSequence s,int a,int b,int c){}
            @Override public void onTextChanged(CharSequence s,int a,int b,int c){}
        });

        return view;
    }

    private void filter(String text){

        filteredList.clear();

        for (Recipe r : allList) {

            if (r.getName().toLowerCase().contains(text.toLowerCase()) ||
                    r.getIngredients().toLowerCase().contains(text.toLowerCase())) {

                filteredList.add(r);
            }
        }

        adapter.notifyDataSetChanged();
    }
}
