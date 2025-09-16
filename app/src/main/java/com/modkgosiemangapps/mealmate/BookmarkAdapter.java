package com.modkgosiemangapps.mealmate;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;
import java.util.List;


public class BookmarkAdapter extends RecyclerView.Adapter<BookmarkAdapter.BookmarkViewHolder> {

    private List<Meal> bookmarkList;

    public BookmarkAdapter(List<Meal> bookmarkList) {
        this.bookmarkList = bookmarkList;
    }

    @NonNull
    @Override
    public BookmarkViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.bookmark_item, parent, false);
        return new BookmarkViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookmarkViewHolder holder, int position) {
        Meal meal = bookmarkList.get(position);

        holder.mealName.setText(meal.getName());
        holder.mealDescription.setText("Ingredients: " + String.join(", ", meal.getIngredients()));
        Glide.with(holder.itemView.getContext())
                .load(meal.getPhotoUrl())
                .placeholder(R.drawable.ic_meal_placeholder)
                .into(holder.mealImage);

        holder.itemView.setOnClickListener(v -> {
            // Ensure you pass mealId to the next activity
            Intent intent = new Intent(holder.itemView.getContext(), CreatedMealDetailActivity.class);
            intent.putExtra("mealId", meal.getMealId());  // Pass the mealId
            intent.putExtra("mealName", meal.getName());
            intent.putExtra("ingredients", String.join(", ", meal.getIngredients()));
            intent.putExtra("instructions", meal.getInstructions());
            intent.putExtra("photoUrl", meal.getPhotoUrl());
            holder.itemView.getContext().startActivity(intent);
        });
    }


    @Override
    public int getItemCount() {
        return bookmarkList.size();
    }

    public static class BookmarkViewHolder extends RecyclerView.ViewHolder {
        TextView mealName, mealDescription;
        ImageView mealImage;

        public BookmarkViewHolder(@NonNull View itemView) {
            super(itemView);
            mealName = itemView.findViewById(R.id.bookmark_meal_name);
            mealDescription = itemView.findViewById(R.id.bookmark_meal_description);
            mealImage = itemView.findViewById(R.id.bookmark_meal_image);
        }
    }
}
