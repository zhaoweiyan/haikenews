package com.lcworld.haiwainet.framework.spfs;


import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;

import com.blankj.utilcode.util.SPUtils;
import com.google.gson.reflect.TypeToken;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.ui.home.activity.AudioDetailActivity;
import com.lcworld.haiwainet.ui.home.bean.AppAudioBean;
import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;
import com.lcworld.haiwainet.ui.main.activity.GsonUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


public class SharedPrefHelper {

    private static SharedPrefHelper mInstance;
    private Context mContext;
    private SharedPreferences mPrefs;
    //是否显示音频控制器
    private static final String IS_SHOW_PLAY_CONTROL = "is_show_play_control";
    //是否个性化推荐
    private static final String IS_RECOMMEND = "is_recommend";


    //SharedPreferences文件名.
    public static final String PREFERENCE_TH = "PrefsCommons";
    //夜間模式
    public static final String Night_MODE = "night_mode";
    //夜間模式
    public static final String DAY_Night_MODE = "day_night_mode";
    //第一次协议
    public static final String FIRST_PROTOCOL = "first_protocol";
    //第一次登录
    public static final String FIRST_LOGIN = "first_login";

    //第一次进入圈子详情页
    public static final String FIRST_IN_CIRCLE = "first_in_circle";
    public static final String FIRST_IN_VIDEO_SWIPE = "first_in_videoswipe";
    //第一次启动
    public static final String FIRST_STRT = "first_start";
    //语言选择
    public static final String LANGUAGE_MODE = "language_mode";
    //字体大小
    public static final String FONT_MODE = "font_mode";
    //数据存储时间
    public static final String SAVETIME_MODE = "savetime_mode";
    //音频列表
    public static final String AUDIO_LIST = "audio_list";

    public static final String LAST_TIME = "last_time";
    public static final String BASESEARCH_AUDIO_BEAN = "basesearch_audio_bean";
    //wifi下图片显示
    public static final String WIFI_MODE = "wifi_mode";
    //新闻推送
    public static final String PUSH_MODE = "push_mode";
    //新闻推送
    public static final String NEWSPUSH_MODE = "newspush_mode";
    //用户头像
    public static final String HEAD_URL = "head_url";
    //用户登录账号
    public static final String USERNAME = "username";
    //用户名
    public static final String ACCOUT = "account";
    //头像
    public static final String AVATAR = "avatar";
    //性别
    public static final String SEX = "sex";
    //签名
    public static final String SIGN = "sign";
    //密码
    public static final String PASSWORD = "password";
    //userid
    public static final String USERID = "userid";
    public static final String UID = "uid";
    public static final String ACCESS_TOKEN = "access_token";
    //country
    public static final String COUNTRY = "country";
    public static final String COUNTRY_CODE = "countryCode";
    //province
    public static final String PROVINCE = "province";
    //city
    public static final String CITY = "city";

