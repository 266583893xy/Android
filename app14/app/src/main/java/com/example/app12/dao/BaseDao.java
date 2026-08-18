package com.example.app12.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.List;

public interface BaseDao<T extends PO> {
    // 以下七个方法是要求抽象类来实现
    long add(T t);
    void delete(Integer id);
    void update(T t);
    List<T> findAll();
    Page<T> page(PageCondition pageCondition);
    Page<T> page(PageCondition pageCondition, String selection, String[] selectionArgs);
    long count();
    SQLiteDatabase getDb();
    // 以下是要求子类实现的配置方法
    void createTableIfNotExist();
    T instancePO(Cursor cursor);
    String getTableName();
}


