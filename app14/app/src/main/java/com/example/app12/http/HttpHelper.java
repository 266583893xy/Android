package com.example.app12.http;

import com.alibaba.fastjson.JSONObject;
import com.example.app12.TBRpc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/// 这个类是上个学期我们学习java的原生HTTP请求工具
public class HttpHelper {
    public static String token = "";
    public static String deviceId = "4f024570-a31e-11ef-a056-bf2e98873fe5";


    public static String doPost(String URL, String json, List<Header> headers){
        OutputStreamWriter out = null;
        BufferedReader in = null;
        StringBuilder result = new StringBuilder();
        HttpURLConnection conn = null;
        try{
            URL url = new URL(URL);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            //发送POST请求必须设置为true
            conn.setDoOutput(true);
            conn.setDoInput(true);
            //设置连接超时时间和读取超时时间
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(10000);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Accept", "application/json");
            if (headers != null && headers.size() > 0) {
                for (Header header : headers) {
                    conn.setRequestProperty(header.getPropName(), header.getPropValue());
                }
            }
            //获取输出流
            out = new OutputStreamWriter(conn.getOutputStream());
            out.write(json);
            out.flush();
            out.close();
            //取得输入流，并使用Reader读取
            if (200 == conn.getResponseCode()){
                in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
                String line;
                while ((line = in.readLine()) != null){
                    result.append(line);
                }
            }else{
                System.out.println("ResponseCode is an error code:" + conn.getResponseCode());
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                if(out != null){
                    out.close();
                }
                if(in != null){
                    in.close();
                }
            }catch (IOException ioe){
                ioe.printStackTrace();
            }
        }
        return result.toString();
    }

    public static String doGet(String URL, List<Header> headers){
        HttpURLConnection conn = null;
        InputStream is = null;
        BufferedReader br = null;
        StringBuilder result = new StringBuilder();
        try{
            //创建远程url连接对象
            URL url = new URL(URL);
            //通过远程url连接对象打开一个连接，强转成HTTPURLConnection类
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            //设置连接超时时间和读取超时时间
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(60000);
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Content-Type", "application/json");
            if (headers != null && headers.size() > 0) {
                for (Header header : headers) {
                    conn.setRequestProperty(header.getPropName(), header.getPropValue());
                }
            }
            //发送请求
            conn.connect();
            //通过conn取得输入流，并使用Reader读取
            if (200 == conn.getResponseCode()){
                is = conn.getInputStream();
                br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                String line;
                while ((line = br.readLine()) != null){
                    result.append(line);
                }
            }else{
                System.out.println("ResponseCode is an error code:" + conn.getResponseCode());
            }
        }catch (MalformedURLException e){
            e.printStackTrace();
        }catch (IOException e){
            e.printStackTrace();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                if(br != null){
                    br.close();
                }
                if(is != null){
                    is.close();
                }
            }catch (IOException ioe){
                ioe.printStackTrace();
            }
            conn.disconnect();
        }
        return result.toString();
    }

    //手动实现获取传感器的方法
    public static String fetch() {
        String url = "http://10.204.12.81/api/plugins/telemetry/DEVICE/" + deviceId + "/values/timeseries";
        Header header = new Header();
        header.setPropName("X-Authorization");
        header.setPropValue("Bearer " + token);
        List<Header> headers = new ArrayList<>();
        headers.add(header);
        return doGet(url, headers);
    }
    public static String sendRPC(String method, String params){
        String url = "http://10.204.12.81" + String.format("/api/plugins/rpc/oneway/%s", deviceId);
        Header header = new Header();
        String value = "Bearer " + token;
        System.out.println(value);
        header.setPropName("X-Authorization");
        header.setPropValue(value);
        List<Header> headerList = new ArrayList<>();
        headerList.add(header);
        TBRpc tbRpc = new TBRpc();
        tbRpc.setMethod(method);
        tbRpc.setParams(params);
        String json = JSONObject.toJSONString(tbRpc);
        return doPost(url, json, headerList);
    }

}
