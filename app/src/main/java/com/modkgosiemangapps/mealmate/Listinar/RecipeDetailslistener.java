package com.modkgosiemangapps.mealmate.Listinar;


import com.modkgosiemangapps.mealmate.Models.RecipeDetailsResponse;

public interface RecipeDetailslistener {

    void didFetch(RecipeDetailsResponse response, String message);
    void didError(String message);

}