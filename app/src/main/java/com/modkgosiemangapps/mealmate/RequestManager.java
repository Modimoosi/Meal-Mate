package com.modkgosiemangapps.mealmate;

import android.content.Context;
import android.util.Log;

import com.modkgosiemangapps.mealmate.Listinar.RandomRecipeLis;
import com.modkgosiemangapps.mealmate.Listinar.RecipeClickListener;
import com.modkgosiemangapps.mealmate.Models.RandomRecipeApiRes;
import com.modkgosiemangapps.mealmate.Models.RecipeDetailsResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public class RequestManager {

    Context context;

    Retrofit retrofit = new Retrofit.Builder()
            .baseUrl("https://api.spoonacular.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    public RequestManager(Context context) {
        this.context = context;
    }

    public void getRandomRecipes(RandomRecipeLis listener){
        CallRandomRecipes callRandomRecipes = retrofit.create(CallRandomRecipes.class);
        Call<RandomRecipeApiRes> call = callRandomRecipes.callRandomRecipe(
                context.getString(R.string.api_key),
                "10"
        );
        call.enqueue(new Callback<RandomRecipeApiRes>() {
            @Override
            public void onResponse(Call<RandomRecipeApiRes> call, Response<RandomRecipeApiRes> response) {
                if (!response.isSuccessful()) {
                    // If the response is not successful
                    Log.e("API_ERROR", "Response unsuccessful: " + response.code() + " " + response.message());
                    listener.didError("Failed to fetch recipes: " + response.message());
                    return;
                }

                // Response is successful
                RandomRecipeApiRes apiResponse = response.body();
                if (apiResponse == null || apiResponse.recipes == null || apiResponse.recipes.isEmpty()) {
                    Log.w("API_RESPONSE", "No recipes found");
                    listener.didError("No recipes found");
                    return;
                }

                // Successfully fetch recipes
                Log.d("API_RESPONSE", "Recipes fetched: " + apiResponse.recipes.size());
                listener.didfetch(apiResponse, "Recipes fetched successfully");
            }

            @Override
            public void onFailure(Call<RandomRecipeApiRes> call, Throwable t) {
                Log.e("API_FAILURE", "Network error", t);
                listener.didError("Network error: " + t.getMessage());
            }
        });
    }


    public  void  getRecipeDetails(RecipeClickListener listener, int id){
CallRecipeDetails callRecipeDetails = retrofit.create(CallRecipeDetails.class);
Call<RecipeDetailsResponse> call = callRecipeDetails.callRecipeDetails(id, context.getString(R.string.api_key));
call.enqueue(new Callback<RecipeDetailsResponse>() {
    @Override
    public void onResponse(Call<RecipeDetailsResponse> call, Response<RecipeDetailsResponse> response) {
        if (!response.isSuccessful()){
            listener.didError(response.message());
            return;
        }
        listener.didFetch(response.body(), response.message());

    }

    @Override
    public void onFailure(Call<RecipeDetailsResponse> call, Throwable t) {
        listener.didError(t.getMessage());
    }
});
    }

    private interface CallRandomRecipes{
        @GET("recipes/random")
        Call<RandomRecipeApiRes> callRandomRecipe(
                @Query("apiKey") String apiKey,
                @Query("number") String number
        );
    }
    private  interface  CallRecipeDetails{
        @GET("recipes/{id}/information")
        Call<RecipeDetailsResponse> callRecipeDetails(
            @Path("id") int id,
                    @Query("apiKey") String apiKey
        );

    }

}