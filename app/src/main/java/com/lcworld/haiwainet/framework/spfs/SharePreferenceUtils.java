package com.lcworld.haiwainet.framework.spfs;

import android.content.Context;
import android.content.SharedPreferences;

import com.aliyun.svideo.base.Form.ResourceForm;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.AdVertIdBean;

import java.util.List;

public class SharePreferenceUtils {
    private SharePreferenceUtils() {

    }

    public static SplashSp getSplashSp() {
        return new SplashSp(SoftApplication.softApplication);
    }

    public static class SplashSp {
        private final String SP_NAME = "splash_content";
        private final String AD_VERT_KEY = "ad_vert_bean";
        private final String SPLASH_CONTENT_KEY = "ad_content_bean";
        private final String SPLASH_SHOW_TIME_KEY = "ad_show_time";
        private final String ROOT_SPLASH_SHOW_TIME_KEY = "root_ad_show_time";
        private SharedPreferences sp;

        private SplashSp(Context context) {
            sp = context.getSharedPreferences(SP_NAME, Context.MODE_PRIVATE);
        }

        /**
         * 开屏广告的缓存
         *
         * @param content
         */
        public void saveAdContent(String content) {
            SharedPreferences.Editor edit = sp.edit();
            edit.putString(SPLASH_CONTENT_KEY, content);
            edit.commit();
        }

        public String getAdContent() {
            return sp.getString(SPLASH_CONTENT_KEY, null);
        }

        public void removeAdContent() {
            SharedPreferences.Editor edit = sp.edit();
            edit.remove(SPLASH_CONTENT_KEY);
            edit.commit();
        }

        /**
         * 走两套时间存储，当杀死进程重新启动存一个时间，当不杀死进程时候存一个时间，用来判断，当前welcome是不是重新启动的
         *
         * @param time
         */
        public void saveAdShowTime(long time) {
            SharedPreferences.Editor edit = sp.edit();
            edit.putLong(SPLASH_SHOW_TIME_KEY, time);
            edit.commit();
        }

        public long getAdShowTime() {
            return sp.getLong(SPLASH_SHOW_TIME_KEY, 0);
        }

        public void saveAdVideoUrl(String key, int count) {
            SharedPreferences.Editor edit = sp.edit();
            edit.putInt(key, count);
            edit.commit();
        }

        public long getAdVideoUrl(String key) {
            return sp.getInt(key, 0);
        }

        /**
         * 重启app没有一小时逻辑---20210714 王勇和银铃
         */
//        public void saveRootAdShowTime(long time) {
//            SharedPreferences.Editor edit = sp.edit();
//            edit.putLong(ROOT_SPLASH_SHOW_TIME_KEY, time);
//            edit.commit();
//        }
//
//        public long getRootAdShowTime() {
//            return sp.getLong(ROOT_SPLASH_SHOW_TIME_KEY, 0);
//        }
    }
}
