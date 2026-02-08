package com.example.recipefinder.models;

public class Recipe {

    String name;
    String ingredients;
    String notes;
    int image;

    public Recipe(String name, String ingredients, String notes, int image) {
        this.name = name;
        this.ingredients = ingredients;
        this.notes = notes;
        this.image = image;
    }

    public String getName() { return name; }
    public String getIngredients() { return ingredients; }
    public String getNotes() { return notes; }
    public int getImage() { return image; }
}
