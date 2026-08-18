package com.example.app12;

import java.util.List;
//todo 这里是底层设备所以上报数据的，一定要对应清楚
public class TBData {
    private List<Timeseries> hcs1;
    private List<Timeseries> hcs2;
    private List<Timeseries> hum;
    private List<Timeseries> tmp;
    private List<Timeseries> voice;

    public List<Timeseries> getHcs1() {
        return hcs1;
    }

    public void setHcs1(List<Timeseries> hcs1) {
        this.hcs1 = hcs1;
    }

    public List<Timeseries> getHcs2() {
        return hcs2;
    }

    public void setHcs2(List<Timeseries> hcs2) {
        this.hcs2 = hcs2;
    }

    public List<Timeseries> getHum() {
        return hum;
    }

    public void setHum(List<Timeseries> hum) {
        this.hum = hum;
    }

    public List<Timeseries> getTmp() {
        return tmp;
    }

    public void setTmp(List<Timeseries> tmp) {
        this.tmp = tmp;
    }

    public List<Timeseries> getVoice() {
        return voice;
    }

    public void setVoice(List<Timeseries> voice) {
        this.voice = voice;
    }
}
