package com.example.plant_shop_practice;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PlantAdapter extends RecyclerView.Adapter<PlantAdapter.PlantViewHolder> {

    private List<Plant> plantList;
    private Context context;
    private boolean isVertical;

    public PlantAdapter(Context context, List<Plant> plantList, boolean isVertical) {
        this.context = context;
        this.plantList = plantList;
        this.isVertical = isVertical;
    }

    @NonNull
    @Override
    public PlantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (isVertical) {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plant_vertical, parent, false);
        } else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plant, parent, false);
        }
        return new PlantViewHolder(view, isVertical);
    }

    @Override
    public void onBindViewHolder(@NonNull PlantViewHolder holder, int position) {
        Plant plant = plantList.get(position);

        holder.tvName.setText(plant.getName());
        holder.tvType.setText(plant.getType());
        holder.tvPrice.setText(plant.getPrice());
        holder.ivImage.setImageResource(plant.getImageResId());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("PLANT_NAME", plant.getName());
            intent.putExtra("PLANT_PRICE", plant.getPrice());
            intent.putExtra("PLANT_IMAGE", plant.getImageResId());
            intent.putExtra("PLANT_RATING", plant.getRating());
            intent.putExtra("PLANT_DESC", plant.getDescription());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return plantList.size();
    }

    public static class PlantViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvType, tvPrice;

        public PlantViewHolder(@NonNull View itemView, boolean isVertical) {
            super(itemView);
            if (isVertical) {
                ivImage = itemView.findViewById(R.id.ivPlantImageV);
                tvName = itemView.findViewById(R.id.tvPlantNameV);
                tvType = itemView.findViewById(R.id.tvPlantTypeV);
                tvPrice = itemView.findViewById(R.id.tvPlantPriceV);
            } else {
                ivImage = itemView.findViewById(R.id.ivPlantImage);
                tvName = itemView.findViewById(R.id.tvPlantName);
                tvType = itemView.findViewById(R.id.tvPlantType);
                tvPrice = itemView.findViewById(R.id.tvPlantPrice);
            }
        }
    }
}