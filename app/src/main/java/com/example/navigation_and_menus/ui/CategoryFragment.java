package com.example.navigation_and_menus.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.navigation_and_menus.R;
import com.example.navigation_and_menus.data.DatabaseHelper;
import com.example.navigation_and_menus.data.TechItem;
import com.example.navigation_and_menus.utils.ThemeUtils;

import java.util.List;

public class CategoryFragment extends Fragment implements TechAdapter.OnItemClickListener {

    private static final String ARG_CATEGORY = "arg_category";
    private static final String ARG_FAVORITES_ONLY = "arg_favorites_only";

    private String category;
    private boolean favoritesOnly;

    private RecyclerView recyclerView;
    private TextView tvEmptyView;
    private TechAdapter adapter;
    private DatabaseHelper dbHelper;

    private String currentSearchQuery = "";
    private String currentSortOrder = "title_asc";
    private boolean isGridMode = false;

    public static CategoryFragment newInstance(String category, boolean favoritesOnly) {
        CategoryFragment fragment = new CategoryFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        args.putBoolean(ARG_FAVORITES_ONLY, favoritesOnly);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            category = getArguments().getString(ARG_CATEGORY);
            favoritesOnly = getArguments().getBoolean(ARG_FAVORITES_ONLY, false);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);

        dbHelper = DatabaseHelper.getInstance(requireContext());
        currentSortOrder = ThemeUtils.getSortOrder(requireContext());
        isGridMode = ThemeUtils.isGridView(requireContext());

        recyclerView = view.findViewById(R.id.rv_category_items);
        tvEmptyView = view.findViewById(R.id.tv_empty_view);

        setupRecyclerView();
        registerForContextMenu(recyclerView);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshData();
    }

    private void setupRecyclerView() {
        if (isGridMode) {
            recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }

        adapter = new TechAdapter(isGridMode, this);
        recyclerView.setAdapter(adapter);
    }

    public void refreshData() {
        if (dbHelper == null || adapter == null) return;

        List<TechItem> items = dbHelper.getItems(category, favoritesOnly, currentSearchQuery, currentSortOrder);
        adapter.setItems(items);

        if (items.isEmpty()) {
            tvEmptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvEmptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }

    public void setSearchQuery(String query) {
        this.currentSearchQuery = query;
        refreshData();
    }

    public void setSortOrder(String sortOrder) {
        this.currentSortOrder = sortOrder;
        refreshData();
    }

    public void toggleViewMode() {
        isGridMode = !isGridMode;
        ThemeUtils.setGridView(requireContext(), isGridMode);
        setupRecyclerView();
        refreshData();
    }

    @Override
    public void onItemClick(TechItem item) {
        Intent intent = new Intent(requireContext(), DetailActivity.class);
        intent.putExtra("item_id", item.getId());
        startActivity(intent);
    }

    @Override
    public void onFavoriteClick(TechItem item) {
        boolean newFavorite = !item.isFavorite();
        dbHelper.setFavorite(item.getId(), newFavorite);
        item.setFavorite(newFavorite);

        String msg = newFavorite ? getString(R.string.msg_added_favorite) : getString(R.string.msg_removed_favorite);
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show();

        refreshData();
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = requireActivity().getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);

        int pos = adapter.getContextMenuPosition();
        TechItem item = adapter.getItemAt(pos);
        if (item != null) {
            menu.setHeaderTitle(item.getTitle());
            MenuItem favItem = menu.findItem(R.id.ctx_favorite);
            if (favItem != null) {
                favItem.setTitle(item.isFavorite() ? R.string.context_favorite_remove : R.string.context_favorite_add);
            }
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem menuItem) {
        int pos = adapter.getContextMenuPosition();
        TechItem item = adapter.getItemAt(pos);
        if (item == null) return super.onContextItemSelected(menuItem);

        int itemId = menuItem.getItemId();
        if (itemId == R.id.ctx_edit) {
            Intent intent = new Intent(requireContext(), ItemFormActivity.class);
            intent.putExtra("item_id", item.getId());
            startActivity(intent);
            return true;
        } else if (itemId == R.id.ctx_favorite) {
            onFavoriteClick(item);
            return true;
        } else if (itemId == R.id.ctx_share) {
            shareItem(item);
            return true;
        } else if (itemId == R.id.ctx_copy) {
            copyItemToClipboard(item);
            return true;
        } else if (itemId == R.id.ctx_delete) {
            showDeleteDialog(item);
            return true;
        }

        return super.onContextItemSelected(menuItem);
    }

    private void shareItem(TechItem item) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        String shareText = item.getTitle() + " (" + item.getCategory() + ")\n" + item.getSubtitle() + "\n\n" + item.getDescription();
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.share_item_subject, item.getTitle()));
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(shareIntent, getString(R.string.context_share)));
    }

    private void copyItemToClipboard(TechItem item) {
        ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Tech Item", item.getTitle() + ": " + item.getDescription());
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(requireContext(), R.string.msg_copied, Toast.LENGTH_SHORT).show();
        }
    }

    private void showDeleteDialog(TechItem item) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.dialog_delete_title)
                .setMessage(getString(R.string.dialog_delete_message, item.getTitle()))
                .setPositiveButton(R.string.btn_delete, (dialog, which) -> {
                    dbHelper.deleteItem(item.getId());
                    Toast.makeText(requireContext(), R.string.msg_item_deleted, Toast.LENGTH_SHORT).show();
                    refreshData();
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }
}
