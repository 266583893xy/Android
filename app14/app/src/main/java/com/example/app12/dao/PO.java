package com.example.app12.dao;

import android.content.ContentValues;

/// 约束PO类必须具有以下两个方法
public interface PO {
    ContentValues toContentValues();
    int getId();
}
