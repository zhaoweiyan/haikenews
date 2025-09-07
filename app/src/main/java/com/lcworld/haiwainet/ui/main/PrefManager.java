package com.lcworld.haiwainet.ui.main;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Created by Ive on 10/01/2018.
 * App第一次启动管理类，判断是否为第一次启动
 */

public class PrefManager {
    private static SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context _context;

    private int PRIVATE_MODE = 0;

    //SharedPreferences 文件名
    private static final String PREF_NAME = "intro_slider";

    private static final String IS_FIRST_TIME_LAUNCH = "IsFirstTimeLaunch";

    public PrefManager(Context context) {
        this._context = context;
        pref = _context.getSharedPreferences(PREF_NAME, PRIVATE_MODE);
        editor = pref.edit();
    }

    public void setFirstTimeLaunch(boolean isFirstTime) {
        editor.putBoolean(IS_FIRST_TIME_LAUNCH, isFirstTime);
        editor.commit();
    }

    public boolean isFirstTimeLaunch() {
        return pref.getBoolean(IS_FIRST_TIME_LAUNCH, true);
    }

    /**
     * 白天/夜间模式
     * 0:白天模式
     * 1:夜间模式
     */
    public static final String READDER_MODE = "KEY_READER_MODE";

    public int getReaderModeCode() {
        return pref.getInt(READDER_MODE, 0);
    }

    public void setReaderModeCode(int value) {
        editor.putInt(READDER_MODE, value);
        editor.commit();
    }

}
