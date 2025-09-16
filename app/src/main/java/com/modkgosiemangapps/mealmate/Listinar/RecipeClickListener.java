package com.modkgosiemangapps.mealmate.Listinar;


import com.modkgosiemangapps.mealmate.Models.RecipeDetailsResponse;

public interface RecipeClickListener {


    void didFetch(RecipeDetailsResponse response, String message);

    void didError(String message);

    void oRecipeClick(String id);
}
