package com.example.simulasibillhotelnuryana;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelperNuryana extends SQLiteOpenHelper {

    public static final String DB_NAME = "billhotel_nuryana.db";
    public static final int DB_VERSION = 1;

    public DBHelperNuryana(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE bill_hotel (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nama TEXT," +
                        "lama INTEGER," +
                        "tipe_kamar TEXT," +
                        "biaya_lain INTEGER," +
                        "biaya_kotor INTEGER," +
                        "diskon INTEGER," +
                        "biaya_bersih INTEGER)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS bill_hotel");
        onCreate(db);
    }
}
