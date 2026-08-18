package com.example.app12;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.alibaba.fastjson.JSONObject;
import com.example.app12.chart.BaseLineData;
import com.example.app12.chart.ChartOption;
import com.example.app12.chart.LineChartRender;
import com.example.app12.dao.MySQLiteOpenHelper;
import com.example.app12.dao.PageCondition;
import com.example.app12.dao.Sort;
import com.example.app12.http.HttpHelper;
import com.github.mikephil.charting.charts.LineChart;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView thresholdTV;
    private TextView historyTV;
    private TextView hcs1TV;
    private TextView hcs2TV;
    private TextView humTV;
    private TextView tmpTV;
    private TextView voiceTV;

    private TextView booking1TV;
    private TextView booking2TV;
    private LineChart lineChart;
    private Timer timer;
    private DataDAO dao;
    private LineChartRender lineChartRender;
    private DataPO dataPO;
    private SharedPreferences sp;
    private boolean isBooking = false; // 初始状态设为未预约

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //初始化控件
        thresholdTV = findViewById(R.id.main_tv_threshold);
        historyTV = findViewById(R.id.main_tv_history);
        hcs1TV = findViewById(R.id.main_tv_hcs1);
        hcs2TV = findViewById(R.id.main_tv_hcs2);
        humTV = findViewById(R.id.main_tv_hum);
        tmpTV = findViewById(R.id.main_tv_tmp);
        voiceTV = findViewById(R.id.main_tv_noise);
        booking1TV = findViewById(R.id.main_tv_booking1);
        booking2TV = findViewById(R.id.main_tv_booking2);
        lineChart = findViewById(R.id.main_tv_chart);
        sp = getSharedPreferences("threshold", MODE_PRIVATE);
        //初始化DAO和图画工具
        MySQLiteOpenHelper mySQLiteOpenHelper = new MySQLiteOpenHelper(getApplication());
        dao = new DataDAO(mySQLiteOpenHelper.getWritableDatabase());
        lineChartRender = new LineChartRender(lineChart);
        //绑定点击事件
        historyTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
                startActivity(intent);
            }
        });
        thresholdTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, ThresholdActivity.class);
                startActivity(intent);
            }
        });

      booking1TV.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            // 获取 hcs1TV 的文本内容，并去除可能的空格后转换为字符串进行比较
            String hcs1Value = hcs1TV.getText().toString().trim();
            if (hcs1Value.equals("1")) {
                // 如果 hcs1 为 1，则显示无法预约的消息（可选）
               Toast.makeText(MainActivity.this, "座位1有人，无法预约", Toast.LENGTH_SHORT).show();
                // 不更改 isBooking 的值，也不更改 booking1TV 的文本
                return;
            }
            String currentText1 = booking1TV.getText().toString().trim();
            if ("预约1".equals(currentText1)) {
                // 预约 -> 取消，关闭LED
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        HttpHelper.sendRPC("booking1", "LED2_STATE_OFF");
                    }

                }).start();
                booking1TV.setText("取消");
                Toast.makeText(MainActivity.this, "预约成功", Toast.LENGTH_SHORT).show();
                isBooking = true;
            } else if ("取消".equals(currentText1)) {
                // 取消 -> 预约，打开LED
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        HttpHelper.sendRPC("booking1", "LED2_STATE_ON");
                    }
                }).start();
                booking1TV.setText("预约1");
                Toast.makeText(MainActivity.this, "取消预约", Toast.LENGTH_SHORT).show();
                isBooking = false;
            }
        }
      });
        booking2TV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取 hcs1TV 的文本内容，并去除可能的空格后转换为字符串进行比较
                String hcs2Value = hcs2TV.getText().toString().trim();
                if (hcs2Value.equals("1")) {
                    // 如果 hcs1 为 1，则显示无法预约的消息（可选）
                    Toast.makeText(MainActivity.this, "座位2有人，无法预约", Toast.LENGTH_SHORT).show();
                    // 不更改 isBooking 的值，也不更改 booking1TV 的文本
                    return;
                }
                String currentText2 = booking2TV.getText().toString().trim();
                if ("预约2".equals(currentText2)) {
                    // 预约 -> 取消，关闭LED
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            HttpHelper.sendRPC("booking2", "LED3_STATE_OFF");
                        }

                    }).start();
                    booking2TV.setText("取消");
                    Toast.makeText(MainActivity.this, "预约成功", Toast.LENGTH_SHORT).show();
                    isBooking = true;
                } else if ("取消".equals(currentText2)) {
                    // 取消 -> 预约，打开LED
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            HttpHelper.sendRPC("booking2", "LED3_STATE_ON");
                        }
                    }).start();
                    booking2TV.setText("预约2");
                    Toast.makeText(MainActivity.this, "取消预约", Toast.LENGTH_SHORT).show();
                    isBooking = false;
                }
            }
        });
