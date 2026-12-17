package com.example.navigation_and_menus.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.navigation_and_menus.R;
import com.example.navigation_and_menus.data.TechItem;

import java.util.ArrayList;
import java.util.List;

public class CarouselAdapter extends RecyclerView.Adapter<CarouselAdapter.CarouselViewHolder> {

    public interface OnCarouselClickListener {
        void onCarouselItemClick(TechItem item);
    }

    private List<TechItem> items = new ArrayList<>();
    private final OnCarouselClickListener listener;

    public CarouselAdapter(OnCarouselClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<TechItem> items) {
        this.items = items != null ? items : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CarouselViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tech_carousel, parent, false);
        return new CarouselViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarouselViewHolder holder, int position) {
        TechItem item = items.get(position);
        holder.bind(item, listener);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class CarouselViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imgIcon;
        private final TextView tvTitle;
        private final TextView tvCategory;

        public CarouselViewHolder(@NonNull View itemView) {
            super(itemView);
            imgIcon = itemView.findViewById(R.id.img_carousel_icon);
            tvTitle = itemView.findViewById(R.id.tv_carousel_title);
            tvCategory = itemView.findViewById(R.id.tv_carousel_category);
        }

        public void bind(TechItem item, OnCarouselClickListener listener) {
            tvTitle.setText(item.getTitle());
            tvCategory.setText(item.getCategory());

            int iconRes = R.drawable.ic_code;
            if ("Frameworks".equalsIgnoreCase(item.getCategory())) {
                iconRes = R.drawable.ic_layers;
            } else if ("Databases".equalsIgnoreCase(item.getCategory())) {
                iconRes = R.drawable.ic_database;
            }
            imgIcon.setImageResource(iconRes);

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onCarouselItemClick(item);
            });
        }
    }
}
