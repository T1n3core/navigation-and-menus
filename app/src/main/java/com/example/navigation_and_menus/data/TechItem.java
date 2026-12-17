package com.example.navigation_and_menus.data;

import java.io.Serializable;

public class TechItem implements Serializable {
    private long id;
    private String title;
    private String subtitle;
    private String category;
    private String description;
    private String imageResName;
    private int year;
    private boolean isFavorite;
    private boolean isFeatured;

    public TechItem() {
    }

    public TechItem(long id, String title, String subtitle, String category, String description, String imageResName, int year, boolean isFavorite, boolean isFeatured) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.category = category;
        this.description = description;
        this.imageResName = imageResName;
        this.year = year;
        this.isFavorite = isFavorite;
        this.isFeatured = isFeatured;
    }

    public TechItem(String title, String subtitle, String category, String description, String imageResName, int year, boolean isFavorite, boolean isFeatured) {
        this(-1, title, subtitle, category, description, imageResName, year, isFavorite, isFeatured);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageResName() {
        return imageResName;
    }

    public void setImageResName(String imageResName) {
        this.imageResName = imageResName;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    public boolean isFeatured() {
        return isFeatured;
    }

    public void setFeatured(boolean featured) {
        isFeatured = featured;
    }
}
