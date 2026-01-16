package com.abdanio.devkeyvault.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "DevKeyVault.db";
    private static final int DATABASE_VERSION = 1;

    // Nama Tabel dan Kolom
    private static final String TABLE_NAME = "tbl_api";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "service_name";
    private static final String COL_KEY = "api_key";
    private static final String COL_CAT = "category";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // SQL murni untuk membuat tabel
        String query = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT, " +
                COL_KEY + " TEXT, " +
                COL_CAT + " TEXT)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // --- FITUR CRUD ---

    // 1. Tambah Data (Create)
    public long addApiKey(String name, String key, String cat) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, name);
        cv.put(COL_KEY, key);
        cv.put(COL_CAT, cat);
        return db.insert(TABLE_NAME, null, cv);
    }

    // 2. Ambil Semua Data (Read)
    public Cursor getAllData() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " ORDER BY id DESC", null);
    }

    // 3. Update Data (Update)
    public void updateData(String id, String name, String key, String cat) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, name);
        cv.put(COL_KEY, key);
        cv.put(COL_CAT, cat);
        db.update(TABLE_NAME, cv, "id=?", new String[]{id});
    }

    // 4. Hapus Data (Delete)
    public void deleteData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "id=?", new String[]{id});
    }
}
