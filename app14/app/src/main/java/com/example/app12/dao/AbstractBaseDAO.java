package com.example.app12.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

/// 抽象类-用于具体类与接口之间缓冲一层，实现一些基本方法，例如onCreate onUpgrade generateUUID getSQLiteDatabase
public abstract class AbstractBaseDAO<T extends PO> implements BaseDao<T> {

    private SQLiteDatabase db;
    public AbstractBaseDAO(SQLiteDatabase db) {
        this.db = db;
        createTableIfNotExist();
    }


    @Override
    public SQLiteDatabase getDb() {
        return this.db;
    }

    @Override
    public Page<T> page(PageCondition pageCondition) {
        // 构造查询条件
        String tableName = getTableName();
        String orderBy = pageCondition.getOrderBy();
        String limit = pageCondition.getLimit();
        // 查询数据
        Cursor cursor = db.query(tableName, null, null, null, null, null, orderBy, limit);
        long count = count();
        // 计算是否是首页和尾页
        boolean first = pageCondition.getNumber() == 0;
        boolean last = count / pageCondition.getSize() == pageCondition.getNumber();
        List<T> content = convert(cursor);
        // 用Page打包并返回
        Page<T> page = new Page<>();
        page.setContent(content);
        page.setCount(count);
        page.setFirst(first);
        page.setLast(last);
        page.setNumber(pageCondition.getNumber());
        page.setSize(content.size());
        return page;
    }

    @Override
    public Page<T> page(PageCondition pageCondition, String selection, String[] selectionArgs) {
        // 构造查询条件
        String tableName = getTableName();
        String orderBy = pageCondition.getOrderBy();
        String limit = pageCondition.getLimit();
        // 查询数据
        Cursor cursor = db.query(tableName, null, selection, selectionArgs, null, null, orderBy, limit);
        long count = count();
        // 计算是否是首页和尾页
        boolean first = pageCondition.getNumber() == 0;
        boolean last = count / pageCondition.getSize() == pageCondition.getNumber();
        List<T> content = convert(cursor);
        // 用Page打包并返回
        Page<T> page = new Page<>();
        page.setContent(content);
        page.setCount(count);
        page.setFirst(first);
        page.setLast(last);
        page.setNumber(pageCondition.getNumber());
        page.setSize(page.getSize());
        return page;
    }

    @Override
    public List<T> findAll() {
        String sql = "select * from " + getTableName();
        Cursor cr = db.rawQuery(sql, null);
        return convert(cr);
    }

    @Override
    public long count() {
        String sql = "select count(*) from " + getTableName();
        Cursor cursor = db.rawQuery(sql, null);
        cursor.moveToFirst();
        long count = cursor.getLong(0);
        return count;
    }

    @Override
    public long add(T t) {
        ContentValues contentValues = t.toContentValues();
        contentValues.remove("id");
        long count = db.insert(getTableName(), null, contentValues);
        return count;
    }

    @Override
    public void delete(Integer id) {
        db.delete(getTableName(), "id=?", new String[]{String.valueOf(id)});
    }

    @Override
    public void update(T t) {
        // 查询出第一条数据的id
        db.update(
                getTableName(),
                t.toContentValues(),
                "id=?",
                new String[] {String.valueOf(t.getId())});
    }

    private List<T> convert(Cursor cursor) {
        List<T> list = new ArrayList<>();
        if (cursor.moveToFirst()) {
            for (int i = 0; i < cursor.getCount(); i++) {
                T t = instancePO(cursor);
                list.add(t);
                cursor.moveToNext();
            }
        }
        return list;
    }
}
