package com.lcworld.haiwainet.framework.util;

import android.content.Context;

import java.util.Locale;
import java.util.TimeZone;


/**
 * Created by Ive
 * 28/01/2018
 * <p>国际化时区语言工具类</p>
 */

public class I18NUtils {

    /**
     * 获得当前时区
     *
     * @return strTz
     */
    public static String getCurrentTimeZone() {
        TimeZone tz = TimeZone.getDefault();
        String strTz = tz.getDisplayName(false, TimeZone.SHORT);
        return strTz;
    }

    /**
     * 获得当前系统语言格式
     *
     * @param mContent Content
     * @return lc
     */
    public static String getCurrentLanguage(Context mContent) {
        Locale locale = mContent.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        String country = locale.getCountry();
        String lc = language + "_" + country;
        return lc;
    }

}
