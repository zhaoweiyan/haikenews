package com.aliyun.svideo.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

/**
 * @author zsy_18 data:2018/9/6
 */
public class SharedPreferenceUtils {
    private static final String SHAREDPRE_FILE = "videocommon";


    public static boolean isFirstPermission(Context context, String permission) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHAREDPRE_FILE,
                Activity.MODE_PRIVATE);
        return sharedPreferences.getBoolean(permission, true);
    }

    public static void setFirstPermission(Context context, String permission, boolean data) {
        SharedPreferences mySharedPreferences = context.getSharedPreferences(SHAREDPRE_FILE, Activity.MODE_PRIVATE);
        SharedPreferences.Editor editor = mySharedPreferences.edit();
        editor.putBoolean(permission, data);
        editor.commit();
    }
}
