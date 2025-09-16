package com.modkgosiemangapps.mealmate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.modkgosiemangapps.mealmate.Models.ExtendedIngredient;
import com.squareup.picasso.Picasso;

import java.util.List;


public class IngridientsAdapter extends RecyclerView.Adapter<IngridientsViewHolder>{

    Context context;
    List<ExtendedIngredient> list;

    public IngridientsAdapter(Context context, List<ExtendedIngredient> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public IngridientsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new IngridientsViewHolder(LayoutInflater.from(context).inflate(R.layout.list_meak_ingredients, parent, false));

    }

    @Override
    public void onBindViewHolder(@NonNull IngridientsViewHolder holder, int position) {
holder.textView_ingredients_name.setText(list.get(position).name);
holder.textView_ingredients_name.setSelected(true);
holder.textView_ingredients_quantity.setText(list.get(position).original);
        holder.textView_ingredients_quantity.setSelected(true);
        Picasso.get().load("https://spoonacular.con/cdn/ingredients_100x100/"+list.get(position).image).into(holder.imageView_ingredients);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}

class IngridientsViewHolder extends RecyclerView.ViewHolder {
    TextView textView_ingredients_quantity,  textView_ingredients_name;
    ImageView imageView_ingredients;


    public IngridientsViewHolder(@NonNull View itemView) {
        super(itemView);

        textView_ingredients_quantity = itemView.findViewById(R.id.textView_ingredients_quantity);
        textView_ingredients_name = itemView.findViewById(R.id.textView_ingredients_name);
        imageView_ingredients = itemView.findViewById(R.id.imageView_ingredients);


    }
}
