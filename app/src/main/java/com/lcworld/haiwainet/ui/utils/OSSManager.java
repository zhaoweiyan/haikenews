package com.lcworld.haiwainet.ui.utils;

import android.text.TextUtils;

import com.blankj.utilcode.util.SPUtils;
import com.google.gson.Gson;
import com.lcworld.haiwainet.BuildConfig;
import com.lcworld.haiwainet.ui.main.bean.OSSBean;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/10/29
 * Description :
 */
public class OSSManager {
    private static String OSS_INFO = "oss_info";
    private static String DOMAIN_NAME = "domain_name";

    public static void setOSSDomainName(String domainName) {
        if (domainName == null) {
            SPUtils instance = SPUtils.getInstance(DOMAIN_NAME);
            instance.put(DOMAIN_NAME, "");
        } else {
            Gson gson = new Gson();
            SPUtils.getInstance(DOMAIN_NAME).put(DOMAIN_NAME, domainName);
        }
    }

    public static String getOSSDomainName() {
        String myInfoStr = SPUtils.getInstance(DOMAIN_NAME).getString(DOMAIN_NAME);
        if (TextUtils.isEmpty(myInfoStr)) {
            if (BuildConfig.API_HOST.contains("test-api")) {
                return "http://test.mk.haiwainet.cn";
            } else {
                return "https://mk.haiwainet.cn";
            }

        } else {
            return myInfoStr;
        }
    }

    public static void setOSSInfo(OSSBean ossBean) {
        if (ossBean == null) {
            SPUtils instance = SPUtils.getInstance(OSS_INFO);
            instance.put(OSS_INFO, "");
        } else {
            Gson gson = new Gson();
            SPUtils.getInstance(OSS_INFO).put(OSS_INFO, gson.toJson(ossBean));
        }
    }

    public static OSSBean getOSSInfo() {
        String myInfoStr = SPUtils.getInstance(OSS_INFO).getString(OSS_INFO);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            Gson gson = new Gson();
            return gson.fromJson(myInfoStr, OSSBean.class);
        }
    }
}
