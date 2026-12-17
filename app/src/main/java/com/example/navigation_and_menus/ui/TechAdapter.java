package com.example.navigation_and_menus.ui;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.navigation_and_menus.R;
import com.example.navigation_and_menus.data.TechItem;

import java.util.ArrayList;
import java.util.List;

public class TechAdapter extends RecyclerView.Adapter<TechAdapter.TechViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(TechItem item);
        void onFavoriteClick(TechItem item);
    }

    private List<TechItem> items = new ArrayList<>();
    private final boolean isGrid;
    private final OnItemClickListener clickListener;
    private int contextMenuPosition = -1;

    public TechAdapter(boolean isGrid, OnItemClickListener clickListener) {
        this.isGrid = isGrid;
        this.clickListener = clickListener;
    }

    public void setItems(List<TechItem> items) {
        this.items = items != null ? items : new ArrayList<>();
        notifyDataSetChanged();
    }

    public int getContextMenuPosition() {
        return contextMenuPosition;
    }

    public TechItem getItemAt(int position) {
        if (position >= 0 && position < items.size()) {
            return items.get(position);
        }
        return null;
    }

    @NonNull
    @Override
    public TechViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isGrid ? R.layout.item_tech_grid : R.layout.item_tech_list;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new TechViewHolder(view, isGrid);
    }

    @Override
    public void onBindViewHolder(@NonNull TechViewHolder holder, int position) {
        TechItem item = items.get(position);
        holder.bind(item, clickListener);

        holder.itemView.setOnLongClickListener(v -> {
            contextMenuPosition = holder.getBindingAdapterPosition();
            return false; // let context menu system handle context menu creation
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class TechViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {

        private final ImageView imgIcon;
        private final TextView tvTitle;
        private final TextView tvSubtitle;
        private final TextView tvDescription; // only in list mode
        private final ImageButton btnFavorite;

        public TechViewHolder(@NonNull View itemView, boolean isGrid) {
            super(itemView);
            imgIcon = itemView.findViewById(R.id.img_tech_icon);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvSubtitle = itemView.findViewById(R.id.tv_subtitle);
            btnFavorite = itemView.findViewById(R.id.btn_favorite);
            tvDescription = isGrid ? null : itemView.findViewById(R.id.tv_description);

            itemView.setOnCreateContextMenuListener(this);
        }

        public void bind(TechItem item, OnItemClickListener listener) {
            tvTitle.setText(item.getTitle());
            tvSubtitle.setText(item.getSubtitle());
            if (tvDescription != null) {
                tvDescription.setText(item.getDescription());
            }

            int iconRes = R.drawable.ic_code;
            if ("Frameworks".equalsIgnoreCase(item.getCategory())) {
                iconRes = R.drawable.ic_layers;
            } else if ("Databases".equalsIgnoreCase(item.getCategory())) {
                iconRes = R.drawable.ic_database;
            }
            imgIcon.setImageResource(iconRes);

            btnFavorite.setImageResource(item.isFavorite() ? R.drawable.ic_star_filled : R.drawable.ic_star_outline);

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onItemClick(item);
            });

            btnFavorite.setOnClickListener(v -> {
                if (listener != null) listener.onFavoriteClick(item);
            });
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            // Context menu items are inflated in the fragment/activity handler
        }
    }
}
