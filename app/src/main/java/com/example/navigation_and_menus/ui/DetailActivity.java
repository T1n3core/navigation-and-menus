package com.example.navigation_and_menus.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.navigation_and_menus.R;
import com.example.navigation_and_menus.data.DatabaseHelper;
import com.example.navigation_and_menus.data.TechItem;
import com.example.navigation_and_menus.utils.ThemeUtils;

public class DetailActivity extends AppCompatActivity {

    private long itemId = -1;
    private TechItem currentItem;
    private DatabaseHelper dbHelper;

    private ImageView imgHero;
    private TextView tvTitle;
    private TextView tvSubtitle;
    private TextView tvCategory;
    private TextView tvYear;
    private TextView tvDescription;
    private ImageButton btnFavorite;
    private Button btnEdit;
    private Button btnShare;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ThemeUtils.applyTheme(this);
        ThemeUtils.applyFontSize(this);

        setContentView(R.layout.activity_detail);

        dbHelper = DatabaseHelper.getInstance(this);

        Toolbar toolbar = findViewById(R.id.toolbar_detail);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.title_item_detail);
        }

        itemId = getIntent().getLongExtra("item_id", -1);

        imgHero = findViewById(R.id.img_detail_hero);
        tvTitle = findViewById(R.id.tv_detail_title);
        tvSubtitle = findViewById(R.id.tv_detail_subtitle);
        tvCategory = findViewById(R.id.tv_detail_category);
        tvYear = findViewById(R.id.tv_detail_year);
        tvDescription = findViewById(R.id.tv_detail_description);
        btnFavorite = findViewById(R.id.btn_detail_favorite);
        btnEdit = findViewById(R.id.btn_detail_edit);
        btnShare = findViewById(R.id.btn_detail_share);

        View contentContainer = findViewById(R.id.detail_content_container);
        registerForContextMenu(contentContainer);

        btnEdit.setOnClickListener(v -> openEditScreen());
        btnShare.setOnClickListener(v -> shareItem());
        btnFavorite.setOnClickListener(v -> toggleFavorite());

        loadItemData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadItemData();
    }

    private void loadItemData() {
        if (itemId == -1) {
            finish();
            return;
        }

        currentItem = dbHelper.getItemById(itemId);
        if (currentItem == null) {
            finish();
            return;
        }

        tvTitle.setText(currentItem.getTitle());
        tvSubtitle.setText(currentItem.getSubtitle());
        tvCategory.setText(getString(R.string.label_category_badge, currentItem.getCategory()));
        tvYear.setText(getString(R.string.label_release_year, currentItem.getYear()));
        tvDescription.setText(currentItem.getDescription());

        int iconRes = R.drawable.ic_code;
        if ("Frameworks".equalsIgnoreCase(currentItem.getCategory())) {
            iconRes = R.drawable.ic_layers;
        } else if ("Databases".equalsIgnoreCase(currentItem.getCategory())) {
            iconRes = R.drawable.ic_database;
        }
        imgHero.setImageResource(iconRes);

        btnFavorite.setImageResource(currentItem.isFavorite() ? R.drawable.ic_star_filled : R.drawable.ic_star_outline);
    }

    private void toggleFavorite() {
        if (currentItem == null) return;
        boolean newFavorite = !currentItem.isFavorite();
        dbHelper.setFavorite(currentItem.getId(), newFavorite);
        currentItem.setFavorite(newFavorite);
        btnFavorite.setImageResource(newFavorite ? R.drawable.ic_star_filled : R.drawable.ic_star_outline);

        String msg = newFavorite ? getString(R.string.msg_added_favorite) : getString(R.string.msg_removed_favorite);
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    private void openEditScreen() {
        if (currentItem == null) return;
        Intent intent = new Intent(this, ItemFormActivity.class);
        intent.putExtra("item_id", currentItem.getId());
        startActivity(intent);
    }

    private void shareItem() {
        if (currentItem == null) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        String text = currentItem.getTitle() + " (" + currentItem.getCategory() + ")\n" + currentItem.getSubtitle() + "\n\n" + currentItem.getDescription();
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.share_item_subject, currentItem.getTitle()));
        shareIntent.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(shareIntent, getString(R.string.context_share)));
    }

    private void copyItemToClipboard() {
        if (currentItem == null) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Tech Item", currentItem.getTitle() + ": " + currentItem.getDescription());
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, R.string.msg_copied, Toast.LENGTH_SHORT).show();
        }
    }

    private void showDeleteDialog() {
        if (currentItem == null) return;
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_delete_title)
                .setMessage(getString(R.string.dialog_delete_message, currentItem.getTitle()))
                .setPositiveButton(R.string.btn_delete, (dialog, which) -> {
                    dbHelper.deleteItem(currentItem.getId());
                    Toast.makeText(DetailActivity.this, R.string.msg_item_deleted, Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
        if (currentItem != null) {
            menu.setHeaderTitle(currentItem.getTitle());
            MenuItem favItem = menu.findItem(R.id.ctx_favorite);
            if (favItem != null) {
                favItem.setTitle(currentItem.isFavorite() ? R.string.context_favorite_remove : R.string.context_favorite_add);
            }
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.ctx_edit) {
            openEditScreen();
            return true;
        } else if (itemId == R.id.ctx_favorite) {
            toggleFavorite();
            return true;
        } else if (itemId == R.id.ctx_share) {
            shareItem();
            return true;
        } else if (itemId == R.id.ctx_copy) {
            copyItemToClipboard();
            return true;
        } else if (itemId == R.id.ctx_delete) {
            showDeleteDialog();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
