package com.lcworld.haiwainet.ui.utils;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.ui.main.audio.UiUtils;

public class Utils {
    private static boolean isMain;
    private static boolean isAccountSet;
    private static boolean isUpdateDayNight;
    private static boolean isDayNight;

    public static boolean getIsMain() {
        return isMain;
    }

    public static void setIsMain(boolean main) {
        isMain = main;
    }

    public static boolean getIsAccountSet() {
        return isAccountSet;
    }

    public static void setIsAccountSet(boolean isAccountSet) {
        Utils.isAccountSet = isAccountSet;
    }

    public static boolean getIsUpdateDayNight() {
        return isUpdateDayNight;
    }

    public static void setIsUpdateDayNight(boolean isUpdateDayNight) {
        Utils.isUpdateDayNight = isUpdateDayNight;
    }


    public static boolean isIsDayNight() {
        return isDayNight;
    }

    public static void setIsDayNight(boolean isDayNight) {
        Utils.isDayNight = isDayNight;
    }

    public static String getVersionName(Context context) {
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo;
        String versionName = "";
        try {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            versionName = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return versionName;
    }

    public static int getDialogShowY(Context context,int dialogHeight) {
        int statusBarHeight = AppUtils.getStatusBarHeight(context);
        if (statusBarHeight==0){
            statusBarHeight = UiUtils.dpToPx(context, 44);
        }
        int screenHeight = ScreenUtil.getScreenHeight((Activity) context);
        return (screenHeight-statusBarHeight-dialogHeight)/2;
    }
}