    //我的栏目版本号-简体
    public static final String MYCHANNELVERSION = "mychannelversion";
    //所有栏目版本号-简体
    public static final String ALLCHANNELVERSION = "allchannelversion";
    //我的栏目版本号-英文
    public static final String MYCHANNELVERSION_E = "mychannelversion_E";
    //所有栏目版本号-英文
    public static final String ALLCHANNELVERSION_E = "allchannelversion_E";
    //我的栏目版本号-繁体
    public static final String MYCHANNELVERSION_T = "mychannelversion_T";
    //所有栏目版本号-繁体
    public static final String ALLCHANNELVERSION_T = "allchannelversion_T";
    //新闻栏目
    public static final String NEWSCHANNELGROUPS = "newschannelgroups";
    //新闻栏目-繁体
    public static final String NEWSCHANNELGROUPS_T = "newschannelgroups_t";
    //新闻栏目-英文
    public static final String NEWSCHANNELGROUPS_E = "newschannelgroups_e";
    //视频栏目-简体
    public static final String VIDEOCHANNELGROUPS_S = "videochannelgroups_s";
    // 视频栏目-繁体
    public static final String VIDEOCHANNELGROUPS_T = "videochannelgroups_t";
    //视频栏目-英文
    public static final String VIDEOCHANNELGROUPS_E = "videochannelgroups_e";
    //登录状态
    public static final String ISLOGIN = "islogin";
    //是否第一次登录
    public static final String ISFIRSTLOGIN = "isfirstlogin";
    //是否第一点击直播按钮
    public static final String IS_FIRST_CLICK_LIVE_TAP = "IS_FIRST_CLICK_LIVE_TAP";
    //读报显示宽度
    public static final String WIDTH = "width";
    //读报显示高度
    public static final String HEIGHT = "height";
    //保存人民日报新闻数据
    public static final String RENMINJSON = "renminjson";
    //保存人民日报新闻数据
    public static final String RENMINHWJSON = "renminhkjson";
    //搜索历史记录
    public static final String SEARCHHISTORY = "searchhistory";
    //第一次进入app的时间
    public static final String FIRSTINTOTIME = "firstintotime";
    //系统语言
    public static final String SYSTEMLANGUAGE = "systemlanguage";
    //经纬
    public static final String LATITUDE = "latitude";
    //纬度
    public static final String LONGITUDE = "longitude";
    //定位的城市
    public static final String LOCATION_CITY = "locationCity";
    //定位的国家
    public static final String LOCATION_PROVINCE = "locationProvince";
    //定位的省份
    public static final String LOCATION_COUNTRY = "locationCountry";
    //定位的地址
    public static final String LOCATION_ADDRESS = "locationAddress";
    //定位的街道
    public static final String LOCATION_ASTREET = "locationStreet";
    public static final String LOCATION_DISTRICT = "district";

    public static final String IMEI = "imei";

    //QQuuid
    public static final String QQUUID = "qquuid";
    //wechatuuid
    public static final String WECHATUUID = "wechatuuid";
    //weibouuid
    public static final String WEIBOUUID = "weibouuid";
    //AppAudioBean
    public static final String APPAUDIOBEAN = "app_audio_bean";

    /**
     * 视觉标签
     */
    public static final String TAG_VISION = "visionTag";

    /**
     * 小视频标签
     */
    public static final String TAG_SMALL_VIDEO = "smallVideoTag";
    private final static String LAST_REFRESH_TIME = "last_refresh_time";
    private final static String NOTIFICATION_OPEN = "notification_open";
    private final static String NOTIFICATION_PERMISSION = "notification_permission";

