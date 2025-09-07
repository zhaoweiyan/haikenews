package com.lcworld.haiwainet.framework.util;


import android.app.DatePickerDialog;
import android.app.DatePickerDialog.OnDateSetListener;
import android.app.TimePickerDialog;
import android.app.TimePickerDialog.OnTimeSetListener;
import android.content.Context;
import android.text.TextUtils;
import android.widget.DatePicker;
import android.widget.TimePicker;
import android.widget.Toast;

import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public final class DateUtil {
    public static SimpleDateFormat HHmmss = new SimpleDateFormat("HH:mm:ss");
    public static SimpleDateFormat HHmmssNoColon = new SimpleDateFormat("HHmmss");
    public static SimpleDateFormat yyyyMMddHHmmss = new SimpleDateFormat("yyyyMMddHHmmss");

    public static SimpleDateFormat MMddYYYYHHmmss = new SimpleDateFormat("MMddyyyyHHmmss");
    public static SimpleDateFormat MMddHHmmss = new SimpleDateFormat("MMddHHmmss");
    public static SimpleDateFormat yyyyMMdd = new SimpleDateFormat("yyyy-MM-dd");
    public static SimpleDateFormat yMd = new SimpleDateFormat("yy/MM/dd");
    public static SimpleDateFormat yyyyMMdd_chinese = new SimpleDateFormat("yyyy年MM月dd日");
    public static SimpleDateFormat MMdd_chinese = new SimpleDateFormat("MM月dd日");
    public static SimpleDateFormat shortyyyyMMdd = new SimpleDateFormat("yyyyMMdd");

    public static SimpleDateFormat yyyy_MM_dde = new SimpleDateFormat("yyyy-MM-dd E");
    public static SimpleDateFormat yyyy = new SimpleDateFormat("yyyy");
    public static SimpleDateFormat MM = new SimpleDateFormat("MM");
    public static SimpleDateFormat yyyyMMddHHmm = new SimpleDateFormat("yyyy.MM.dd HH:mm");
    public static SimpleDateFormat MMddHHmm = new SimpleDateFormat("MM-dd HH:mm");
    public static SimpleDateFormat yyyy_MM_dd_HHmmss = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static SimpleDateFormat yyyyMMdd_HHmmss = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
    public static SimpleDateFormat MMdd_HHmmss = new SimpleDateFormat("MM/dd HH:mm:ss");
    public static SimpleDateFormat yyyy_MM_dd_HHmm = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    public static SimpleDateFormat yyyy_MM_dd = new SimpleDateFormat("yyyy-MM-dd");
    public static SimpleDateFormat MM_dd_HHmmss = new SimpleDateFormat("MM-dd HH:mm:ss");
    public static SimpleDateFormat HHmm = new SimpleDateFormat("HH:mm");

    public static SimpleDateFormat Y_M_D_H_M = new SimpleDateFormat("yyyy.MM.dd  HH:mm");
    public static SimpleDateFormat Y_M_D = new SimpleDateFormat("yyyy.MM.dd");
    public static SimpleDateFormat H_M = new SimpleDateFormat("HH:mm");
    public static SimpleDateFormat M_S = new SimpleDateFormat("mm:ss");

    public static String getCurrentYear() {
        return yyyy.format(new Date());
    }

    public static String getCurrentMonth() {
        return MM.format(new Date());
    }


    public static String getCurrentDateTimeyyyyMMddHHmmss() {
        return yyyy_MM_dd_HHmmss.format(new Date());
    }

    public static String getCurrentDateTimeyyyyMMdd() {
        return yyyyMMdd.format(new Date());
    }


    /**
     * 将这种类型yyyy.MM.dd HH:mm的时间转化为long类型的
     *
     * @param dateTime
     * @return
     */
    public static long getStringFormatLong(String dateTime) {
        if (TextUtils.isEmpty(dateTime)) {
            return 0;
        } else {
            long yMdhm;
            try {
                yMdhm = yyyy_MM_dd.parse(dateTime).getTime();
                return yMdhm;
            } catch (ParseException e) {
                return 0;
            }
        }

    }

    public static String getLiveStartTime(long publishTime) {
        String formatTime = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(publishTime));
        SimpleDateFormat formatYear = new SimpleDateFormat("M月-d日", Locale.getDefault());
        if (formatYear.format(new Date(publishTime)).equals(formatYear.format(new Date(System.currentTimeMillis())))) {
            return "今天 " + formatTime;
        } else {
            return formatYear.format(new Date(publishTime)) + " " + formatTime;
        }
    }

    public static long getFormatLong(String dateTime) {
        if (TextUtils.isEmpty(dateTime)) {
            return 0;
        } else {
            long yMdhm;
            try {
                yMdhm = yyyy_MM_dd.parse(dateTime).getTime();
                return yMdhm;
            } catch (ParseException e) {
                return 0;
            }
        }

    }

    /**
     * 将long类型的转化为这种类型yyyy.MM.dd HH:mm的时间
     *
     * @param dateTime
     * @return
     */
    public static String getStringFormatLong(SimpleDateFormat dateFormat, long dateTime) {
        if (dateTime == 0) {
            return "";
        }
        String string;
        Date date = new Date(dateTime);
        string = dateFormat.format(date);
        return string;
    }

    /**
     * 将string 类型的转化为这种类型yyyy.MM.dd HH:mm的时间,是今天的话返回HH:mm
     *
     * @param dateTime isVisibleToday   是否区分是不是今天   --后台发的活动没有创建时间
     * @return
     */
    public static String getStringTime(String dateTime, Boolean isVisibleToday) {
        if (!TextUtils.isEmpty(dateTime)) {
            long longTime = Long.parseLong(StringUtil.setStrText(dateTime));
            if (isVisibleToday) {
                if (isToday(longTime)) {
                    return getStringFormatLong(H_M, longTime);
                } else {
                    return getStringFormatLong(Y_M_D_H_M, longTime);
                }
            } else {
                return getStringFormatLong(Y_M_D_H_M, longTime);
            }
        } else {
            return "";
        }

    }

    /**
     * @param dateTime isVisibleToday   是否区分是不是今天
     * @return
     */
    public static String getStringTime(long dateTime) {
        if (isToday(dateTime)) {
            return getStringFormatLong(H_M, dateTime);
        } else if (isNowYear(dateTime)) {
            return getStringFormatLong(MMddHHmm, dateTime);
        } else {
            return getStringFormatLong(yyyy_MM_dd_HHmm, dateTime);
        }
    }


    /**
     * 判断时间是不是今天
     *
     * @param dateTime
     * @return 是返回true，不是返回false
     */
    private static boolean isToday(long dateTime) {
        //当前时间
        Date now = new Date();
        //获取今天的日期
        String nowDay = Y_M_D.format(now);
        Date date = new Date(dateTime);
        //对比的时间
        String day = Y_M_D.format(date);

        return day.equals(nowDay);
    }

    /**
     * 判断时间是不是今年
     *
     * @param dateTime
     * @return 是返回true，不是返回false
     */
    private static boolean isNowYear(long dateTime) {
        //当前时间
        Date now = new Date();
        //获取今天的日期
        String nowDay = yyyy.format(now);
        Date date = new Date(dateTime);
        //对比的时间
        String day = yyyy.format(date);

        return day.equals(nowDay);
    }

    /**
     * 将这种类型yyyy-MM-dd HH:mm:ss的时间转化为long类型的
     *
     * @param serverTimeString
     * @return
     */
    public static long getMillisecondsFromString(String serverTimeString) {
        if (null != serverTimeString && !"".equals(serverTimeString)) {
            return 0;
        }

        long millisecond;
        try {
            millisecond = yyyy_MM_dd_HHmmss.parse(serverTimeString).getTime();
            return millisecond;
        } catch (ParseException e) {
            return 0;
        }
    }

    public static String getTodayDate() {
        return yyyyMMdd.format(new Date());
    }

    public static String getTodayDateChinese() {
        return yyyyMMdd_chinese.format(new Date());
    }

    public static String getTodayDate(String date) {
        try {
            Date d = yyyyMMdd.parse(date);
            return yyyyMMdd_chinese.format(d);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;
    }

    /**
     * 获取一个月前的日期
     *
     * @return
     */
    public static String getLastMonth() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.MONTH, -1);
        String monthAgo = simpleDateFormat.format(calendar.getTime());
        return monthAgo;
    }


    public static String getWeekDate(String date) {
        try {
            Date d = yyyyMMdd.parse(date);
            return MMdd_chinese.format(d);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;
    }

    /**
     * 获取指定格式的当前时间yyyy-MM-dd HH:mm:ss
     */
    public static String currentDateByFormat(String format) {
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.CHINA);
        return sdf.format(new Date());
    }

    public static String getLastRefreshTime(Context context) {
        long lastData = SharedPrefHelper.getInstance(context).getLastRefreshTime();
        if (lastData == 0) {
            return DateUtil.currentDateByFormat("MM-dd HH:mm:ss");
        } else {
            SimpleDateFormat formatter = new SimpleDateFormat("MM-dd HH:mm:ss");
            return formatter.format(lastData);
        }
    }

    public static String getCurrentDate() {
        Date date = new Date();
        return yyyyMMdd.format(date);
    }

    /**
     * 将毫秒数转化成yyyy-MM-dd HH:mm:ss类型的日期
     *
     * @param milliseconds
     * @return
     */
    public static String getStringDateFromMilliseconds(long milliseconds) {
        if (milliseconds == 0) {
            return "";
        }

        String string;
        Date date = new Date(milliseconds);
        string = yyyy_MM_dd_HHmmss.format(date);
        return string;
    }

    /**
     * 将毫秒数转化成yyyy-MM-dd HH:mm:ss类型的日期
     *
     * @param milliseconds
     * @return
     */
    public static String getOnlyDateFromMilliseconds(long milliseconds) {
        if (milliseconds == 0) {
            return "";
        }

        String string;
        Date date = new Date(milliseconds);
        string = yyyyMMdd.format(date);
        return string;
    }

    public static String getTime(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                return getCurrentDateTimeyyyyMMddHHmmss();
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                Date date = new Date(timeSum);
                return yyyyMMddHHmmss.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return getCurrentDateTimeyyyyMMddHHmmss();
        }
    }

    public static String getyyyy_MM_ddTime(Date date) {
        return yyyyMMdd.format(date);
    }


    public static String getTimeyyyy_MM_dd_HH_mm_ss(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                return yyyy_MM_dd_HHmmss.format(new Date());
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                Date date = new Date(timeSum);
                return yyyy_MM_dd_HHmmss.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return yyyy_MM_dd_HHmmss.format(new Date());
        }
    }

    /**
     * 将"yyyy-MM-dd HH:mm:ss"转换成Date
     *
     * @param timeStr
     * @return
     */
    public static Date getDateFromyyyy_MM_dd_HHmmss(String timeStr) {
        Date date = new Date();
        try {
            if (!TextUtils.isEmpty(timeStr)) {
                date = yyyy_MM_dd_HHmmss.parse(timeStr);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;

    }


    /**
     * 根据毫秒数 获取天数
     *
     * @param millisSeconds
     * @return
     */
    public static String getStringFromMillisSeconds(long millisSeconds) {
        String string = "";
        long days = millisSeconds / 1000 / 60 / 60 / 24;
        long hours = (millisSeconds - days * 24 * 60 * 60 * 1000) / 1000 / 60 / 60;
        long mins = (millisSeconds - days * 24 * 60 * 60 * 1000 - hours * 60 * 60 * 1000) / 1000 / 60;
        long seconds = (millisSeconds - days * 24 * 60 * 60 * 1000 - hours * 60 * 60 * 1000 - mins * 60 * 1000) / 1000;
        string = days + "天" + hours + "小时" + mins + "分钟" + seconds + "秒";
        return string;
    }

    public static String getTimeMMddYYYYHHmmss(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                return MMddYYYYHHmmss.format(new Date());
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                Date date = new Date(timeSum);
                return MMddYYYYHHmmss.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return MMddYYYYHHmmss.format(new Date());
        }
    }

    public static String getTimeMMddHHmmss(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                return MMddHHmmss.format(new Date());
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                Date date = new Date(timeSum);
                return MMddHHmmss.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return MMddHHmmss.format(new Date());
        }
    }

    public static long getTimeLong(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                return new Date().getTime();
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                return timeSum;
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return new Date().getTime();
        }
    }


    public static String getDate(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                Date date = new Date();
                return shortyyyyMMdd.format(date);
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                Date date = new Date(timeSum);
                return shortyyyyMMdd.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return getDate(new Date());
        }
    }


    public static String getDateyyyy_MM_dd(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                Date date = new Date();
                return yyyyMMdd.format(date);
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                Date date = new Date(timeSum);
                return yyyyMMdd.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return getDate(new Date());
        }
    }


    public static String getOnlytime(String timeStr, long time) {
        try {
            if (TextUtils.isEmpty(timeStr)) {
                return HHmmssNoColon.format(new Date());
            } else {
                long timeSum = yyyyMMddHHmmss.parse(timeStr).getTime() + time;
                Date date = new Date(timeSum);
                return HHmmssNoColon.format(date);
            }
        } catch (ParseException e) {
            e.printStackTrace();
            return HHmmssNoColon.format(new Date());
        }
    }

    public static String getOnlytime(Date date) {
        return HHmmssNoColon.format(date);
    }

    public static String getDate(Date date) {
        return yyyyMMdd.format(date);
    }

    public static String getTime() {
        return HHmmss.format(new Date());
    }

    public static Long getCurrentMilliseconds() {
        return (new Date().getTime());
    }

    public static String formatDate(String date) {
        try {
            Date d = yyyyMMdd.parse(date);
            return yyyyMMdd.format(d);
        } catch (ParseException e) {
            return null;
        }
    }

    public static String formatDate2(long date) {
        return yMd.format(date);
    }

    public static String formatDate(SimpleDateFormat sdf, String date) {
        try {
            Date d = sdf.parse(date);
            String result = sdf.format(d);
            return result;
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Date addDate(Date dt, int num) {
        Calendar rightNow = Calendar.getInstance();
        rightNow.setTime(dt);
        rightNow.add(Calendar.DATE, num);// 你要加减的日
        Date result = rightNow.getTime();
        return result;
    }


    private static boolean isUse;// 是否已经调用过了
    private static boolean isUseTime;// 是否已经调用过了

    /**
     * 选择日期对话框：
     */
    public static void showDatePickerDialog(final Context context, String initBirth, final OnSelectDateListener onSelectDateListener, final boolean isTodayMore) {
        if (StringUtil.isNullOrEmpty(initBirth)) {
            initBirth = getOnlyDateFromMilliseconds(System.currentTimeMillis());
        }
        int chooseYear1 = 0;
        int chooseMonth1 = 0;
        int chooseDay1 = 0;
        try {
            chooseYear1 = Integer.parseInt(initBirth.substring(0, 4));
            if ("0".equals(initBirth.charAt(5) + "")) {
                chooseMonth1 = Integer.parseInt(initBirth.substring(6, 7));
            } else {
                chooseMonth1 = Integer.parseInt(initBirth.substring(5, 7));
            }
            if ("0".equals(initBirth.charAt(8) + "")) {
                chooseDay1 = Integer.parseInt(initBirth.substring(9, 10));
            } else {
                chooseDay1 = Integer.parseInt(initBirth.substring(8, 10));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        isUse = false;

        /**
         * 系统日期选择的dialog
         */
        DatePickerDialog datePicker = new DatePickerDialog(context, new OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                String mYear = year + "";
                String month = addZreoIfLessThanTen(monthOfYear + 1);
                String day = addZreoIfLessThanTen(dayOfMonth);
                if (!isUse) {
                    try {
                        if (isTodayMore) {
                            String date = mYear + "-" + month + "-" + day;
                            if (!yyyyMMdd.format(new Date()).equals(date) && yyyyMMdd.parse(date).getTime() < (new Date()).getTime()) {
                                Toast.makeText(context, "不能小于当前日期", Toast.LENGTH_SHORT).show();
                                isUse = true;
                                return;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (onSelectDateListener != null) {
                        onSelectDateListener.onSelectDate(mYear, month, day);
                    }
                    isUse = true;
                }
            }
        }, chooseYear1, (chooseMonth1 - 1), chooseDay1);
        datePicker.show();
    }

    public static Boolean isVisibleAdDate(String startDate, String endDate, String startHour, String endHour) {
        try {
            long nowDate = new Date().getTime();
            long startDate_l ;
            long endDate_l ;
            /**
             * 获取的是当天起始时刻的时间戳，所以endDate_l的值需要是endDate再增加一天才是想要的日期
             * 比如 startDate和endDate都是2025-02-20.那么想要和现在时刻对比值，则需要将endDate变成2025-02-21的0点整去对比
             */
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                startDate_l = LocalDate.parse(startDate).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli();
                endDate_l = LocalDate.parse(endDate).plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli();
            } else {
                startDate_l = yyyyMMdd.parse(startDate).getTime();
                // 使用旧的 Calendar API 增加一天
                Date originalEndDate = yyyyMMdd.parse(endDate);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(originalEndDate);
                calendar.add(Calendar.DAY_OF_YEAR, 1);
                endDate_l = calendar.getTime().getTime();
            }


            int nowHour;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                LocalTime nowTime = LocalTime.now();
                nowHour = nowTime.getHour();
            } else {
                Calendar calendar = Calendar.getInstance();
                nowHour = calendar.get(Calendar.HOUR_OF_DAY);
            }
            int startHour_i = Integer.parseInt(StringUtil.setIntText(startHour));
            int endHour_i = Integer.parseInt(StringUtil.setIntText(endHour));
            if (nowDate > startDate_l && nowDate < endDate_l && nowHour >= startHour_i && nowHour <= endHour_i) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    /**
     * 选择时间对话框：
     */
    public static void showTimePickerDialog(Context context, final OnSelectTimeListener onSelectTimeListener) {
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(System.currentTimeMillis());
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        isUseTime = false;
        /**
         * 系统日期选择的dialog
         */
        TimePickerDialog timePicker = new TimePickerDialog(context, new OnTimeSetListener() {

            @Override
            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                String mHour = addZreoIfLessThanTen(hourOfDay);
                String mMinute = addZreoIfLessThanTen(minute);

                if (!isUseTime) {
                    if (onSelectTimeListener != null) {
                        onSelectTimeListener.onSelectTime(mHour, mMinute);
                    }
                    isUseTime = true;
                }
            }
        }, hour, minute, true);

        LogUtils.d("sdgdfg");
        timePicker.show();
    }

    public interface OnSelectDateListener {
        public void onSelectDate(String year, String month, String day);
    }

    public interface OnSelectTimeListener {
        public void onSelectTime(String hour, String minute);
    }

    /**
     * 如果i小于10，添�?后生成string
     *
     * @param i
     * @return
     */
    public static String addZreoIfLessThanTen(int i) {
        String string = "";
        if (i < 10) {
            string = "0" + i;
        } else {
            string = i + "";
        }
        return string;
    }

    /**
     * 显示几个小时前,几分钟前
     * 2024年1月16日  王勇统一时间格式：本年度显示(月-日 小时:分钟:秒)，非本年度显示为(年-月-日 小时:分钟:秒）
     * 2024年0119  ，勇哥  --卡片就是：刚刚-XX分钟前- 月日 小时分秒-年月日 时分秒（没有XX小时前）
     * --详情就是：月日 时分秒        年月日 时分秒
     *
     * @param timeStr "2015-05-12T14:00:17.17"
     * @return
     */
    public static String getStandardDate(String timeStr) {
        if (StringUtil.isNullOrEmpty(timeStr)) {
            return "";
        }
        try {
            Date d = yyyy_MM_dd_HHmmss.parse(timeStr);
            String originYear = yyyy.format(d);
            String currentYear = getCurrentYear();
            if (Integer.parseInt(originYear) < Integer.parseInt(currentYear)) {
                return yyyy_MM_dd_HHmmss.format(d);
            } else {
                long t = yyyy_MM_dd_HHmmss.parse(timeStr).getTime();
                long time = (System.currentTimeMillis() - t) / 1000;
                if (time <= 60 * 1) {
                    return "刚刚";
                } else if (time <= 60 * 60 * 1) {
                    return ((int) Math.ceil(time / 60)) + "分钟前";
                }
//                20240119  勇哥让去掉小时前
//                else if (time <= 60 * 60 * 24) {
//                    return ((int) Math.ceil(time / 60 / 60)) + "小时前";
//                }
                else {
                    return MM_dd_HHmmss.format(d);
                }
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return timeStr;
    }

    /**
     * --详情就是：月日 时分秒        年月日 时分秒
     *
     * @param timeStr
     * @return
     */
    public static String getStandardDetailDate(String timeStr) {
        if (StringUtil.isNullOrEmpty(timeStr)) return "0";
        try {
            Date d = yyyy_MM_dd_HHmmss.parse(timeStr);
            String originYear = yyyy.format(d);
            String currentYear = getCurrentYear();
            if (Integer.parseInt(originYear) < Integer.parseInt(currentYear)) {
                return yyyy_MM_dd_HHmmss.format(d);
            } else {
                return MM_dd_HHmmss.format(d);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return timeStr;
    }

    public static String getTiktokDate(String timeStr) {
        if (StringUtil.isNullOrEmpty(timeStr)) return "0";
        try {
            Date d = yyyyMMdd_HHmmss.parse(timeStr);
            String originYear = yyyy.format(d);
            String currentYear = getCurrentYear();
            if (Integer.parseInt(originYear) < Integer.parseInt(currentYear)) {
                return yyyyMMdd_HHmmss.format(d);
            } else {
                return MMdd_HHmmss.format(d);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return timeStr;
    }

    /**
     * 显示我的粉丝几个小时前,几分钟前到过
     *
     * @param timeStr "2015-05-12T14:00:17.17"
     * @return
     */
    public static String getStandardDate2(long timeStr) {

        StringBuffer sb = new StringBuffer();


        long time = System.currentTimeMillis() - timeStr;
        long mill = (long) Math.ceil(time / 1000);// 秒前

        long minute = (long) Math.ceil(time / 60 / 1000.0f);// 分钟前

        long hour = (long) Math.ceil(time / 60 / 60 / 1000.0f);// 小时

        long day = (long) Math.ceil(time / 24 / 60 / 60 / 1000.0f);// 天前

        if (day - 2 > 0) {
            return getTime(timeStr);
        } else if (day - 1 > 0) {
            sb.append(day + "天");
        } else if (hour - 1 > 0) {
            if (hour >= 24) {
                sb.append("1天");
            } else {
                sb.append(hour + "小时");
            }
        } else if (minute - 1 > 0) {
            if (minute == 60) {
                sb.append("1小时");
            } else {
                sb.append(minute + "分钟");
            }
        }
//			else if (mill - 1 > 0) {
//				if (mill == 60) {
//					sb.append("1分钟");
//				} else {
//					sb.append(mill + "秒");
//				}
//			}
        else {
            sb.append("刚刚到过");
        }
        if (!"刚刚到过".equals(sb.toString())) {
            sb.append("前到过");
        }
        return sb.toString();
    }


    public static String getDateFormat(long timeStr) {
        StringBuffer sb = new StringBuffer();
        long time = System.currentTimeMillis() - timeStr;
        long mill = (long) Math.ceil(time / 1000);// 秒前
        long minute = (long) Math.ceil(time / 60 / 1000.0f);// 分钟前
        long hour = (long) Math.ceil(time / 60 / 60 / 1000.0f);// 小时
        long day = (long) Math.ceil(time / 24 / 60 / 60 / 1000.0f);// 天前
        if (day - 2 > 0) {
            String year = getYear(timeStr);
            String currentYear = getYear(System.currentTimeMillis());
            if (year.equals(currentYear)) {
                return getTime(timeStr);
            } else {
                return getTimeyyyy_MM_dd_HHmm(timeStr);
            }
        } else if (day - 1 > 0) {
            sb.append(day + "天");
        } else if (hour - 1 > 0) {
            if (hour >= 24) {
                sb.append("1天");
            } else {
                sb.append(hour + "小时");
            }
        } else if (minute - 1 > 0) {
            if (minute == 60) {
                sb.append("1小时");
            } else {
                sb.append(minute + "分钟");
            }
        }
//			else if (mill - 1 > 0) {
//				if (mill == 60) {
//					sb.append("1分钟");
//				} else {
//					sb.append(mill + "秒");
//				}
//			}
        else {
            sb.append("刚刚");
        }
        if (!"刚刚".equals(sb.toString())) {
            sb.append("前");
        }

        return sb.toString();
    }

    public static String getFormatDate(long timeStr) {
        String year = getYear(timeStr);
        String currentYear = getYear(System.currentTimeMillis());
        if (year.equals(currentYear)) {
            return getTime(timeStr);
        } else {
            return getTimeyyyy_MM_dd_HHmm(timeStr);
        }

    }

    /**
     * 获取某月的最后一天
     */
    public static String getLastDayOfMonth(int year, int month) {
        Calendar cal = Calendar.getInstance();
        //设置年份
        cal.set(Calendar.YEAR, year);
        //设置月份
        cal.set(Calendar.MONTH, month - 1);
        //获取某月最大天数
        int lastDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        //设置日历中月份的最大天数
        cal.set(Calendar.DAY_OF_MONTH, lastDay);
        //格式化日期
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String lastDayOfMonth = sdf.format(cal.getTime());

        return lastDayOfMonth;
    }


    /**
     * 计算指定年度共有多少个周。
     *
     * @param year 格式 yyyy  ，必须大于1900年度 小于9999年
     * @return
     */
    public static int getWeekNumByYear(final int year) {
        if (year < 1900 || year > 9999) {
            throw new NullPointerException("年度必须大于等于1900年小于等于9999年");
        }
        int result = 52;//每年至少有52个周 ，最多有53个周。
        String date = getYearWeekFirstDay(year, 53);
        if (date.substring(0, 4).equals(year + "")) { //判断年度是否相符，如果相符说明有53个周。
            result = 53;
        }
        return result;
    }

    /**
     * 计算某年某周的开始日期
     *
     * @param yearNum 格式 yyyy  ，必须大于1900年度 小于9999年
     * @param weekNum 1到52或者53
     * @return 日期，格式为yyyy-MM-dd
     */
    public static String getYearWeekFirstDay(int yearNum, int weekNum) {
        if (yearNum < 1900 || yearNum > 9999) {
            throw new NullPointerException("年度必须大于等于1900年小于等于9999年");
        }
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY); //设置每周的第一天为星期一
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);//每周从周一开始
//       上面两句代码配合，才能实现，每年度的第一个周，是包含第一个星期一的那个周。
        cal.setMinimalDaysInFirstWeek(7);  //设置每周最少为7天
        cal.set(Calendar.YEAR, yearNum);
        cal.set(Calendar.WEEK_OF_YEAR, weekNum);

        //分别取得当前日期的年、月、日
        return getFormatDate(cal.getTime());
    }

    /**
     * 计算某年某周的结束日期
     *
     * @param yearNum 格式 yyyy  ，必须大于1900年度 小于9999年
     * @param weekNum 1到52或者53
     * @return 日期，格式为yyyy-MM-dd
     */
    public static String getYearWeekEndDay(int yearNum, int weekNum) {
        if (yearNum < 1900 || yearNum > 9999) {
            throw new NullPointerException("年度必须大于等于1900年小于等于9999年");
        }
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY); //设置每周的第一天为星期一
        cal.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);//每周从周一开始
//       上面两句代码配合，才能实现，每年度的第一个周，是包含第一个星期一的那个周。
        cal.setMinimalDaysInFirstWeek(7);  //设置每周最少为7天
        cal.set(Calendar.YEAR, yearNum);
        cal.set(Calendar.WEEK_OF_YEAR, weekNum);

        return getFormatDate(cal.getTime());
    }

    public static String getFormatDate(Date date) {
        return yyyyMMdd.format(date);
    }

    public static String getFormatDateFromDate(Date date) {
        return yyyyMMddHHmm.format(date);
    }

    /**
     * 比较日期
     * DATE1>DATE2  1
     * DATE1<DATE2  -1
     * DATE1=DATE2  0
     */
    public static int compare_date(String DATE1, String DATE2) {
        if (TextUtils.isEmpty(DATE1) || TextUtils.isEmpty(DATE2)) {
            return -2;
        }
        if (DATE1.length() > 10) {
            DATE1 = DATE1.substring(0, 10);
        }
        if (DATE2.length() > 10) {
            DATE2 = DATE1.substring(0, 10);
        }
        try {
            Date dt1 = yyyyMMdd.parse(DATE1);
            Date dt2 = yyyyMMdd.parse(DATE2);
            if (dt1.getTime() > dt2.getTime()) {
                return 1;
            } else if (dt1.getTime() < dt2.getTime()) {
                return -1;
            } else {
                return 0;
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0;
    }

    /**
     * 获取当前年份
     *
     * @return
     */
    public static int getCalendarCurrentYear() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
        int mYear = calendar.get(Calendar.YEAR);
        return mYear;
    }

    /**
     * 获取当前年份
     *
     * @return
     */
    public static String getTime(long l) {
        Date date = new Date();
        date.setTime(l);
        return MMddHHmm.format(date);
    }

    /**
     * 获取年月日小时分钟
     *
     * @return
     */
    public static String getTimeyyyy_MM_dd_HHmm(long l) {
        Date date = new Date();
        date.setTime(l);
        return yyyy_MM_dd_HHmm.format(date);
    }

    /**
     * 日期转星期
     *
     * @param datetime
     * @return
     */
    public static String dateToWeek(String datetime) {
        String[] weekDays = {"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
        Calendar cal = Calendar.getInstance(); // 获得一个日历
        Date datet = null;
        try {
            datet = yyyyMMdd.parse(datetime);
            cal.setTime(datet);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        int w = cal.get(Calendar.DAY_OF_WEEK) - 1; // 指示一个星期中的某天。
        if (w < 0) {
            w = 0;
        }
        return weekDays[w];
    }

    public static String getYear(long time) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy");
        return formatter.format(time);
    }

    public static String getDate(long time) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy.M.dd ");
        return formatter.format(time);
    }

    public static String getMonthAndDay(long time) {
        SimpleDateFormat formatter = new SimpleDateFormat("M月dd日");
        return formatter.format(time);
    }

    public static String getTimeFormat(long time) {
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm");
        return formatter.format(time);
    }

    public static String getBegin(String startTime) {
        Long beginTime = Long.parseLong(StringUtil.setIntText(startTime));
        SimpleDateFormat format = new SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.getDefault());
        return format.format(new Date(beginTime));
    }
}
