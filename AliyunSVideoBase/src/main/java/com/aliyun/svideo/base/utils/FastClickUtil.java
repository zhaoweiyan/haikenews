package com.aliyun.svideo.base.utils;

import android.view.View;

/**
 * @author zsy_18 data:2018/9/29
 */
public class FastClickUtil {
    public static final int MIN_DELAY_TIME = 500;  // 两次点击间隔不能少于500ms
    private static long lastClickTime = 0;
    private static long lastNoRecordClickTime;
    private static View lastView = null;
    public static boolean isFastClick() {
        boolean flag = true;
        long currentClickTime = System.currentTimeMillis();
        if ((currentClickTime - lastClickTime) >= MIN_DELAY_TIME) {
            flag = false;
        }
        lastClickTime = currentClickTime;
        lastNoRecordClickTime = currentClickTime;
        return flag;
    }

    public static boolean isCanClick(View view) {
        long time = System.currentTimeMillis();
        if (lastView == view) {
            if (time - lastClickTime < 2500) {
                lastClickTime = time;
                return true;
            }
        } else {
            lastView = view;
            return false;
        }
        lastClickTime = time;
        return false;
    }


    /**
     * 用于判断录制按钮和其他按钮同时按下
     *
     * @return
     */
    public static boolean isRecordWithOtherClick() {
        boolean flag = true;
        long currentClickTime = System.currentTimeMillis();
        if ((currentClickTime - lastNoRecordClickTime) >= MIN_DELAY_TIME) {
            flag = false;
        }
        lastClickTime = currentClickTime;
        return false;
    }
}