    public static SharedPrefHelper getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new SharedPrefHelper(context);
        }
        return mInstance;
    }

    private SharedPrefHelper(Context context) {
        mContext = context;
        doLoadPrefs();
    }

    public void doLoadPrefs() {
        mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, Activity.MODE_PRIVATE);
    }

    /**
     * 清除Preferences的所有数据
     */
    public void cleanPrefs() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor prefEditor = mPrefs.edit();
        prefEditor.clear();
        prefEditor.commit();
    }

    /**
     * 保存夜间模式
     */
    public void saveNightMode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(Night_MODE, value);
        preEditor.commit();
    }

    /**
     * 获取夜间模式
     */
    public String getNightMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(Night_MODE, "");
    }

    /**
     * 保存夜间模式
     */
    public void saveDayNightMode(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(DAY_Night_MODE, value);
        preEditor.commit();
    }

    /**
     * 获取夜间模式
     */
    public int getDayNightMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(DAY_Night_MODE, 0);
    }

    /**
     * 保存推荐模式
     * 这里的开关只是为了应付上线市场隐私政策需求
     */
    public void saveRecommendMode(boolean isRecommend) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(IS_RECOMMEND, isRecommend);
        preEditor.commit();
    }

    /**
     * 获取推荐模式
     *
     * 这里的开关只是为了应付上线市场隐私政策需求
     */
    public boolean getRecommendMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(IS_RECOMMEND, true);
    }


    /**
     * 是否显示音频控制器
     */
    public void saveIsShowPlayControl(boolean isShowPlayControl) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(IS_SHOW_PLAY_CONTROL, isShowPlayControl);
        preEditor.commit();
    }

    /**
     * 是否显示音频控制器
     */
    public boolean getIsShowPlayControl() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(IS_SHOW_PLAY_CONTROL, false);
    }

    /**
     * 第一次协议
     */
    public void saveFirstProtocol() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(FIRST_PROTOCOL, true);
        preEditor.commit();
    }

    /**
     * 获取第一次协议
     */
    public boolean getFirstProtocol() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(FIRST_PROTOCOL, false);
    }

    /**
     * 第一次登录
     */
    public void saveFirstLogin() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(FIRST_LOGIN, true);
        preEditor.commit();
    }

    /**
     * 获取第一登录
     */
    public boolean getFirstLogin() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(FIRST_LOGIN, false);
    }

    /**
     * 第一次进入圈子详情页
     */
    public void saveFirstInCircle() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(FIRST_IN_CIRCLE, false);
        preEditor.commit();
    }

    /**
     * 获取第一次进入圈子详情页
     */
    public boolean getFirstInCircle() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(FIRST_IN_CIRCLE, true);
    }
    /**
     * 第一次进入视频详情页
     */
    public void saveFirstInVideoSwipe() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(FIRST_IN_VIDEO_SWIPE, false);
        preEditor.commit();
    }

    /**
     * 获取第一次进入视频详情页
     */
    public boolean getFirstInVideoSwipe() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(FIRST_IN_VIDEO_SWIPE, true);
    }

    /**
     * 首次启动
     *
     * @param b
     */
    public void saveFirstStart(boolean b) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(FIRST_STRT, b);
        preEditor.commit();
    }

    /**
     * 获取启动次数
     */
    public boolean getFirstStart() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(FIRST_STRT, true);
    }

    /**
     * 极光消息的上次请求时间
     *
     * @param lastTime
     */
    public void saveJpushLasttime(long lastTime) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putLong(LAST_TIME, lastTime);
        preEditor.commit();
    }

    /**
     * 极光消息的上次请求时间
     *
     * @param
     */
    public long getJpushLasttime() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getLong(LAST_TIME, 0L);
    }

    /**
     * 首次消息通知开关
     *
     * @param b
     */
    public void saveNotificationOpen(boolean b) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(NOTIFICATION_OPEN, b);
        preEditor.commit();
    }

    /**
     * 获取消息通知开关
     */
    public boolean getNotificationOpen() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(NOTIFICATION_OPEN, false);
    }
    /**
     * android13  消息权限开关
     *
     * @param b
     */
    public void saveNotificationPermission(boolean b) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(NOTIFICATION_PERMISSION, b);
        preEditor.commit();
    }

    /**
     *  android13  消息权限开关
     */
    public boolean getNotificationPermission() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(NOTIFICATION_PERMISSION, false);
    }

    /**
     * 保存语言选择 LANGUAGE_EN  LANGUAGE_CH LANGUAGE_TW
     */
    public void saveLanguageMode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(LANGUAGE_MODE, value);
        preEditor.commit();
    }

    /**
     * 获取语言选择
     */
    public String getLanguageMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(LANGUAGE_MODE, "");
    }

    /**
     * 保存字体大小
     */
    public void saveFontMode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(FONT_MODE, value);
        preEditor.commit();
    }

    /**
     * 获取字体大小
     */
    public String getFontMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(FONT_MODE, "");
    }

    /**
     * 音频页面的列表
     *
     * @return
     */
    public List<BaseSearchBean> getAudioList() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        String prefsString = mPrefs.getString(AUDIO_LIST, "");

        if (TextUtils.isEmpty(prefsString)) {
            return null;
        } else {
            return GsonUtils.parse(prefsString, new TypeToken<List<BaseSearchBean>>() {
            }.getType());
        }
    }

    public void setAudioList(List<BaseSearchBean> mList) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();

        if (mList == null) {
            preEditor.putString(AUDIO_LIST, "");
        } else {
            preEditor.putString(AUDIO_LIST, GsonUtils.parseString(mList));
        }

        preEditor.commit();
    }

    /**
     * 正在播放的音频
     *
     * @return
     */
    public BaseSearchBean getAudioBean() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        String prefsString = mPrefs.getString(BASESEARCH_AUDIO_BEAN, "");

        if (TextUtils.isEmpty(prefsString)) {
            return null;
        } else {
            return GsonUtils.parse(prefsString, new TypeToken<BaseSearchBean>() {
            }.getType());
        }
    }

    public void setAudioBean(BaseSearchBean baseSearchBean) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();

        if (baseSearchBean == null) {
            preEditor.putString(BASESEARCH_AUDIO_BEAN, "");
        } else {
            preEditor.putString(BASESEARCH_AUDIO_BEAN, GsonUtils.parseString(baseSearchBean));
        }

        preEditor.commit();
    }

    /**
     * @param baseSearchBean 正在播放的音频，文章页是appAudiobean  音频页是List<Video>
     * @param mList          音频页的播放列表，文章页为空
     */
    public void setAudio(BaseSearchBean baseSearchBean, List<BaseSearchBean> mList) {
        setAudioBean(baseSearchBean);
        setAudioList(mList);
    }

    /**
     * 保存数据存储时间
     */
    public void saveSaveTimeMode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(SAVETIME_MODE, value);
        preEditor.commit();
    }

    /**
     * 获取数据存储时间
     */
    public String getSaveTimeMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(SAVETIME_MODE, "");
    }

    /**
     * 保存wifi下图片显示
     */
    public void saveWifiMode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(WIFI_MODE, value);
        preEditor.commit();
    }

    /**
     * 获取wifi下图片显示
     */
    public String getWifiMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(WIFI_MODE, "");
    }

    /**
     * 新闻推送
     */
    public void savePushMode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(PUSH_MODE, value);
        preEditor.commit();
    }

    /**
     * 新闻推送
     */
    public String getPushMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(PUSH_MODE, "push_on");
    }

    /**
     * 保存新闻推送
     */
    public void saveNewspushMode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(NEWSPUSH_MODE, value);
        preEditor.commit();
    }

    /**
     * 获取新闻推送
     */
    public String getNewspushMode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(NEWSPUSH_MODE, "");
    }

    /**
     * 保存头像url
     */
    public void saveHeadUrl(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(HEAD_URL, value);
        preEditor.commit();
    }

    /**
     * 获取头像url
     */
    public String getHeadUrl() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(HEAD_URL, "");
    }

    /**
     * 保存性别
     */
    public void saveSex(String sex) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(SEX, sex);
        preEditor.commit();
    }

    /**
     * 获取性别
     */
    public String getSex() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(SEX, "");
    }

    /**
     * 保存性别
     */
    public void saveSign(String sex) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(SIGN, sex);
        preEditor.commit();
    }

    /**
     * 保存qquuid
     */
    public void saveQquuid(String qquuid) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(QQUUID, qquuid);
        preEditor.commit();
    }

    /**
     * 获取qquuid
     */
    public String getQquuid() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(QQUUID, "");
    }

    /**
     * 保存wechatuuid
     */
    public void saveWechatuuid(String wechatuuid) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(WECHATUUID, wechatuuid);
        preEditor.commit();
    }

    /**
     * 获取wechatuuid
     */
    public String getWechatuuid() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(WECHATUUID, "");
    }

    /**
     * 保存weibouuid
     */
    public void saveWeibouuid(String weibouuid) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(WEIBOUUID, weibouuid);
        preEditor.commit();
    }

    /**
     * 获取weibouuid
     */
    public String getWeibouuid() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(WEIBOUUID, "");
    }

    /**
     * 获取性别
     */
    public String getSign() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(SIGN, "");
    }


    /**
     * 保存账号
     */
    public void saveAccount(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(ACCOUT, value);
        preEditor.commit();
    }

    /**
     * 获取账号
     */
    public String getAccount() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(ACCOUT, "");
    }

    /**
     * 保存username
     */
    public void saveUsername(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(USERNAME, value);
        preEditor.commit();
    }

    /**
     * 获取username
     */
    public String getUsername() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(USERNAME, "");
    }

    /**
     * 保存头像
     */
    public void saveAvatar(String avatar) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(AVATAR, avatar);
        preEditor.commit();
    }

    /**
     * 获取头像
     */
    public String getAvatar() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(AVATAR, "");
    }

    /**
     * 保存密码
     */
    public void savePassword(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(PASSWORD, value);
        preEditor.commit();
    }

    /**
     * 获取密码
     */
    public String getPassword() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(PASSWORD, "");
    }

    private static String CHANNEL = "channel";

    public void saveChannel(String channel) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(CHANNEL, channel);
        preEditor.commit();
    }

    public String getChannel() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(CHANNEL, "");
    }

    /**
     * 保存userid
     */
    public void saveUserid(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(USERID, value);
        preEditor.commit();
    }

    /**
     * 获取userid
     */
    public String getUserid() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(USERID, "");
    }

    /**
     * 获取uid
     *
     * @return
     */
    public String getUid() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(UID, "");
    }

    /**
     * 保存uid
     *
     * @param uid
     */
    public void saveUid(String uid) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(UID, uid);
        preEditor.apply();
    }

    /**
     * 保存token
     *
     * @param token
     */
    public void saveToken(String token) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(ACCESS_TOKEN, token);
        preEditor.apply();
    }

    /**
     * 获取token
     *
     * @return
     */
    public String getToken() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(ACCESS_TOKEN, "");
    }

    /**
     * 保存登陆国家
     */
    public void saveCountryCode(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(COUNTRY_CODE, value);
        preEditor.commit();
    }

    /**
     * 获取登陆国家
     */
    public String getCountryCode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(COUNTRY_CODE, "");
    }

    /**
     * 保存登陆国家
     */
    public void saveCountry(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(COUNTRY, value);
        preEditor.commit();
    }

    /**
     * 获取登陆国家
     */
    public String getCountry() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(COUNTRY, "");
    }

    /**
     * 保存登陆城市
     */
    public void saveCity(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(CITY, value);
        preEditor.commit();
    }

    /**
     * 获取登陆城市
     */
    public String getCity() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(CITY, "");
    }

    /**
     * 保存登陆省份
     */
    public void saveProvince(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(PROVINCE, value);
        preEditor.commit();
    }

    /**
     * 获取登陆省份
     */
    public String getProvince() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(PROVINCE, "");
    }


    /**
     * 保存我的新闻栏目版本号
     */
    public void saveMyChannelEVersion(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(MYCHANNELVERSION_E, value);
        preEditor.commit();
    }

    /**
     * 获取我的新闻栏目-版本号
     */
    public int getMyChannelEVersion() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(MYCHANNELVERSION_E, 0);
    }


    /**
     * 保存所有新闻栏目版本号
     */
    public void saveAllChannelEVersion(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(ALLCHANNELVERSION_E, value);
        preEditor.commit();
    }

    /**
     * 获取所有新闻栏目-版本号
     */
    public int getAllChannelEVersion() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(ALLCHANNELVERSION_E, 0);
    }

    /**
     * 保存我的新闻栏目版本号
     */
    public void saveMyChannelTVersion(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(MYCHANNELVERSION_T, value);
        preEditor.commit();
    }

    /**
     * 获取我的新闻栏目-版本号
     */
    public int getMyChannelTVersion() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(MYCHANNELVERSION_T, 0);
    }


    /**
     * 保存所有新闻栏目版本号
     */
    public void saveAllChannelTVersion(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(ALLCHANNELVERSION_T, value);
        preEditor.commit();
    }

    /**
     * 获取所有新闻栏目-版本号
     */
    public int getAllChannelTVersion() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(ALLCHANNELVERSION_T, 0);
    }

    /**
     * 保存我的新闻栏目版本号
     */
    public void saveMyChannelVersion(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(MYCHANNELVERSION, value);
        preEditor.commit();
    }

    /**
     * 获取我的新闻栏目-版本号
     */
    public int getMyChannelVersion() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(MYCHANNELVERSION, 0);
    }


    /**
     * 保存所有新闻栏目版本号
     */
    public void saveAllChannelVersion(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(ALLCHANNELVERSION, value);
        preEditor.commit();
    }

    /**
     * 获取所有新闻栏目-版本号
     */
    public int getAllChannelVersion() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(ALLCHANNELVERSION, 0);
    }

    /**
     * 保存新闻栏目-简体
     */
    public void saveNewsChannel(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(NEWSCHANNELGROUPS, value);
        preEditor.commit();
    }

    /**
     * 获取新闻栏目-简体
     */
    public String getNewsChannel() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(NEWSCHANNELGROUPS, "");
    }

    /**
     * 保存新闻栏目-繁体
     */
    public void saveNewsChannelT(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(NEWSCHANNELGROUPS_T, value);
        preEditor.commit();
    }

    /**
     * 获取新闻栏目-繁体
     */
    public String getNewsChannelT() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(NEWSCHANNELGROUPS_T, "");
    }

    /**
     * 保存新闻栏目-英文
     */
    public void saveNewsChannelE(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(NEWSCHANNELGROUPS_E, value);
        preEditor.commit();
    }

    /**
     * 获取新闻栏目-英文
     */
    public String getNewsChannelE() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(NEWSCHANNELGROUPS_E, "");
    }

    /**
     * 保存视频栏目-简体
     */
    public void saveVideoChannelS(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(VIDEOCHANNELGROUPS_S, value);
        preEditor.commit();
    }

    /**
     * 获取视频栏目-简体
     */
    public String getVideoChannelS() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(VIDEOCHANNELGROUPS_S, "");
    }

    /**
     * 保存视频栏目-繁体
     */
    public void saveVideoChannelT(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(VIDEOCHANNELGROUPS_T, value);
        preEditor.commit();
    }

    /**
     * 获取视频栏目-繁体
     */
    public String getVideoChannelT() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(VIDEOCHANNELGROUPS_T, "");
    }

    /**
     * 保存视频栏目-英文
     */
    public void saveVideoChannelE(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(VIDEOCHANNELGROUPS_E, value);
        preEditor.commit();
    }

    /**
     * 获取视频栏目-英文
     */
    public String getVideoChannelE() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(VIDEOCHANNELGROUPS_E, "");
    }

    /**
     * 保存登录状态
     */
    public void saveIsLogin(boolean value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(ISLOGIN, value);
        preEditor.commit();
    }

    /**
     * 获取登录状态
     */
    public boolean getIsLogin() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(ISLOGIN, false);
    }

    /**
     * 保存第一次点击直播入口按钮
     */
    public void saveFirstClickLiveTab(boolean value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putBoolean(IS_FIRST_CLICK_LIVE_TAP, value);
        preEditor.commit();
    }

    public boolean getFirstClickLiveTab() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getBoolean(IS_FIRST_CLICK_LIVE_TAP, true);
    }

    /**
     * 保存读报显示宽度
     */
    public void saveWidth(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(WIDTH, value);
        preEditor.commit();
    }

    /**
     * 获取读报显示宽度
     */
    public int getWidth() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(WIDTH, 0);
    }

    /**
     * 保存读报显示高度
     */
    public void saveHeight(int value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt(HEIGHT, value);
        preEditor.commit();
    }

    /**
     * 获取读报显示高度
     */
    public int getHeight() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt(HEIGHT, 0);
    }

    /**
     * 保存人民日报版面json数据
     */
    public void saveRenminJson(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(RENMINJSON, value);
        preEditor.commit();
    }

    /**
     * 获取人民日报版面json数据
     */
    public String getRenminJson() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(RENMINJSON, "");
    }

    /**
     * 保存人民日报版面海外json数据
     */
    public void saveRenminHWJson(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(RENMINHWJSON, value);
        preEditor.commit();
    }

    /**
     * 获取人民日报版面海外json数据
     */
    public String getRenminHWJson() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(RENMINHWJSON, "");
    }

    /**
     * 保存搜索历史数据
     */
    public void saveSearchHistory(Set<String> value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putStringSet(SEARCHHISTORY, value);
        preEditor.commit();
    }

    /**
     * 获取搜索历史数据
     */
    public Set<String> getSearchHistory() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getStringSet(SEARCHHISTORY, null);
    }

    /**
     * 保存第一次进入app的时间
     */
    public void saveFirstIntoTime(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(FIRSTINTOTIME, value);
        preEditor.commit();
    }

    /**
     * 获取第一次进入的时间
     */
    public String getFirstIntoTime() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(FIRSTINTOTIME, "");
    }

    /**
     * 保存系统语言
     */
    public void saveSystemLanguage(String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(SYSTEMLANGUAGE, value);
        preEditor.commit();
    }

    /**
     * 获取系统语言
     */
    public String getSystemLanguage() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(SYSTEMLANGUAGE, "");
    }


    /**
     * 保存定位的地址
     */
    public void saveLocationAddress(String address) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor prefEditor = mPrefs.edit();
        prefEditor.putString(LOCATION_ADDRESS, address);
        prefEditor.commit();
    }

    /**
     * 获取定位的地址
     */
    public String getLocationAddress() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        String city = mPrefs.getString(LOCATION_ADDRESS, "");
        return city;
    }

    /**
     * 清除缓存搜索历史记录
     */
    public void clearSearchHistory() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor prefEditor = mPrefs.edit();
        prefEditor.remove(SEARCHHISTORY);
        prefEditor.commit();
    }


    /**
     * 存储对象
     */
    private void put(String key, Object obj) throws IOException {
        if (obj == null) {//判断对象是否为空
            return;
        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = null;
        oos = new ObjectOutputStream(baos);
        oos.writeObject(obj);
        // 将对象放到OutputStream中
        // 将对象转换成byte数组，并将其进行base64编码
        String objectStr = new String(Base64.encode(baos.toByteArray(), Base64.DEFAULT));
        baos.close();
        oos.close();

        putString(key, objectStr);
    }

    /**
     * 获取对象
     */
    private Object get(String key) throws IOException, ClassNotFoundException {
        String wordBase64 = getString(key);
        // 将base64格式字符串还原成byte数组
        if (TextUtils.isEmpty(wordBase64)) { //不可少，否则在下面会报java.io.StreamCorruptedException
            return null;
        }
        byte[] objBytes = Base64.decode(wordBase64.getBytes(), Base64.DEFAULT);
        ByteArrayInputStream bais = new ByteArrayInputStream(objBytes);
        ObjectInputStream ois = new ObjectInputStream(bais);
        // 将byte数组转换成product对象
        Object obj = ois.readObject();
        bais.close();
        ois.close();
        return obj;
    }

    /**
     * 获取字符串
     */
    public String getString(String key) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(key, "");
    }

    /**
     * 获取字符串
     */
    public String getString(String key, String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(key, value);
    }

    /**
     * 存入字符串
     */
    public void putString(String key, String value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        //存入数据
        SharedPreferences.Editor editor = mPrefs.edit();
        editor.putString(key, value);
        editor.commit();
    }

    /**
     * 是否第一次启动4.0.3版本
     */
    public int getVersionCode() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt("versionCode", -1);
    }

    public void saveVersionCode(int versionCode) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor editor = mPrefs.edit();
        editor.putInt("versionCode", versionCode);
        editor.apply();
    }

    public void saveHeadViewHeight(int mHeaderViewHeight) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt("Height", mHeaderViewHeight);
        preEditor.commit();

    }

    public int getHeadViewHeight() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt("Height", 0);


    }

    public void saveEventId(long eventId) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putLong("EventId", eventId);
        preEditor.commit();
    }

    public long getEventId() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getLong("EventId", 0);


    }

    //    我的消息json转字符串
    public void saveMessage(String message) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString("message", message);
        preEditor.commit();
    }

    public String getMessage() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString("message", "");


    }

    /**
     * 保存标签
     *
     * @param tagKey
     * @param tagJson
     */
    public void saveTag(String tagKey, String tagJson) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString(tagKey, tagJson);
        preEditor.apply();
    }

    /**
     * 获取标签
     *
     * @param tagKey
     * @return
     */
    public String getTag(String tagKey) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString(tagKey, null);
    }

    /**
     * 登录后保存来源 （1：系统，2：ugc，3:pgc，4：后台）
     *
     * @param source_type
     */
    public void saveSourceType(String source_type) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString("sourceType", source_type);
        preEditor.apply();
    }

    public int getSourceType() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt("sourceType", 2);
    }

    public void saveShieldItemData(String shieldItemData) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString("shieldItemData", shieldItemData);
        preEditor.apply();
    }

    public String getShieldItemData() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString("shieldItemData", null);
    }

    public void saveBOttomHeight(int height) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putInt("bottomHeight", height);
        preEditor.apply();
    }

    public int getBottomHeight() {

        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getInt("bottomHeight", 0);
    }

    public void saveBaseUrl(String baseUrl) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        SharedPreferences.Editor preEditor = mPrefs.edit();
        preEditor.putString("baseUrl", baseUrl);
        preEditor.apply();
    }

    public String getBaseUrl() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getString("baseUrl", SoftApplication.BASE_URL);
    }

    public long getLastRefreshTime() {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        return mPrefs.getLong(LAST_REFRESH_TIME, 0);
    }

    public void saveLastRefreshTime(long value) {
        if (mPrefs == null) {
            mPrefs = mContext.getSharedPreferences(PREFERENCE_TH, 0);
        }
        mPrefs.edit().putLong(LAST_REFRESH_TIME, value).apply();
    }

    public void saveAppAudioBean(AppAudioBean appAudioBean) {
        try {
            SharedPreferences.Editor sharedata = mContext.getSharedPreferences(PREFERENCE_TH, 0).edit();
            //先将序列化结果写到byte缓存中，事实上就分配一个内存空间
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectOutputStream os = new ObjectOutputStream(bos);
            //将对象序列化写入byte缓存
            os.writeObject(appAudioBean);
            //将序列化的数据转为16进制保存
            String bytesToHexString = bytesToHexString(bos.toByteArray());
            //保存该16进制数组
            sharedata.putString(APPAUDIOBEAN, bytesToHexString);
            sharedata.commit();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public AppAudioBean getAppAudioBean() {
        try {
            SharedPreferences sharedata = mContext.getSharedPreferences(PREFERENCE_TH, 0);
            if (sharedata.contains(APPAUDIOBEAN)) {
                String string = sharedata.getString(APPAUDIOBEAN, "");
                if (TextUtils.isEmpty(string)) {
                    return null;
                } else {
                    //将16进制的数据转为数组。准备反序列化
                    byte[] stringToBytes = StringToBytes(string);
                    ByteArrayInputStream bis = new ByteArrayInputStream(stringToBytes);
                    ObjectInputStream is = new ObjectInputStream(bis);
                    //返回反序列化得到的对象
                    AppAudioBean readObject = (AppAudioBean) is.readObject();
                    return readObject;
                }
            }
        } catch (StreamCorruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        //全部异常返回null
        return null;

    }

    public static String bytesToHexString(byte[] bArray) {
        if (bArray == null) {
            return null;
        }
        if (bArray.length == 0) {
            return "";
        }
        StringBuffer sb = new StringBuffer(bArray.length);
        String sTemp;
        for (int i = 0; i < bArray.length; i++) {
            sTemp = Integer.toHexString(0xFF & bArray[i]);
            if (sTemp.length() < 2)
                sb.append(0);
            sb.append(sTemp.toUpperCase());
        }
        return sb.toString();
    }

    /**
     * desc:将16进制的数据转为数组
     * <p>创建人：聂旭阳 , 2014-5-25 上午11:08:33</p>
     *
     * @param data
     * @return modified:
     */
    public static byte[] StringToBytes(String data) {
        String hexString = data.toUpperCase().trim();
        if (hexString.length() % 2 != 0) {
            return null;
        }
        byte[] retData = new byte[hexString.length() / 2];
        for (int i = 0; i < hexString.length(); i++) {
            int int_ch;  // 两位16进制数转化后的10进制数
            char hex_char1 = hexString.charAt(i); ////两位16进制数中的第一位(高位*16)
            int int_ch3;
            if (hex_char1 >= '0' && hex_char1 <= '9')
                int_ch3 = (hex_char1 - 48) * 16;   //// 0 的Ascll - 48
            else if (hex_char1 >= 'A' && hex_char1 <= 'F')
                int_ch3 = (hex_char1 - 55) * 16; //// A 的Ascll - 65
            else
                return null;
            i++;
            char hex_char2 = hexString.charAt(i); ///两位16进制数中的第二位(低位)
            int int_ch4;
            if (hex_char2 >= '0' && hex_char2 <= '9')
                int_ch4 = (hex_char2 - 48); //// 0 的Ascll - 48
            else if (hex_char2 >= 'A' && hex_char2 <= 'F')
                int_ch4 = hex_char2 - 55; //// A 的Ascll - 65
            else
                return null;
            int_ch = int_ch3 + int_ch4;
            retData[i / 2] = (byte) int_ch;//将转化后的数放入Byte里
        }
        return retData;
    }
}
