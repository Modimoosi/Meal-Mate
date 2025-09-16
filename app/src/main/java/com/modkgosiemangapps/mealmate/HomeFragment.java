package com.modkgosiemangapps.mealmate;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.modkgosiemangapps.mealmate.Listinar.RandomRecipeLis;
import com.modkgosiemangapps.mealmate.Listinar.RecipeClickListener;
import com.modkgosiemangapps.mealmate.Models.RandomRecipeAdpter;
import com.modkgosiemangapps.mealmate.Models.RandomRecipeApiRes;
import com.modkgosiemangapps.mealmate.Models.RecipeDetailsResponse;
import com.modkgosiemangapps.mealmate.R;
import com.modkgosiemangapps.mealmate.RecipeDetailsActivity;
import com.modkgosiemangapps.mealmate.RequestManager;

public class HomeFragment extends Fragment {

    ProgressDialog dialog;
    RequestManager manager;
    RandomRecipeAdpter randomRecipeAdpter;
    RecyclerView recyclerView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the fragment layout
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize the ProgressDialog with getContext()
        dialog = new ProgressDialog(getContext());
        dialog.setTitle("Loading...");

        // Initialize the manager and fetch data
        manager = new RequestManager(getContext());
        manager.getRandomRecipes(randomRecipeLis);

        dialog.show(); // Show the dialog while loading the data

        // Initialize RecyclerView after inflating the layout
        recyclerView = view.findViewById(R.id.recycler_random);

        return view;  // Return the inflated view
    }

    private final RandomRecipeLis randomRecipeLis = new RandomRecipeLis() {
        @Override
        public void didfetch(RandomRecipeApiRes response, String message) {
            // Set up RecyclerView and adapter
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 1));
            randomRecipeAdpter = new RandomRecipeAdpter(getContext(), response.recipes, recipeClickListener);
            recyclerView.setAdapter(randomRecipeAdpter);

            // Dismiss the progress dialog after setting the adapter
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
        }

        @Override
        public void didError(String message) {
            // Show error message and dismiss dialog
            Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
        }
    };

    private final RecipeClickListener recipeClickListener = new RecipeClickListener() {
        @Override
        public void oRecipeClick(String id) {
            // Start RecipeDetailsActivity with the selected recipe ID
            startActivity(new Intent(getContext(), RecipeDetailsActivity.class)
                    .putExtra("id", id));
        }

        @Override
        public void didError(String message) {
            // Handle error when clicking a recipe
            Toast.makeText(getContext(), "Error: " + message, Toast.LENGTH_SHORT).show();
        }

        @Override
        public void didFetch(RecipeDetailsResponse response, String message) {
            // Handle a successful fetch for recipe details
            Log.d("RecipeClickListener", "Fetched: " + message);
        }
    };
}
