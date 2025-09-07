package com.lcworld.haiwainet.framework.util;

import android.text.TextUtils;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public final class DateUtils {

    public static SimpleDateFormat yyyy = new SimpleDateFormat("yyyy");
    public static SimpleDateFormat MM = new SimpleDateFormat("MM");
    public static SimpleDateFormat yyyy_MM_dd_HHmmss = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static SimpleDateFormat HHmm = new SimpleDateFormat("HH:mm");
    public static SimpleDateFormat yyyyMMdd = new SimpleDateFormat("yyyy/M/d");

    public static String getSimpleDateFormat(SimpleDateFormat simpleDateFormat, String time) {
        if (TextUtils.isEmpty(time)) {
            return "";
        }
        try {
            long t = Long.parseLong(time);
            return simpleDateFormat.format(t);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String getSimpleDateFormat(SimpleDateFormat simpleDateFormat, long time) {
        Date date = new Date();
        date.setTime(time);
        return simpleDateFormat.format(date);
    }

    public static String getCurrentDateFormat(SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat.format(new Date());
    }

    public static String formatVideoLength(long second) {
        long hour = second / 3600;
        long minute = (second - hour * 3600) / 60;
        second = second - hour * 3600 - minute * 60;
        String h = hour < 10 ? "0" + hour : hour + "";
        String m = minute < 10 ? "0" + minute : minute + "";
        String s = second < 10 ? "0" + second : second + "";
        if ("00".equals(h)) {
            return m + ":" + s;
        } else {
            return h + ":" + m + ":" + s;
        }
    }

    public static long deserializeDate(String date, SimpleDateFormat simpleDateFormat) {
        try {
            return simpleDateFormat.parse(date).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * 时间转化 UTC 格式
     *
     * @param timeLong long型时间
     * @return string 时间
     */
    public static String getUTCTime(long timeLong) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
//        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        format.setTimeZone(TimeZone.getTimeZone("Etc/GMT-8"));
        return format.format(new Date(timeLong));
    }

    public static String getUTCTime(String timeLong) {
        if (StringUtil.isNotNull(timeLong)) {
            return getUTCTime(Long.parseLong(timeLong));
        } else {
            return getUTCTime(0);
        }
    }
    public static String getDateCatalog() {
        Calendar calendar = Calendar.getInstance();
        // 上传文件的目录，按功能模块分
        String year = String.valueOf(calendar.get(Calendar.YEAR));
        String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
        String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
        String fileCatalog = File.separator + year + File.separator + month + File.separator + day+File.separator;
        return fileCatalog;
    }
}
