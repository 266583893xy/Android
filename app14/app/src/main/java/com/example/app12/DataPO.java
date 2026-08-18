package com.example.app12;

import android.content.ContentValues;

import com.example.app12.dao.PO;

public class DataPO implements PO {
    private int id;
    private String hcs1;
    private String hcs2;
    private String tmp;
    private String hum;
    private String voice;

    private String creatAt;

    public void setId(int id) {
        this.id = id;
    }

    public String getHcs1() {
        return hcs1;
    }

    public void setHcs1(String hcs1) {
        this.hcs1 = hcs1;
    }

    public String getHcs2() {
        return hcs2;
    }

    public void setHcs2(String hcs2) {
        this.hcs2 = hcs2;
    }

    public String getCreatAt() {
        return creatAt;
    }

    public void setCreatAt(String creatAt) {
        this.creatAt = creatAt;
    }

    public String getTmp() {
        return tmp;
    }

    public void setTmp(String tmp) {
        this.tmp = tmp;
    }

    public String getHum() {
        return hum;
    }

    public void setHum(String hum) {
        this.hum = hum;
    }

    public String getVoice() {
        return voice;
    }

    public void setVoice(String voice) {
        this.voice = voice;
    }

    @Override
    public ContentValues toContentValues() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", id);
        contentValues.put("hcs1", hcs1);
        contentValues.put("hcs2", hcs2);
        contentValues.put("tmp", tmp);
        contentValues.put("hum", hum);
        contentValues.put("voice", voice);
        contentValues.put("create_at", creatAt);
        return contentValues;
    }

    @Override
    public int getId() {
        return 0;
    }
}
