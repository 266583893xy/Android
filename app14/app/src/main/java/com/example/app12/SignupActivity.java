package com.example.app12;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.alibaba.fastjson.JSONObject;

public class SignupActivity extends AppCompatActivity {

    private EditText usernameET;
    private EditText passwordET;
    private EditText mobileET;
    private EditText bedroomET;

    private Button backBtn;
    private Button submitBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        usernameET = findViewById(R.id.signup_tv_username);
        passwordET = findViewById(R.id.signup_tv_password);
        mobileET = findViewById(R.id.signup_tv_mobile);
        bedroomET = findViewById(R.id.signup_tv_bedroom);
        backBtn = findViewById(R.id.signup_btn_back);
        submitBtn = findViewById(R.id.signup_btn_submit);
        //点击事件
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                User user = new User();
                user.setUsername(usernameET.getText().toString());
                user.setPassword(passwordET.getText().toString());
                user.setMobile(mobileET.getText().toString());
                user.setBedroom(bedroomET.getText().toString());
                //非空验证
                if (user.getUsername().isEmpty() ||
                        user.getPassword().isEmpty() ||
                        user.getMobile().isEmpty() ||
                        user.getBedroom().isEmpty()
                ) {
                    Toast.makeText(SignupActivity.this, "请输入完整信息", Toast.LENGTH_SHORT).show();
                    return;
                }
                //保存注册信息
                String json = JSONObject.toJSONString(user);
                FileUtil.save(getApplication(), "user", json);
                //返回登录界面 注册成功
                onBackPressed();
                Toast.makeText(SignupActivity.this, "注册成功", Toast.LENGTH_SHORT).show();

            }
        });

    }



}