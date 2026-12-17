package com.example.navigation_and_menus.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.navigation_and_menus.R;
import com.example.navigation_and_menus.utils.ThemeUtils;

public class SettingsActivity extends AppCompatActivity {

    private RadioGroup rgTheme;
    private RadioGroup rgFont;
    private RadioGroup rgViewMode;
    private Spinner spinnerSort;

    private final String[] sortKeys = {"title_asc", "title_desc", "year_desc", "year_asc"};

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ThemeUtils.applyTheme(this);
        ThemeUtils.applyFontSize(this);

        setContentView(R.layout.activity_settings);

        Toolbar toolbar = findViewById(R.id.toolbar_settings);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.title_settings);
        }

        rgTheme = findViewById(R.id.rg_theme);
        rgFont = findViewById(R.id.rg_font_size);
        rgViewMode = findViewById(R.id.rg_view_mode);
        spinnerSort = findViewById(R.id.spinner_settings_sort);

        setupThemeGroup();
        setupFontGroup();
        setupViewGroup();
        setupSortSpinner();
    }

    private void setupThemeGroup() {
        int themeMode = ThemeUtils.getThemeMode(this);
        if (themeMode == 1) {
            rgTheme.check(R.id.rb_theme_light);
        } else if (themeMode == 2) {
            rgTheme.check(R.id.rb_theme_dark);
        } else {
            rgTheme.check(R.id.rb_theme_system);
        }

        rgTheme.setOnCheckedChangeListener((group, checkedId) -> {
            int mode = 0;
            if (checkedId == R.id.rb_theme_light) mode = 1;
            else if (checkedId == R.id.rb_theme_dark) mode = 2;
            ThemeUtils.setThemeMode(this, mode);
        });
    }

    private void setupFontGroup() {
        int fontSize = ThemeUtils.getFontSize(this);
        if (fontSize == 0) {
            rgFont.check(R.id.rb_font_small);
        } else if (fontSize == 2) {
            rgFont.check(R.id.rb_font_large);
        } else {
            rgFont.check(R.id.rb_font_medium);
        }

        rgFont.setOnCheckedChangeListener((group, checkedId) -> {
            int index = 1;
            if (checkedId == R.id.rb_font_small) index = 0;
            else if (checkedId == R.id.rb_font_large) index = 2;
            ThemeUtils.setFontSize(this, index);
            recreate();
        });
    }

    private void setupViewGroup() {
        boolean isGrid = ThemeUtils.isGridView(this);
        if (isGrid) {
            rgViewMode.check(R.id.rb_view_grid);
        } else {
            rgViewMode.check(R.id.rb_view_list);
        }

        rgViewMode.setOnCheckedChangeListener((group, checkedId) -> {
            boolean grid = (checkedId == R.id.rb_view_grid);
            ThemeUtils.setGridView(this, grid);
        });
    }

    private void setupSortSpinner() {
        String[] sortLabels = {
                getString(R.string.sort_title_asc),
                getString(R.string.sort_title_desc),
                getString(R.string.sort_year_desc),
                getString(R.string.sort_year_asc)
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sortLabels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(adapter);

        String currentSort = ThemeUtils.getSortOrder(this);
        for (int i = 0; i < sortKeys.length; i++) {
            if (sortKeys[i].equalsIgnoreCase(currentSort)) {
                spinnerSort.setSelection(i);
                break;
            }
        }

        spinnerSort.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                if (position >= 0 && position < sortKeys.length) {
                    ThemeUtils.setSortOrder(SettingsActivity.this, sortKeys[position]);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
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
