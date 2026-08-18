package com.example.app12;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.app12.dao.AbstractBaseDAO;

public class DataDAO extends AbstractBaseDAO<DataPO> {
    public DataDAO(SQLiteDatabase db) {
        super(db);
    }

    @Override
    public void createTableIfNotExist() {
        String sql = "CREATE TABLE IF NOT EXISTS `seat` (" +
                "`id` INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "`hcs1` VARCHAR(20),  " +
                "`hcs2` VARCHAR(20), " +
                "`tmp` VARCHAR(20),  " +
                "`hum` VARCHAR(20), " +
                "`voice` VARCHAR(20), " +
                "`create_at` VARCHAR(20))";
        getDb().execSQL(sql);

    }

    @Override
    public DataPO instancePO(Cursor cursor) {
        DataPO dataPO = new DataPO();
        dataPO.setId(cursor.getInt(0));
        dataPO.setHcs1(cursor.getString(1));
        dataPO.setHcs2(cursor.getString(2));
        dataPO.setTmp(cursor.getString(3));
        dataPO.setHum(cursor.getString(4));
        dataPO.setVoice(cursor.getString(5));
        dataPO.setCreatAt(cursor.getString(6));
        return dataPO;
    }

    @Override
    public String getTableName() {
        return "seat";
    }
}
