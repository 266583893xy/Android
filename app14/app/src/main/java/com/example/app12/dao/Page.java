package com.example.app12.dao;

import java.util.List;

/// 分页-从来打包分页相关的数据
public class Page<T> {
    private long size;      // 单页容量
    private long number;    // 第几页
    private boolean first;  // 是否首页
    private boolean last;   // 是否尾页
    private List<T> content;// 当前页的数据
    private long count;     // 总数据量
    public long getCount() {
        return count;
    }
    public void setCount(long count) {
        this.count = count;
    }
    public long getSize() {
        return size;
    }
    public void setSize(long size) {
        this.size = size;
    }
    public long getNumber() {
        return number;
    }
    public void setNumber(long number) {
        this.number = number;
    }
    public boolean isFirst() {
        return first;
    }
    public void setFirst(boolean first) {
        this.first = first;
    }
    public boolean isLast() {
        return last;
    }
    public void setLast(boolean last) {
        this.last = last;
    }
    public List<T> getContent() {
        return content;
    }
    public void setContent(List<T> content) {
        this.content = content;
    }
}
