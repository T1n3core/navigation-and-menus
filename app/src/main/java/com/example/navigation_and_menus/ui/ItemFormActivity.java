package com.example.navigation_and_menus.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.example.navigation_and_menus.R;
import com.example.navigation_and_menus.data.DatabaseHelper;
import com.example.navigation_and_menus.data.TechItem;
import com.example.navigation_and_menus.utils.ThemeUtils;

public class ItemFormActivity extends AppCompatActivity {

    private long itemId = -1;
    private TechItem existingItem;
    private DatabaseHelper dbHelper;

    private EditText etTitle;
    private EditText etSubtitle;
    private Spinner spinnerCategory;
    private EditText etYear;
    private EditText etDescription;
    private MaterialSwitch switchFeatured;
    private Button btnSave;
    private Button btnCancel;

    private final String[] categories = {
            DatabaseHelper.CATEGORY_LANGUAGES,
            DatabaseHelper.CATEGORY_FRAMEWORKS,
            DatabaseHelper.CATEGORY_DATABASES
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ThemeUtils.applyTheme(this);
        ThemeUtils.applyFontSize(this);

        setContentView(R.layout.activity_item_form);

        dbHelper = DatabaseHelper.getInstance(this);

        Toolbar toolbar = findViewById(R.id.toolbar_form);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etTitle = findViewById(R.id.et_form_title);
        etSubtitle = findViewById(R.id.et_form_subtitle);
        spinnerCategory = findViewById(R.id.spinner_form_category);
        etYear = findViewById(R.id.et_form_year);
        etDescription = findViewById(R.id.et_form_description);
        switchFeatured = findViewById(R.id.switch_form_featured);
        btnSave = findViewById(R.id.btn_form_save);
        btnCancel = findViewById(R.id.btn_form_cancel);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        itemId = getIntent().getLongExtra("item_id", -1);
        if (itemId != -1) {
            existingItem = dbHelper.getItemById(itemId);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(R.string.title_edit_item);
            }
            populateForm();
        } else {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(R.string.title_add_item);
            }
        }

        btnSave.setOnClickListener(v -> saveItem());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void populateForm() {
        if (existingItem == null) return;

        etTitle.setText(existingItem.getTitle());
        etSubtitle.setText(existingItem.getSubtitle());
        etYear.setText(String.valueOf(existingItem.getYear()));
        etDescription.setText(existingItem.getDescription());
        switchFeatured.setChecked(existingItem.isFeatured());

        for (int i = 0; i < categories.length; i++) {
            if (categories[i].equalsIgnoreCase(existingItem.getCategory())) {
                spinnerCategory.setSelection(i);
                break;
            }
        }
    }

    private void saveItem() {
        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String subtitle = etSubtitle.getText() != null ? etSubtitle.getText().toString().trim() : "";
        String yearStr = etYear.getText() != null ? etYear.getText().toString().trim() : "";
        String description = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";
        String category = (String) spinnerCategory.getSelectedItem();
        boolean isFeatured = switchFeatured.isChecked();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(description)) {
            Toast.makeText(this, R.string.msg_validation_error, Toast.LENGTH_SHORT).show();
            return;
        }

        int year = 2026;
        if (!TextUtils.isEmpty(yearStr)) {
            try {
                year = Integer.parseInt(yearStr);
            } catch (NumberFormatException ignored) {}
        }

        String imageRes = "ic_code";
        if (DatabaseHelper.CATEGORY_FRAMEWORKS.equalsIgnoreCase(category)) {
            imageRes = "ic_layers";
        } else if (DatabaseHelper.CATEGORY_DATABASES.equalsIgnoreCase(category)) {
            imageRes = "ic_database";
        }

        if (existingItem != null) {
            existingItem.setTitle(title);
            existingItem.setSubtitle(subtitle);
            existingItem.setCategory(category);
            existingItem.setDescription(description);
            existingItem.setYear(year);
            existingItem.setImageResName(imageRes);
            existingItem.setFeatured(isFeatured);

            dbHelper.updateItem(existingItem);
            Toast.makeText(this, R.string.msg_item_updated, Toast.LENGTH_SHORT).show();
        } else {
            TechItem newItem = new TechItem(title, subtitle, category, description, imageRes, year, false, isFeatured);
            dbHelper.insertItem(newItem);
            Toast.makeText(this, R.string.msg_item_saved, Toast.LENGTH_SHORT).show();
        }

        finish();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
