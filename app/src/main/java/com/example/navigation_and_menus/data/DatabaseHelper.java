package com.example.navigation_and_menus.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "tech_showcase.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_ITEMS = "tech_items";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_SUBTITLE = "subtitle";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_IMAGE_RES = "image_res_name";
    public static final String COLUMN_YEAR = "year";
    public static final String COLUMN_IS_FAVORITE = "is_favorite";
    public static final String COLUMN_IS_FEATURED = "is_featured";

    public static final String CATEGORY_LANGUAGES = "Languages";
    public static final String CATEGORY_FRAMEWORKS = "Frameworks";
    public static final String CATEGORY_DATABASES = "Databases";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_ITEMS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TITLE + " TEXT NOT NULL, "
                + COLUMN_SUBTITLE + " TEXT, "
                + COLUMN_CATEGORY + " TEXT NOT NULL, "
                + COLUMN_DESCRIPTION + " TEXT, "
                + COLUMN_IMAGE_RES + " TEXT, "
                + COLUMN_YEAR + " INTEGER, "
                + COLUMN_IS_FAVORITE + " INTEGER DEFAULT 0, "
                + COLUMN_IS_FEATURED + " INTEGER DEFAULT 0)";
        db.execSQL(CREATE_TABLE);

        seedInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEMS);
        onCreate(db);
    }

    private void seedInitialData(SQLiteDatabase db) {
        // Languages (6 items)
        insertInitialItem(db, "Kotlin", "Modern Android & Multiplatform Language", CATEGORY_LANGUAGES,
                "Kotlin is a modern, concise, and safe programming language developed by JetBrains. It is official for Android development.",
                "ic_code", 2011, 1, 1);
        insertInitialItem(db, "Java", "Enterprise & Object-Oriented Language", CATEGORY_LANGUAGES,
                "Java is a battle-tested object-oriented language widely used for Android applications and enterprise backend microservices.",
                "ic_code", 1995, 0, 1);
        insertInitialItem(db, "Python", "Data Science & Scripting Language", CATEGORY_LANGUAGES,
                "Python is an interpreted, high-level language popular for machine learning, web backends, data analysis, and automation.",
                "ic_code", 1991, 1, 0);
        insertInitialItem(db, "TypeScript", "Typed JavaScript at Scale", CATEGORY_LANGUAGES,
                "TypeScript adds static type definitions to JavaScript, enhancing code maintainability for complex web and node applications.",
                "ic_code", 2012, 0, 0);
        insertInitialItem(db, "Rust", "Safe Systems Programming Language", CATEGORY_LANGUAGES,
                "Rust offers memory safety without garbage collection, high concurrency, and extreme efficiency for systems engineering.",
                "ic_code", 2015, 1, 0);
        insertInitialItem(db, "Go", "Scalable Network & Cloud Language", CATEGORY_LANGUAGES,
                "Go (Golang) is an open-source language developed by Google for high-performance network microservices and distributed systems.",
                "ic_code", 2009, 0, 0);

        // Frameworks (5 items)
        insertInitialItem(db, "Jetpack Compose", "Declarative Native Android UI Toolkit", CATEGORY_FRAMEWORKS,
                "Jetpack Compose is Android's modern toolkit for building native UI with simplified Kotlin APIs and powerful animations.",
                "ic_layers", 2021, 1, 1);
        insertInitialItem(db, "Spring Boot", "Java Microservices Backend Framework", CATEGORY_FRAMEWORKS,
                "Spring Boot enables developers to create stand-alone, production-grade Spring-based applications easily with auto-configuration.",
                "ic_layers", 2014, 0, 1);
        insertInitialItem(db, "React", "Component-Based UI Web Library", CATEGORY_FRAMEWORKS,
                "React is a declarative, efficient, and flexible JavaScript library for building component-driven user interfaces.",
                "ic_layers", 2013, 1, 0);
        insertInitialItem(db, "Flutter", "Cross-Platform UI SDK by Google", CATEGORY_FRAMEWORKS,
                "Flutter transforms the app development process, allowing developers to build apps for Android, iOS, web, and desktop from one codebase.",
                "ic_layers", 2017, 0, 0);
        insertInitialItem(db, "Vue.js", "Progressive Web Framework", CATEGORY_FRAMEWORKS,
                "Vue.js is an approachable, performant, and versatile framework for building web user interfaces.",
                "ic_layers", 2014, 0, 0);

        // Databases (5 items)
        insertInitialItem(db, "PostgreSQL", "Advanced Open-Source Relational DB", CATEGORY_DATABASES,
                "PostgreSQL is a powerful, open-source object-relational database system with over 30 years of active development.",
                "ic_database", 1996, 1, 1);
        insertInitialItem(db, "SQLite", "Embedded Serverless SQL Engine", CATEGORY_DATABASES,
                "SQLite is a C-language library that implements a small, fast, self-contained, high-reliability, full-featured SQL database engine.",
                "ic_database", 2000, 1, 1);
        insertInitialItem(db, "MongoDB", "Flexible Document-Oriented NoSQL DB", CATEGORY_DATABASES,
                "MongoDB is a source-available cross-platform document-oriented database program classified as NoSQL.",
                "ic_database", 2009, 0, 0);
        insertInitialItem(db, "Redis", "In-Memory Data Structure Store", CATEGORY_DATABASES,
                "Redis is an open-source, in-memory data store used as a database, cache, streaming engine, and message broker.",
                "ic_database", 2009, 0, 0);
        insertInitialItem(db, "Room Persistence", "Android Jetpack SQLite Wrapper", CATEGORY_DATABASES,
                "Room provides an abstraction layer over SQLite to allow fluent database access while harnessing the full power of SQLite.",
                "ic_database", 2017, 1, 0);
    }

    private void insertInitialItem(SQLiteDatabase db, String title, String subtitle, String category,
                                   String description, String imageRes, int year, int favorite, int featured) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_SUBTITLE, subtitle);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_DESCRIPTION, description);
        values.put(COLUMN_IMAGE_RES, imageRes);
        values.put(COLUMN_YEAR, year);
        values.put(COLUMN_IS_FAVORITE, favorite);
        values.put(COLUMN_IS_FEATURED, featured);
        db.insert(TABLE_ITEMS, null, values);
    }

    public List<TechItem> getItems(String category, boolean favoritesOnly, String searchQuery, String sortOrder) {
        List<TechItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder selection = new StringBuilder();
        List<String> selectionArgs = new ArrayList<>();

        if (category != null && !category.isEmpty()) {
            selection.append(COLUMN_CATEGORY).append(" = ?");
            selectionArgs.add(category);
        }

        if (favoritesOnly) {
            if (selection.length() > 0) selection.append(" AND ");
            selection.append(COLUMN_IS_FAVORITE).append(" = 1");
        }

        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            if (selection.length() > 0) selection.append(" AND ");
            selection.append("(").append(COLUMN_TITLE).append(" LIKE ? OR ")
                    .append(COLUMN_SUBTITLE).append(" LIKE ? OR ")
                    .append(COLUMN_DESCRIPTION).append(" LIKE ?)");
            String wildcardQuery = "%" + searchQuery.trim() + "%";
            selectionArgs.add(wildcardQuery);
            selectionArgs.add(wildcardQuery);
            selectionArgs.add(wildcardQuery);
        }

        String orderBy;
        if ("title_desc".equalsIgnoreCase(sortOrder)) {
            orderBy = COLUMN_TITLE + " DESC";
        } else if ("year_asc".equalsIgnoreCase(sortOrder)) {
            orderBy = COLUMN_YEAR + " ASC";
        } else if ("year_desc".equalsIgnoreCase(sortOrder)) {
            orderBy = COLUMN_YEAR + " DESC";
        } else {
            orderBy = COLUMN_TITLE + " ASC";
        }

        Cursor cursor = db.query(TABLE_ITEMS, null,
                selection.length() > 0 ? selection.toString() : null,
                selectionArgs.isEmpty() ? null : selectionArgs.toArray(new String[0]),
                null, null, orderBy);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                TechItem item = cursorToItem(cursor);
                items.add(item);
            } while (cursor.moveToNext());
            cursor.close();
        }

        return items;
    }

    public List<TechItem> getFeaturedItems() {
        List<TechItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ITEMS, null, COLUMN_IS_FEATURED + " = 1", null, null, null, COLUMN_TITLE + " ASC");
        if (cursor != null && cursor.moveToFirst()) {
            do {
                items.add(cursorToItem(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        return items;
    }

    public TechItem getItemById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ITEMS, null, COLUMN_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null);
        TechItem item = null;
        if (cursor != null && cursor.moveToFirst()) {
            item = cursorToItem(cursor);
            cursor.close();
        }
        return item;
    }

    public long insertItem(TechItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = itemToContentValues(item);
        long id = db.insert(TABLE_ITEMS, null, values);
        item.setId(id);
        return id;
    }

    public boolean updateItem(TechItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = itemToContentValues(item);
        int rows = db.update(TABLE_ITEMS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(item.getId())});
        return rows > 0;
    }

    public boolean deleteItem(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_ITEMS, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public boolean setFavorite(long id, boolean isFavorite) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_FAVORITE, isFavorite ? 1 : 0);
        int rows = db.update(TABLE_ITEMS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    private TechItem cursorToItem(Cursor cursor) {
        TechItem item = new TechItem();
        item.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
        item.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
        item.setSubtitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SUBTITLE)));
        item.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)));
        item.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)));
        item.setImageResName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_RES)));
        item.setYear(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_YEAR)));
        item.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_FAVORITE)) == 1);
        item.setFeatured(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_FEATURED)) == 1);
        return item;
    }

    private ContentValues itemToContentValues(TechItem item) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, item.getTitle());
        values.put(COLUMN_SUBTITLE, item.getSubtitle());
        values.put(COLUMN_CATEGORY, item.getCategory());
        values.put(COLUMN_DESCRIPTION, item.getDescription());
        values.put(COLUMN_IMAGE_RES, item.getImageResName() != null ? item.getImageResName() : "ic_code");
        values.put(COLUMN_YEAR, item.getYear());
        values.put(COLUMN_IS_FAVORITE, item.isFavorite() ? 1 : 0);
        values.put(COLUMN_IS_FEATURED, item.isFeatured() ? 1 : 0);
        return values;
    }
}
