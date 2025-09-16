package com.modkgosiemangapps.mealmate;


import com.modkgosiemangapps.mealmate.Listinar.RecipeClickListener;

public abstract class BaseRecipeClickListener implements RecipeClickListener {
    @Override
    public void didError(String message) {
        // Default behavior
    }
}
