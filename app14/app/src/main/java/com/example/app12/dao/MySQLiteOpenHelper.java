package com.example.app12.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

// 整个应用程序只需要实现一个实现自己的SQLiteOpenHelper就可以
// 所有的数据表都放在这个数据库里面
// 该数据库的名字为 my_db
public class MySQLiteOpenHelper extends SQLiteOpenHelper {
    public static String DB_NAME = "my_db";

    public MySQLiteOpenHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        // 由DAO去实现
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
