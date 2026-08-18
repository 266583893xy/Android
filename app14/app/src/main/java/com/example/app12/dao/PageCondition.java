package com.example.app12.dao;

/// 分页查询条件-用来打包分页查询条件
public class PageCondition {
    private String orderProp;   // 排序属性
    private Sort orderSort;     // 排序规则
    private int number;         // 第几页
    private int size;           // 单页容量
    public PageCondition(String orderProp, Sort orderSort, int number, int size) {
        this.orderProp = orderProp;
        this.orderSort = orderSort;
        this.number = number;
        this.size = size;
    }
    public String getOrderBy() {
        return orderProp + " " + orderSort.getSort();
    }
    public String getLimit() {
        return size * number + "," + size;
    }
    public Sort getOrderSort() {
        return orderSort;
    }
    public void setOrderSort(Sort orderSort) {
        this.orderSort = orderSort;
    }
    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }
    public int getNumber() {
        return number;
    }
    public void setNumber(int number) {
        this.number = number;
    }
    public String getOrderProp() {
        return orderProp;
    }
    public void setOrderProp(String orderProp) {
        this.orderProp = orderProp;
    }
}
