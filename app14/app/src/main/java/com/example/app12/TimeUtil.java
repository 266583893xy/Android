package com.example.app12;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeUtil {

    public static String getTime(String date) {
        return new SimpleDateFormat("HH:mm").format(new Date(date));
    }


}
