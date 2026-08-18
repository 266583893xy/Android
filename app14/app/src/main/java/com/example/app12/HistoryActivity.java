package com.example.app12;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import com.example.app12.chart.LineChartRender;
import com.example.app12.dao.MySQLiteOpenHelper;
import com.example.app12.dao.Page;
import com.example.app12.dao.PageCondition;
import com.example.app12.dao.Sort;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {
    private ListView listView;
    private HistoryAdapter historyAdapter;
    private DataDAO dao;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        //初始化
        listView = findViewById(R.id.history_list_view);
        //初始化DAO和图画工具
        MySQLiteOpenHelper mySQLiteOpenHelper = new MySQLiteOpenHelper(getApplication());
        dao = new DataDAO(mySQLiteOpenHelper.getWritableDatabase());
        //分页查询
        PageCondition pageCondition = new PageCondition("id", Sort.DESC, 0, 10);
        Page<DataPO> page = dao.page(pageCondition);
        List<DataPO> dataPOList = page.getContent();
        historyAdapter =new HistoryAdapter();
        historyAdapter.setDataPOList(dataPOList);
        historyAdapter.setLayoutInflater(getLayoutInflater());
        listView.setAdapter(historyAdapter);

    }
}