//        booking2TV.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                // 获取 hcs2TV 的文本内容，并去除可能的空格后转换为字符串进行比较
//                String hcs1Value = hcs2TV.getText().toString().trim();
//                if (hcs1Value.equals("1")) {
//                    // 如果 hcs1 为 1，则显示无法预约的消息（可选）
//                    Toast.makeText(MainActivity.this, "座位2有人，无法预约", Toast.LENGTH_SHORT).show();
//                    // 不更改 isBooking 的值，也不更改 booking2TV 的文本
//                    return;
//                }
//                if (isBooking) {
//                    booking2TV.setText("取消");
//                } else {
//                    booking2TV.setText("预约2");
//                }
//                isBooking = !isBooking; // 切换状态
//            }
//        });
}
    @Override
    protected void onStart() {
        super.onStart();
        if (timer == null) {
            timer = new Timer();
        }
        TimerTask timerTask = new TimerTask() {
            @Override
            public void run() {
                task();
            }
        };
        timer.schedule(timerTask, 300, 3000);
    }


    //周期事件
    private void task() {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                //todo 1发送请求获取传感器和执行其的数据
                String data = HttpHelper.fetch();
                TBData tbData = JSONObject.parseObject(data, TBData.class);
                String hcs1 = tbData.getHcs1().get(0).getValue();
                String hcs2 = tbData.getHcs2().get(0).getValue();
                String hum = tbData.getHum().get(0).getValue();
                String tmp = tbData.getTmp().get(0).getValue();
                String voice = tbData.getVoice().get(0).getValue();

                //todo 2 实时刷新界面
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        hcs1TV.setText(hcs1);
                        hcs2TV.setText(hcs2);
                        humTV.setText(hum);
                        tmpTV.setText(tmp);
                        voiceTV.setText(voice);


                    }
                });
                //todo 3 将数据保存到数据库
                dataPO = new DataPO();
                dataPO.setHcs1(hcs1);
                dataPO.setHcs2(hcs2);
                dataPO.setHum(hum);
                dataPO.setTmp(tmp);
                dataPO.setVoice(voice);
                //todo 3.5 在这里进行控制策略
                control();

                dataPO.setCreatAt(new Date().toString());
                dao.add(dataPO);
                // todo 4 获取5条数据显示成折线图
                PageCondition pageCondition = new PageCondition("id", Sort.DESC, 0, 5);
                List<DataPO> content = dao.page(pageCondition).getContent();
                if (content.size() == 5) {
                    //确定有五条数据再画成折线图
                    //转换图像坐标对象
                    List<BaseLineData> hcs1LineDataList = new ArrayList<>();
                    List<BaseLineData> hcs2LineDataList = new ArrayList<>();
                    for (DataPO po : content) {
                        hcs1LineDataList.add(new BaseLineData(TimeUtil.getTime(po.getCreatAt()), po.getHcs1()));
                        hcs2LineDataList.add(new BaseLineData(TimeUtil.getTime(po.getCreatAt()), po.getHcs2()));
                    }
                    ChartOption hcsr1CharOption = new ChartOption("位置1", Color.BLUE, Color.BLUE);
                    ChartOption hcsr2CharOption = new ChartOption("位置2", Color.RED, Color.RED);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            lineChartRender.clear();
                            lineChartRender.addLine(hcs1LineDataList, hcsr1CharOption);
                            lineChartRender.addLine(hcs2LineDataList, hcsr2CharOption);
                            lineChartRender.render();
                        }
                    });

                }
            }
        });
        thread.start();
    }

    private void control() {

        //todo 1获取当前数据
        String hcs1 = dataPO.getHcs1();
        String hcs2 = dataPO.getHcs2();
        Double hcs1Value = Double.valueOf(hcs1);
        Double hcs2Value = Double.valueOf(hcs2);

        //todo 2 获取阈值数据
//        String tmpTH = sp.getString("tmp_th", "30");
//        String humTH = sp.getString("hum_th", "50");
//        Double tmpTHValu = Double.valueOf(tmpTH);
//        Double humTHValu = Double.valueOf(humTH);


        //todo 3 得出控制策略并下发
        if (hcs1Value.equals("0")) {
            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    final String currentText1 = booking1TV.getText().toString().trim();
                    if (currentText1.equals("取消")) {
                        //todo 亮红灯
                        HttpHelper.sendRPC("booking1", "LED2_STATE_OFF");
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
//                            booking1TV.setText("预约1");

                            }
                        });

                    } else {
                        //todo 亮黄灯
                        HttpHelper.sendRPC("booking1", "LED2_STATE_ON");
                        runOnUiThread(new Runnable() {

                            @Override
                            public void run() {
//                            booking1TV.setText("取消");

                            }
                        });
                    }
                    final String currentText2 = booking2TV.getText().toString().trim();
                    if (currentText2.equals("取消")) {
                        //todo 打开风扇
                        HttpHelper.sendRPC("booking2", "LED3_STATE_OFF");
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
//                            booking1TV.setText("预约1");

                            }
                        });

                    } else {
                        //todo 关闭风扇
                        HttpHelper.sendRPC("booking2", "LED3_STATE_ON");
                        runOnUiThread(new Runnable() {

                            @Override
                            public void run() {
//                            booking1TV.setText("取消");

                            }
                        });
                    }
//                final String currentText2 = booking2TV.getText().toString().trim();
//                if ("取消".equals(currentText2) ) {
//                    //todo 打开风扇
//                    HttpHelper.sendRPC("booking2", "LED3_STATE_OFF");
//                    runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
//                            booking2TV.setText("取消");
//                        }
//                    });
//
//                } else {
//                    //todo 关闭风扇
//                    HttpHelper.sendRPC("booking2", "LED3_STATE_ON");
//                    runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
//                            booking2TV.setText("预约2");
//                        }
//                    });
//                }
                }
            });
            thread.start();
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

}
