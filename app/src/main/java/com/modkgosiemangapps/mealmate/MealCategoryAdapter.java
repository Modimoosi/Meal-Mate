package com.modkgosiemangapps.mealmate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MealCategoryAdapter extends RecyclerView.Adapter<MealCategoryAdapter.MealViewHolder> {

    private List<MealCategory> mealList;
    private OnItemClickListener listener;

    // Constructor with listener
    public MealCategoryAdapter(List<MealCategory> mealList, OnItemClickListener listener) {
        this.mealList = mealList;
        this.listener = listener;
    }

    // Constructor without listener
    public MealCategoryAdapter(List<MealCategory> mealList) {
        this.mealList = mealList;
        this.listener = null; // No click handling
    }

    // Interface for item click listener
    public interface OnItemClickListener {
        void onItemClick(MealCategory mealCategory);
    }

    // ViewHolder class
    public static class MealViewHolder extends RecyclerView.ViewHolder {
        ImageView mealImage;
        TextView mealName;

        public MealViewHolder(@NonNull View itemView) {
            super(itemView);
            mealImage = itemView.findViewById(R.id.mealImage);
            mealName = itemView.findViewById(R.id.mealName);
        }

        public void bind(final MealCategory mealCategory, final OnItemClickListener listener) {
            mealName.setText(mealCategory.getName());
            mealImage.setImageResource(mealCategory.getImageResId());
            if (listener != null) {
                itemView.setOnClickListener(view -> listener.onItemClick(mealCategory));
            } else {
                itemView.setOnClickListener(null); // Disable clicks
            }
        }
    }

    @NonNull
    @Override
    public MealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.meal_category_item, parent, false);
        return new MealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MealViewHolder holder, int position) {
        MealCategory mealCategory = mealList.get(position);
        holder.bind(mealCategory, listener);
    }

    @Override
    public int getItemCount() {
        return mealList.size();
    }
}
