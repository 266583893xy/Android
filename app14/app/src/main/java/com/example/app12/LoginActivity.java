package com.example.app12;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.alibaba.fastjson.JSONObject;
import com.example.app12.http.HttpHelper;

import java.util.ArrayList;

public class LoginActivity extends AppCompatActivity {
    private EditText usernameET;
    private EditText passwordET;

    private Button signupBtn;
    private Button loginBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        //初始化控件
        usernameET = findViewById(R.id.login_et_username);
        passwordET = findViewById(R.id.login_tv_password);
        signupBtn = findViewById(R.id.login_btn_signup);
        loginBtn = findViewById(R.id.login_btn_login);

        //点击事件
        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //跳转至注册界面
                Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
                startActivity(intent);
            }
        });
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //获取用户输入的信息并验证信息
                String username = usernameET.getText().toString();
                String password = passwordET.getText().toString();
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "请输入用户名和密码", Toast.LENGTH_SHORT).show();
                    return;
                }
                //获取用户注册信息
                String json = FileUtil.read(getApplication(), "user");
                User user = JSONObject.parseObject(json, User.class);
                //对比信息完成登录
                if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                    //用网络请求登录云平台，登陆成功之后跳转到主界面
                    Thread thread = new Thread(new Runnable() {
                        @Override
                        public void run() {
                            //登录云平台
                            TBLogin tbLogin = new TBLogin();
                            tbLogin.setUsername("tenant@thingsboard.org");
                            tbLogin.setPassword("tenant");
                            String json = JSONObject.toJSONString(tbLogin);
                            String url = "http://10.204.12.81/api/auth/login";
                            String res = HttpHelper.doPost(url, json, new ArrayList<>());
                            TBLoginRes tbLoginRes = JSONObject.parseObject(res, TBLoginRes.class);
                            if (tbLoginRes == null) {
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Toast.makeText(LoginActivity.this, "云平台登陆失败", Toast.LENGTH_SHORT).show();
                                    }
                                });
                                return;
                            }
                            String token = tbLoginRes.getToken();
                            //保存token
                            HttpHelper.token = token;
                            //实现跳转
                            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                            startActivity(intent);

                        }
                    });
                    thread.start();
                } else {
                    Toast.makeText(LoginActivity.this, "用户名密码错误", Toast.LENGTH_SHORT).show();

                }
            }
        });


    }
}