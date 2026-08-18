package com.example.app12.dao;

/// 枚举Sort-用来指定排序是升序还是降序
public enum Sort {
    ASC,    // 升序
    DESC;   // 降序
    public String getSort() {
        if (this == Sort.ASC) {
            return "ASC";
        }else {
            return "DESC";
        }
    }
}
