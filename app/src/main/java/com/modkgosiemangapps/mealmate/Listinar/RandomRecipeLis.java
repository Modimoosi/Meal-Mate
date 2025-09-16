package com.modkgosiemangapps.mealmate.Listinar;

import com.modkgosiemangapps.mealmate.Models.RandomRecipeApiRes;


public interface RandomRecipeLis {
    void didfetch(RandomRecipeApiRes response, String message);
    void didError(String message);
}
