package com.modkgosiemangapps.mealmate.Models;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.modkgosiemangapps.mealmate.Listinar.RecipeClickListener;
import com.modkgosiemangapps.mealmate.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class RandomRecipeAdpter extends RecyclerView.Adapter<RandomRecipeViewHolder> {

    Context context;
    List<Recipe> list;
    RecipeClickListener listener;

    public RandomRecipeAdpter(Context context, List<Recipe> list, RecipeClickListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RandomRecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RandomRecipeViewHolder(LayoutInflater.from(context).inflate(R.layout.list_random_recipe, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull RandomRecipeViewHolder holder, int position) {
holder.textView_tittle.setText(list.get(position).title);
holder.textView_tittle.setSelected(true);
holder.textView_likes.setText(list.get(position).aggregateLikes+" Likes");
holder.textView_servings.setText(list.get(position).servings+" Servings");
holder.textView_time.setText(list.get(position).readyInMinutes+ "Minutes");
        Picasso.get().load(list.get(position).image).into(holder.imageView_food);

        holder.random_List_Container.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                listener.oRecipeClick(String.valueOf(list.get(holder.getAdapterPosition()).id));
            }
        });






    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}

class RandomRecipeViewHolder extends RecyclerView.ViewHolder {

    CardView random_List_Container;
    TextView textView_tittle, textView_servings, textView_likes, textView_time;
    ImageView imageView_food;



    public RandomRecipeViewHolder(@NonNull View itemView) {
    super(itemView);

        random_List_Container = itemView.findViewById(R.id.random_List_Container);
        textView_tittle = itemView.findViewById(R.id.texView_tittle);
        textView_servings = itemView.findViewById(R.id.texView_servings);
        textView_likes= itemView.findViewById(R.id.texView_likes);
        textView_time = itemView.findViewById(R.id.texView_time);
        imageView_food = itemView.findViewById(R.id.imageView_food);
    }
}