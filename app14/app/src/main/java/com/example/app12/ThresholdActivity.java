package com.example.app12;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ThresholdActivity extends AppCompatActivity {
    private EditText tmpET;
    private EditText humET;
    private EditText voiceET;
    private Button okBtn;
    private Button cancelBtn;
    private SharedPreferences sp;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_threshold);
        //初始化
        tmpET = findViewById(R.id.threshold_et_tmp);
        humET = findViewById(R.id.threshold_et_hum);
        voiceET = findViewById(R.id.threshold_et_voice);
        okBtn = findViewById(R.id.threshold_et_ok);
        cancelBtn = findViewById(R.id.threshold_et_cancel);
        sp = getSharedPreferences("threshold", MODE_PRIVATE);
        tmpET.setText(sp.getString("tmp_th", "30"));
        humET.setText(sp.getString("hum_th", "50"));
        voiceET.setText(sp.getString("voice_th", "100"));

        //绑定点击事件
        okBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //todo 1 获取当前数据值
                String tmpTh = tmpET.getText().toString();
                String humTh = humET.getText().toString();
                String voiceTh = humET.getText().toString();

                //todo 2 保存到sp里面
                SharedPreferences.Editor edit = sp.edit();
                edit.putString("tmp_th", tmpTh);
                edit.putString("hum_th", humTh);
                edit.putString("voice_th", voiceTh);
                //返回上一层
                onBackPressed();
                Toast.makeText(ThresholdActivity.this,"阈值已保存",Toast.LENGTH_SHORT).show();
            }
        });


    }
}