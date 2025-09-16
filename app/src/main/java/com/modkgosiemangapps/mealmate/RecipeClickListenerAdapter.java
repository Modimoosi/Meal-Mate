package com.modkgosiemangapps.mealmate;

import com.modkgosiemangapps.mealmate.Listinar.RecipeClickListener;
import com.modkgosiemangapps.mealmate.Listinar.RecipeDetailslistener;
import com.modkgosiemangapps.mealmate.Models.RecipeDetailsResponse;


public class RecipeClickListenerAdapter implements RecipeClickListener {
    private final RecipeDetailslistener delegate;

    public RecipeClickListenerAdapter(RecipeDetailslistener delegate) {
        this.delegate = delegate;
    }

    @Override
    public void didFetch(RecipeDetailsResponse response, String message) {
        delegate.didFetch(response, message);
    }

    @Override
    public void didError(String message) {
        delegate.didError(message);
    }

    @Override
    public void oRecipeClick(String id) {

    }
}
