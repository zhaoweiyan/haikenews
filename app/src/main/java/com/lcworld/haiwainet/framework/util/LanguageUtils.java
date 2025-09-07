package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;

import java.util.Locale;

public class LanguageUtils {

    public static void switchLanguage(Context ct, Locale language) {
        Resources resources = ct.getResources();//获得res资源对象
        Configuration config = resources.getConfiguration();//获得设置对象
        DisplayMetrics dm = resources.getDisplayMetrics();//获得屏幕参数：主要是分辨率，像素等。
        config.locale = language == null ? Locale.getDefault() : language;//系统默认语言
        resources.updateConfiguration(config, dm);
    }

}
