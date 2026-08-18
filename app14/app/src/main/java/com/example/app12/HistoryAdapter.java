package com.example.app12;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class HistoryAdapter extends BaseAdapter {
    private List<DataPO> dataPOList;
    private LayoutInflater layoutInflater;

    public void setDataPOList(List<DataPO> dataPOList) {
        this.dataPOList = dataPOList;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.layoutInflater = layoutInflater;
    }


    @Override
    public int getCount() {
        return dataPOList.size();
    }

    @Override
    public Object getItem(int i) {
        return dataPOList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return dataPOList.get(i).getId();
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        //todo 1 获取当前行数据
        DataPO dataPO = dataPOList.get(i);
        //todo 2 根据模板创建Java对象
        view = layoutInflater.inflate(R.layout.history_item, viewGroup, false);
        TextView tmpTV = view.findViewById(R.id.history_item_tmp);
        TextView humTV = view.findViewById(R.id.history_item_hum);
        TextView voiceTV = view.findViewById(R.id.history_item_noise);
        TextView timeTV = view.findViewById(R.id.history_item_time);
        TextView hcs1TV = view.findViewById(R.id.history_item_hcs1);
        TextView hcs2TV = view.findViewById(R.id.history_item_hcs2);

        //todo 3 适配数据
        tmpTV.setText(dataPO.getTmp());
        humTV.setText(dataPO.getHum());
        voiceTV.setText(dataPO.getVoice());
        hcs1TV.setText(dataPO.getHcs1());
        hcs2TV.setText(dataPO.getHcs2());

        timeTV.setText(TimeUtil.getTime(dataPO.getCreatAt()));
        return view;
    }
}
