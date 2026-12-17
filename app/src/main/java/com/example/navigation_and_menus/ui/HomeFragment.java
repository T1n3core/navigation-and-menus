package com.example.navigation_and_menus.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.navigation_and_menus.MainActivity;

import com.example.navigation_and_menus.R;
import com.example.navigation_and_menus.data.DatabaseHelper;
import com.example.navigation_and_menus.data.TechItem;

import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView rvCarousel;
    private CarouselAdapter carouselAdapter;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        dbHelper = DatabaseHelper.getInstance(requireContext());

        rvCarousel = view.findViewById(R.id.rv_carousel);
        rvCarousel.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));

        carouselAdapter = new CarouselAdapter(item -> {
            Intent intent = new Intent(requireContext(), DetailActivity.class);
            intent.putExtra("item_id", item.getId());
            startActivity(intent);
        });
        rvCarousel.setAdapter(carouselAdapter);

        // Setup Category Shortcut Cards
        View.OnClickListener langListener = v -> openTab(1);
        View.OnClickListener frameListener = v -> openTab(2);
        View.OnClickListener dbListener = v -> openTab(3);

        view.findViewById(R.id.card_cat_languages).setOnClickListener(langListener);
        view.findViewById(R.id.btn_open_languages).setOnClickListener(langListener);

        view.findViewById(R.id.card_cat_frameworks).setOnClickListener(frameListener);
        view.findViewById(R.id.btn_open_frameworks).setOnClickListener(frameListener);

        view.findViewById(R.id.card_cat_databases).setOnClickListener(dbListener);
        view.findViewById(R.id.btn_open_databases).setOnClickListener(dbListener);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadFeaturedItems();
    }

    private void loadFeaturedItems() {
        if (dbHelper != null && carouselAdapter != null) {
            List<TechItem> featured = dbHelper.getFeaturedItems();
            carouselAdapter.setItems(featured);
        }
    }

    private void openTab(int tabIndex) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).selectTab(tabIndex);
        }
    }
}
