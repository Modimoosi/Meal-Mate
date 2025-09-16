package com.modkgosiemangapps.mealmate;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MealDetailFragment extends Fragment {

    private String mealImageUrl;
    private String mealName;
    private String mealIngredients;
    private String mealInstructions;

    public static MealDetailFragment newInstance(String mealImageUrl, String mealName, String mealIngredients, String mealInstructions) {
        MealDetailFragment fragment = new MealDetailFragment();
        Bundle args = new Bundle();
        args.putString("meal_image_url", mealImageUrl);
        args.putString("meal_name", mealName);
        args.putString("meal_ingredients", mealIngredients);
        args.putString("meal_instructions", mealInstructions);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_meal_detail, container, false);

        // Get data from arguments
        if (getArguments() != null) {
            mealImageUrl = getArguments().getString("meal_image_url");
            mealName = getArguments().getString("meal_name");
            mealIngredients = getArguments().getString("meal_ingredients");
            mealInstructions = getArguments().getString("meal_instructions");
        }

        // Bind views
        ImageView mealImage = view.findViewById(R.id.meal_detail_image);
        TextView ingredientsLabel = view.findViewById(R.id.meal_detail_ingredients_label);
        TextView ingredients = view.findViewById(R.id.meal_detail_ingredients);
        TextView instructionsLabel = view.findViewById(R.id.meal_detail_instructions_label);
        TextView instructions = view.findViewById(R.id.meal_detail_instructions);

        // Set data into views
        if (mealImageUrl != null) {
            Picasso.get()
                    .load(mealImageUrl)
                    .placeholder(R.drawable.default_image) // Optional placeholder image
                    .into(mealImage);
        }

        ingredientsLabel.setText("Ingredients");
        ingredients.setText(mealIngredients);
        instructionsLabel.setText("Instructions");
        instructions.setText(mealInstructions);

        return view;
    }
}
