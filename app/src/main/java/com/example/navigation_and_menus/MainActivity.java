package com.example.navigation_and_menus;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import com.example.navigation_and_menus.ui.CategoryFragment;
import com.example.navigation_and_menus.ui.ItemFormActivity;
import com.example.navigation_and_menus.ui.MainPagerAdapter;
import com.example.navigation_and_menus.ui.SettingsActivity;
import com.example.navigation_and_menus.utils.ThemeUtils;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private FloatingActionButton fabAdd;
    private MainPagerAdapter pagerAdapter;
    private ActionBarDrawerToggle drawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ThemeUtils.applyTheme(this);
        ThemeUtils.applyFontSize(this);

        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        drawerToggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.nav_header_title, R.string.nav_header_subtitle);
        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();

        viewPager = findViewById(R.id.view_pager);
        tabLayout = findViewById(R.id.tab_layout);
        fabAdd = findViewById(R.id.fab_add);

        pagerAdapter = new MainPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText(R.string.menu_home);
                    tab.setIcon(R.drawable.ic_home);
                    break;
                case 1:
                    tab.setText(R.string.menu_languages);
                    tab.setIcon(R.drawable.ic_code);
                    break;
                case 2:
                    tab.setText(R.string.menu_frameworks);
                    tab.setIcon(R.drawable.ic_layers);
                    break;
                case 3:
                    tab.setText(R.string.menu_databases);
                    tab.setIcon(R.drawable.ic_database);
                    break;
                case 4:
                    tab.setText(R.string.menu_favorites);
                    tab.setIcon(R.drawable.ic_favorite);
                    break;
            }
        }).attach();

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ItemFormActivity.class);
            startActivity(intent);
        });

        getOnBackPressedDispatcher().addCallback(this, new androidx.activity.OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout != null && drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh active fragment if needed
        Fragment fragment = getActiveFragment();
        if (fragment instanceof CategoryFragment) {
            ((CategoryFragment) fragment).refreshData();
        }
    }

    public void selectTab(int position) {
        if (viewPager != null && position >= 0 && position < pagerAdapter.getItemCount()) {
            viewPager.setCurrentItem(position, true);
        }
    }

    private Fragment getActiveFragment() {
        int currentItem = viewPager.getCurrentItem();
        return getSupportFragmentManager().findFragmentByTag("f" + currentItem);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            selectTab(0);
        } else if (id == R.id.nav_cat_languages) {
            selectTab(1);
        } else if (id == R.id.nav_cat_frameworks) {
            selectTab(2);
        } else if (id == R.id.nav_cat_databases) {
            selectTab(3);
        } else if (id == R.id.nav_favorites) {
            selectTab(4);
        } else if (id == R.id.nav_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        } else if (id == R.id.nav_share_app) {
            shareApp();
        } else if (id == R.id.nav_about) {
            showAboutDialog();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void shareApp() {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name));
        shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_app_text));
        startActivity(Intent.createChooser(shareIntent, getString(R.string.menu_share_app)));
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.about_title)
                .setMessage(R.string.about_message)
                .setPositiveButton(R.string.btn_close, null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);

        MenuItem searchItem = menu.findItem(R.id.action_search);
        if (searchItem != null) {
            SearchView searchView = (SearchView) searchItem.getActionView();
            if (searchView != null) {
                searchView.setQueryHint(getString(R.string.action_search) + "...");
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        applySearchQuery(query);
                        return true;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        applySearchQuery(newText);
                        return true;
                    }
                });
            }
        }

        return true;
    }

    private void applySearchQuery(String query) {
        Fragment fragment = getActiveFragment();
        if (fragment instanceof CategoryFragment) {
            ((CategoryFragment) fragment).setSearchQuery(query);
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (drawerToggle.onOptionsItemSelected(item)) {
            return true;
        }

        int id = item.getItemId();
        if (id == R.id.action_add) {
            startActivity(new Intent(this, ItemFormActivity.class));
            return true;
        } else if (id == R.id.action_toggle_view) {
            Fragment fragment = getActiveFragment();
            if (fragment instanceof CategoryFragment) {
                ((CategoryFragment) fragment).toggleViewMode();
            }
            return true;
        } else if (id == R.id.sort_title_asc) {
            applySortOrder("title_asc");
            return true;
        } else if (id == R.id.sort_title_desc) {
            applySortOrder("title_desc");
            return true;
        } else if (id == R.id.sort_year_asc) {
            applySortOrder("year_asc");
            return true;
        } else if (id == R.id.sort_year_desc) {
            applySortOrder("year_desc");
            return true;
        } else if (id == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void applySortOrder(String sortOrder) {
        Fragment fragment = getActiveFragment();
        if (fragment instanceof CategoryFragment) {
            ((CategoryFragment) fragment).setSortOrder(sortOrder);
        }
    }


}
