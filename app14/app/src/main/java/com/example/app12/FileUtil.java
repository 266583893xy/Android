package com.example.app12;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileUtil {
    /*
     * 写文件
     * */
    public static void save(Context ctx, String filename, String content) {
        //这里我们使用私有模式,创建出来的文件只能被本应用访问,还会覆盖原文件哦
        try {
            FileOutputStream output = ctx.openFileOutput(filename, Context.MODE_PRIVATE);
            output.write(content.getBytes());  // 将String字符串以字节流的形式写入到输出流中
            output.close();         // 关闭输出流
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*
     *  读文件
     * */
    public static String read(Context ctx, String filename) {
        //打开文件输入流
        StringBuilder sb = new StringBuilder("");
        try {
            FileInputStream input = ctx.openFileInput(filename);
            byte[] temp = new byte[1024];
            int len = 0;
            //读取文件内容:
            while ((len = input.read(temp)) > 0) {
                sb.append(new String(temp, 0, len));
            }
            //关闭输入流
            input.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

}
