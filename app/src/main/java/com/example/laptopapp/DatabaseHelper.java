package com.example.laptopapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "laptop_manager.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_LAPTOPS = "laptops";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_OS = "os";
    private static final String COLUMN_SCREEN_SIZE = "screen_size";
    private static final String COLUMN_COLOR = "color";
    private static final String COLUMN_IS_TOUCH = "is_touch";
    private static final String COLUMN_WEIGHT = "weight";
    private static final String COLUMN_MANUFACTURER = "manufacturer";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_LAPTOPS_TABLE = "CREATE TABLE " + TABLE_LAPTOPS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_NAME + " TEXT,"
                + COLUMN_OS + " TEXT,"
                + COLUMN_SCREEN_SIZE + " TEXT,"
                + COLUMN_COLOR + " TEXT,"
                + COLUMN_IS_TOUCH + " INTEGER,"
                + COLUMN_WEIGHT + " REAL,"
                + COLUMN_MANUFACTURER + " TEXT" + ")";
        db.execSQL(CREATE_LAPTOPS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LAPTOPS);
        onCreate(db);
    }

    public long addLaptop(Laptop laptop) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, laptop.getName());
        values.put(COLUMN_OS, laptop.getOs());
        values.put(COLUMN_SCREEN_SIZE, laptop.getScreenSize());
        values.put(COLUMN_COLOR, laptop.getColor());
        values.put(COLUMN_IS_TOUCH, laptop.isTouch() ? 1 : 0);
        values.put(COLUMN_WEIGHT, laptop.getWeight());
        values.put(COLUMN_MANUFACTURER, laptop.getManufacturer());

        long id = db.insert(TABLE_LAPTOPS, null, values);
        db.close();
        return id;
    }

    public int updateLaptop(Laptop laptop) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, laptop.getName());
        values.put(COLUMN_OS, laptop.getOs());
        values.put(COLUMN_SCREEN_SIZE, laptop.getScreenSize());
        values.put(COLUMN_COLOR, laptop.getColor());
        values.put(COLUMN_IS_TOUCH, laptop.isTouch() ? 1 : 0);
        values.put(COLUMN_WEIGHT, laptop.getWeight());
        values.put(COLUMN_MANUFACTURER, laptop.getManufacturer());

        int result = db.update(TABLE_LAPTOPS, values, COLUMN_ID + " = ?",
                new String[] { String.valueOf(laptop.getId()) });
        db.close();
        return result;
    }

    public void deleteLaptop(int laptopId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_LAPTOPS, COLUMN_ID + " = ?",
                new String[] { String.valueOf(laptopId) });
        db.close();
    }

    public List<Laptop> getAllLaptops() {
        return searchLaptops("");
    }

    public List<Laptop> searchLaptops(String keyword) {
        List<Laptop> laptopList = new ArrayList<>();
        String selectQuery = "SELECT  * FROM " + TABLE_LAPTOPS;
        if (keyword != null && !keyword.isEmpty()) {
            selectQuery += " WHERE " + COLUMN_NAME + " LIKE '%" + keyword + "%'";
        }

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Laptop laptop = new Laptop();
                laptop.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                laptop.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME)));
                laptop.setOs(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OS)));
                laptop.setScreenSize(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SCREEN_SIZE)));
                laptop.setColor(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COLOR)));
                laptop.setTouch(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_TOUCH)) == 1);
                laptop.setWeight(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_WEIGHT)));
                laptop.setManufacturer(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MANUFACTURER)));
                laptopList.add(laptop);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return laptopList;
    }
}
