package com.example.recipefinder.adapters;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.recipefinder.R;
import com.example.recipefinder.activities.DetailActivity;
import com.example.recipefinder.models.Recipe;

import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.MyVH> {

    Context ctx;
    List<Recipe> list;

    public RecipeAdapter(Context ctx, List<Recipe> list) {
        this.ctx = ctx;
        this.list = list;
    }

    @Override
    public MyVH onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.item_recipe, parent, false);
        return new MyVH(v);
    }

    @Override
    public void onBindViewHolder(MyVH h, int position) {

        Recipe r = list.get(position);

        h.txtName.setText(r.getName());
        h.txtIngredients.setText(r.getIngredients());

        Glide.with(ctx)
                .load(r.getImage())
                .centerCrop()
                .into(h.imgFood);

        SharedPreferences sp = ctx.getSharedPreferences("fav", Context.MODE_PRIVATE);

        boolean isSaved = sp.contains(r.getName()+"_name");

        h.btnSave.setText(isSaved ? "💔 REMOVE" : "❤️ SAVE");

        // ⭐ TOGGLE SAVE / REMOVE
        h.btnSave.setOnClickListener(v -> {

            SharedPreferences.Editor editor = sp.edit();

            if(isSaved){
                editor.remove(r.getName()+"_name");
                editor.remove(r.getName()+"_ing");
                editor.remove(r.getName()+"_notes");
                editor.remove(r.getName()+"_img");

                Toast.makeText(ctx,"Removed ❌",Toast.LENGTH_SHORT).show();
            }
            else{
                editor.putString(r.getName()+"_name", r.getName());
                editor.putString(r.getName()+"_ing", r.getIngredients());
                editor.putString(r.getName()+"_notes", r.getNotes());
                editor.putInt(r.getName()+"_img", r.getImage());

                Toast.makeText(ctx,"Saved ❤️",Toast.LENGTH_SHORT).show();
            }

            editor.apply();
            notifyItemChanged(position);
        });

        // open detail
        h.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(ctx, DetailActivity.class);

            intent.putExtra("name", r.getName());
            intent.putExtra("ing", r.getIngredients());
            intent.putExtra("notes", r.getNotes());
            intent.putExtra("img", r.getImage());

            ctx.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class MyVH extends RecyclerView.ViewHolder {

        ImageView imgFood;
        TextView txtName, txtIngredients;
        Button btnSave;

        public MyVH(View v) {
            super(v);

            imgFood = v.findViewById(R.id.imgFood);
            txtName = v.findViewById(R.id.txtName);
            txtIngredients = v.findViewById(R.id.txtIngredients);
            btnSave = v.findViewById(R.id.btnSave);
        }
    }
}
