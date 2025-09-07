package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

import com.lcworld.haiwainet.BuildConfig;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.ui.main.PrefManager;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.CategoryBean;
//import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
//import com.sensorsdata.analytics.android.sdk.SensorsAnalyticsAutoTrackEventType;
//import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

/**
 * 融云测试环境-正式环境
 */
public class SensorsUtils {
//    final static String SA_SERVER_URL = BuildConfig.SA_SERVER_URL;
//    private static Context mContext;

//    public static void initSensorsData(Context context) {
//        // 初始化 SDK
//        SensorsUtils.mContext = context;
//        SAConfigOptions saConfigOptions = new SAConfigOptions(SA_SERVER_URL);



        //通过 SAConfigOptions 设置神策 SDK，每个条件都非必须，开发者可根据自己实际情况设置，更多设置可参考 SAConfigOptions 类中方法注释
//        saConfigOptions.setAutoTrackEventType(SensorsAnalyticsAutoTrackEventType.APP_CLICK | // 开启全埋点点击事件
//                SensorsAnalyticsAutoTrackEventType.APP_START |                               //开启全埋点启动事件
//                SensorsAnalyticsAutoTrackEventType.APP_END |                                 //开启全埋点退出事件
//                SensorsAnalyticsAutoTrackEventType.APP_VIEW_SCREEN)                          //开启全埋点浏览事件
//                .enableJavaScriptBridge(true)
//                .enableLog(true);                                                              //开启神策调试日志，默认关闭(调试时，可开启日志)。
//        //利用初始化的 SAConfigOptions 对象开启 crash 信息采集
//        saConfigOptions.enableTrackAppCrash();
//        SensorsDataAPI.startWithConfigOptions(mContext, saConfigOptions);
//        SensorsUtils.appInstall(mContext);

//        try {
//            SensorsDataAPI.sharedInstance(mContext, SA_SERVER_URL, // 数据接收的 URL
//                    SensorsDataAPI.DebugMode.DEBUG_ONLY); // Debug 模式选项
//            // 初始化SDK后，获取应用名称设置为公共属性
//            JSONObject properties = new JSONObject();
//            properties.put("app_name", getAppName(mContext));
//            SensorsDataAPI.sharedInstance().registerSuperProperties(properties);
//
//            // 打开自动采集, 并指定追踪哪些 AutoTrack 事件
//            List<SensorsDataAPI.AutoTrackEventType> eventTypeList = new ArrayList<>();
//            // $AppStart
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_START);
//            // $AppEnd
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_END);
//            // $AppViewScreen
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN);
//            // $AppClick
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_CLICK);
//            SensorsDataAPI.sharedInstance().enableAutoTrack(eventTypeList);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//
//        // 打开自动采集, 并指定追踪哪些自动采集事件
//        try {
//            List<SensorsDataAPI.AutoTrackEventType> eventTypeList = new ArrayList<>();
//            // $AppStart
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_START);
//            // $AppEnd
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_END);
//            // $AppViewScreen
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN);
//            // $AppClick
//            eventTypeList.add(SensorsDataAPI.AutoTrackEventType.APP_CLICK);
//            SensorsDataAPI.sharedInstance().enableAutoTrack(eventTypeList);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        if (UserData.getUserInfo() != null && !StringUtil.isNullOrEmpty(UserData.getUserInfo().getMediaId())) {
//            //注册成功、登录成功、初始化SDK后  调用 login 传入用户 ID
//            SensorsDataAPI.sharedInstance().login(StringUtil.setStrText(UserData.getUserInfo().getMediaType()) + "_" + UserData.getUserInfo().getMediaId());
//        }
//        //公共属性
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("platform", "AndroidApp");
//            SensorsDataAPI.sharedInstance().registerSuperProperties(properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//
//        //开启 Fragment 页面浏览事件自动采集
//        SensorsDataAPI.sharedInstance().trackFragmentAppViewScreen();
//    }


    /**
     * @param mContext 渠道追踪
     */
//    public static void appInstall(Context mContext) {
//        try {
//            String downloadChannel = null;
//            // 获取下载商店的渠道
//            //  downloadChannel = SensorsDataUtils.getApplicationMetaData(mContext, "weiyan22222");
//            downloadChannel = StringUtil.getChannelName(mContext);
//            if (StringUtil.isNullOrEmpty(downloadChannel)) {
//                downloadChannel = "haiwai_news";
//            }
//            JSONObject properties = new JSONObject();
//            //这里示例 DownloadChannel 记录下载商店的渠道(下载渠道)。如果需要多个字段来标记渠道包，请按业务实际需要添加。
//            properties.put("DownloadChannel", downloadChannel);
//            //记录激活事件、渠道追踪，这里激活事件取名为 AppInstall。
//            SensorsDataAPI.sharedInstance().trackInstallation("AppInstall", properties);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    /**
     * 个人神策属性设置-只在注册时使用
     *
     * @param phone
     */
//    public static void profileSet(String sex, String phone, String longitude, String latitude, String email, String school, String registerTime) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("userType", "平台用户");
//            properties.put("gender", sex);
//            properties.put("phone", phone);
//            properties.put("longitude", longitude);
//            properties.put("latitude", latitude);
//            properties.put("email", email);
//            properties.put("school", school);
//            if (!TextUtils.isEmpty(registerTime)) {
//                properties.put("registerTime", DateUtils.getUTCTime(Long.parseLong(registerTime)));
//            }
//            SensorsDataAPI.sharedInstance().profileSet(properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }

//    public static void profileSet(String mediaType, String nickName, String mediaId) {
//        try {
//            SensorsDataAPI.sharedInstance().login(mediaType + "_" + mediaId);
//            JSONObject properties = new JSONObject();
//            properties.put("mediaType", mediaType);
//            properties.put("mediaName", nickName);
//            properties.put("nickname", nickName);
//            properties.put("mediaId", mediaId);
//            SensorsDataAPI.sharedInstance().profileSet(properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static void profileSet(int year) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("year", year);
//            SensorsDataAPI.sharedInstance().profileSet(properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static void profileSet(String city, String country) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("city", city);
//            properties.put("country", SharedPrefHelper.getInstance(SoftApplication.softApplication).getCountry());
//            properties.put("province", SharedPrefHelper.getInstance(SoftApplication.softApplication).getCity());
//            SensorsDataAPI.sharedInstance().profileSet(properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 点击注册新用户按钮
//     */
//    public static void registerButtonClick() {
//        JSONObject properties = new JSONObject();
//
//        SensorsDataAPI.sharedInstance().track("registerButtonClick", properties);
//    }
//
//
//    /**
//     * 点击获取验证码按钮 登录，注册，找回密码
//     *
//     * @param service_type
//     */
//    public static void getCode(String service_type) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("service_type", service_type);
//            SensorsDataAPI.sharedInstance().track("getCode", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    /**
//     * 点击登录按钮
//     */
//    public static void loginButtonClick() {
//        JSONObject properties = new JSONObject();
//        SensorsDataAPI.sharedInstance().track("loginClick", properties);
//    }
//
//
//    /**
//     * 点击搜索栏
//     */
//    public static void searchColumClick() {
//        JSONObject properties = new JSONObject();
//        SensorsDataAPI.sharedInstance().track("searchColumClick", properties);
//    }
//
//    /**
//     * 搜索埋点
//     *
//     * @param keyword             关键字
//     * @param isHistoryWordUsed   是否使用搜索历史
//     * @param isRecommendWordUsed 是否使用推荐词
//     */
//    public static void sendSearchRequest(String keyword, Boolean hasResult, Boolean isHistoryWordUsed, Boolean isRecommendWordUsed, String searchType) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("keyword", keyword);
//            properties.put("hasResult", hasResult);
//            properties.put("isHistoryWordUsed", isHistoryWordUsed);
//            properties.put("isRecommendWordUsed", isRecommendWordUsed);
//            properties.put("searchType", searchType);
//            SensorsDataAPI.sharedInstance().track("search", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 点击搜索结果埋点
//     *
//     * @param key_word        关键字
//     * @param position_number 序列号
//     * @param content_ID
//     */
//    public static void searchResultClick(String key_word, int position_number, String content_ID, String contentTitle, String searchType) {
//        if (!TextUtils.isEmpty(key_word)) {
//            //searchContent是从海客号或者其他地方传过来的值，最终都会给转成searchText搜索词
//            try {
//                JSONObject properties = new JSONObject();
//                properties.put("keyword", key_word);
////                properties.put("click_number", position_number);//宪生让去掉这个属性0724
//                properties.put("contentId", content_ID);
//                properties.put("contentTitle", contentTitle);
//                properties.put("searchType", searchType);
//                SensorsDataAPI.sharedInstance().track("searchResult", properties);
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//
//    /**
//     * 开屏点击埋点
//     * <p>
//     * contentID       内容id
//     * contentTitle    内容标题
//     * contentShowType 阅读类别
//     * contentChannel  频道list
//     * contentTag      标签--开屏图关键词置空吧   - 付轩，倪工，威岩商量的
//     */
//    public static void OpenScreenClick(SensorsShareBean sensorsBean) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("content_ID", sensorsBean.getContentID());
//            properties.put("content_name", sensorsBean.getContentTitle());
//            properties.put("content_category", sensorsBean.getContentShowType());
//
//            JSONArray channelJsonList = new JSONArray();
//            if (sensorsBean.getContentChannel() != null) {
//                for (String contentChannel : sensorsBean.getContentChannel()) {
//                    channelJsonList.put(StringUtil.setStrText(contentChannel));
//                }
//            }
//            properties.put("channel_id", channelJsonList);
//            properties.put("content_show_type", sensorsBean.getContentShowType());
//            properties.put("content_tag", sensorsBean.getContentTag());
//            SensorsDataAPI.sharedInstance().track("OpenScreenClick", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 底部tab点击埋点
//     *
//     * @param tabName
//     */
//    public static void tabClick(String tabName) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("tabName", tabName);
//            SensorsDataAPI.sharedInstance().track("tabClick", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 顶部频道点击埋点
//     *
//     * @param channelID
//     */
//    public static void channelClick(String channelID, String channelName) {
//        try {
//            JSONObject properties = new JSONObject();
//            JSONArray channelJsonList = new JSONArray();
//            channelJsonList.put(channelID);
//            properties.put("channelID", channelJsonList);
//            JSONArray channelNameJsonList = new JSONArray();
//            channelNameJsonList.put(channelName);
//            properties.put("channelName", channelNameJsonList);
//            SensorsDataAPI.sharedInstance().track("channelClick", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    /**
//     * 各个页面分享点击埋点
//     *
//     * @param sensorsShareBean
//     * @param shareWay
//     */
//    public static void shareMethod(SensorsShareBean sensorsShareBean, String shareWay) {
//        if (sensorsShareBean != null) {
//            try {
//                JSONObject properties = new JSONObject();
//                properties.put("contentId", sensorsShareBean.getContentID());
//                properties.put("contentTitle", sensorsShareBean.getContentTitle());
//                properties.put("contentType", sensorsShareBean.getContentType());
//                properties.put("author_mediaId", sensorsShareBean.getAuthor_mediaId());
//                properties.put("author_pgcId", sensorsShareBean.getAuthor_pgcId());
//                properties.put("author_type", sensorsShareBean.getAuthor_type());
//                properties.put("author_medianame", sensorsShareBean.getAuthor_medianame());
//                if (UserData.getUserInfo() != null) {
//                    properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                    properties.put("mediaName", UserData.getUserInfo().getName());
//                    properties.put("mediaType", UserData.getUserInfo().getMediaType());
//                }
//                JSONArray channelJsonList = new JSONArray();
//                if (sensorsShareBean.getContentChannel() != null) {
//                    for (String contentChannel : sensorsShareBean.getContentChannel()) {
//                        channelJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelID", channelJsonList);
//                JSONArray channelNameJsonList = new JSONArray();
//                List<String> channelName = sensorsShareBean.getChannelName();
//                if (channelName != null && channelName.size() > 0) {
//                    for (String contentChannel : channelName) {
//                        channelNameJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelName", channelNameJsonList);
//                JSONArray contentTagList = new JSONArray();
//                if (sensorsShareBean.getContentTag() != null && sensorsShareBean.getContentTag().size() > 0) {
//                    for (CategoryBean contentTag : sensorsShareBean.getContentTag()) {
//                        contentTagList.put(StringUtil.setStrText(contentTag.getTitle()));
//                    }
//                }
//                properties.put("contentTag", contentTagList);
//                properties.put("shareWay", shareWay);
//                if (sensorsShareBean.getPublishTime() != 0) {
//                    properties.put("publishTime", DateUtils.getUTCTime(sensorsShareBean.getPublishTime()));
//                } else {
//                    if (!TextUtils.isEmpty(sensorsShareBean.getCreateTime()) && !sensorsShareBean.getCreateTime().contains("-")) {
//                        properties.put("publishTime", DateUtils.getUTCTime(Long.parseLong(sensorsShareBean.getCreateTime())));
//                    } else {
//                        properties.put("publishTime", sensorsShareBean.getCreateTime());
//                    }
//                }
//                SensorsDataAPI.sharedInstance().track("share", properties);
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    /**
//     * 各个页面分享分享成功
//     *
//     * @param sensorsShareBean
//     * @param shareWay
//     */
//    public static void shareSuccess(SensorsShareBean sensorsShareBean, String shareWay) {
//        if (sensorsShareBean != null) {
//            try {
//                JSONObject properties = new JSONObject();
//                properties.put("contentId", sensorsShareBean.getContentID());
//                properties.put("contentTitle", sensorsShareBean.getContentTitle());
//                JSONArray channelJsonList = new JSONArray();
//                if (sensorsShareBean.getContentChannel() != null) {
//                    for (String contentChannel : sensorsShareBean.getContentChannel()) {
//                        channelJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelID", channelJsonList);
//                properties.put("contentTag", sensorsShareBean.getContentTag());
//                properties.put("shareWay", shareWay);
//                properties.put("publishTime", DateUtils.getUTCTime(sensorsShareBean.getPublishTime()));
//
//                SensorsDataAPI.sharedInstance().track("share", properties);
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    /**
//     * @param sensorsShareBean 收藏
//     */
//    public static void favorite(SensorsShareBean sensorsShareBean) {
//        if (sensorsShareBean != null) {
//            try {
//                JSONObject properties = new JSONObject();
//                if (sensorsShareBean.getOperationType().equals("0")) {
//                    properties.put("operationType", "取消收藏");
//                } else if (sensorsShareBean.getOperationType().equals("1")) {
//                    properties.put("operationType", "收藏");
//                }
//                properties.put("contentId", sensorsShareBean.getContentID());
//                properties.put("contentTitle", sensorsShareBean.getContentTitle());
//                properties.put("contentType", sensorsShareBean.getContentType());
//                if (UserData.getUserInfo() != null) {
//                    properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                    properties.put("mediaName", UserData.getUserInfo().getName());
//                    properties.put("mediaType", UserData.getUserInfo().getMediaType());
//                }
//                properties.put("publishTime", DateUtils.getUTCTime(sensorsShareBean.getPublishTime()));
//                JSONArray channelJsonList = new JSONArray();
//                if (sensorsShareBean.getContentChannel() != null) {
//                    for (String contentChannel : sensorsShareBean.getContentChannel()) {
//                        channelJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("author_mediaId", sensorsShareBean.getAuthor_mediaId());
//                properties.put("author_pgcId", sensorsShareBean.getAuthor_pgcId());
//                properties.put("author_type", sensorsShareBean.getAuthor_type());
//                properties.put("author_medianame", sensorsShareBean.getAuthor_medianame());
//                properties.put("channelID", channelJsonList);
//                JSONArray channelNameJsonList = new JSONArray();
//                List<String> channelName = sensorsShareBean.getChannelName();
//                if (channelName != null && channelName.size() > 0) {
//                    for (String contentChannel : channelName) {
//                        channelNameJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelName", channelNameJsonList);
//                JSONArray contentTagList = new JSONArray();
//                if (sensorsShareBean.getContentTag() != null && sensorsShareBean.getContentTag().size() > 0) {
//                    for (CategoryBean contentTag : sensorsShareBean.getContentTag()) {
//                        contentTagList.put(contentTag.getTitle());
//                    }
//                }
//                properties.put("contentTag", contentTagList);
//                SensorsDataAPI.sharedInstance().track("favorite", properties);
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    /**
//     * @param sensorsShareBean
//     * @param publish_time       发布时间
//     * @param content_source     视频来源
//     * @param content_time       视频时长
//     * @param play_duration      播放时长
//     * @param related_content_id 直接关联的内容id
//     * @param issuer             发稿人
//     * @param author_name        作者名称
//     * @param responsible_editor 责任编辑
//     */
//    public static void videoPlayFinish(SensorsShareBean sensorsShareBean, String publish_time, String content_source, String content_time, int play_duration, String related_content_id, String issuer, String author_name, String responsible_editor) {
//        if (sensorsShareBean != null) {
//            try {
//                JSONObject properties = new JSONObject();
//                properties.put("content_ID", sensorsShareBean.getContentID());
//                properties.put("content_name", sensorsShareBean.getContentTitle());
//                JSONArray channelJsonList = new JSONArray();
//                if (sensorsShareBean.getContentChannel() != null) {
//                    for (String contentChannel : sensorsShareBean.getContentChannel()) {
//                        channelJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channel_id", channelJsonList);
//
//                properties.put("content_category", sensorsShareBean.getContentShowType());
//                properties.put("content_tag", sensorsShareBean.getContentTag());
////                if ("4" == sensorsShareBean.getSensorType()) {
////                    properties.put("publish_time", DateUtils.getUTCTime(Long.parseLong(publish_time)));  // 小视频是个时间戳
////                    properties.put("content_time", content_time);//小视频的播放时长是个小于60秒的数值
////                } else {
////                    properties.put("publish_time", publish_time);// 润远已经给了格式，不用再转
////                    properties.put("content_time",content_time);//视觉格式需要转换一下
////                }
//
//                properties.put("content_source", content_source);
//
//
//                properties.put("play_duration", play_duration);
//
//                properties.put("related_content_id", related_content_id);
//                properties.put("issuer", issuer);
//                properties.put("author_name", author_name);
//                properties.put("responsible_editor", responsible_editor);
//
//                SensorsDataAPI.sharedInstance().track("videoPlayFinish", properties);
//
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    /**
//     * @param context App 的 Context
//     * @return debug return true,release return false
//     * 用于判断是 debug 包，还是 relase 包
//     */
//    public static boolean isDebugMode(Context context) {
//        try {
//            ApplicationInfo info = context.getApplicationInfo();
//            return (info.flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    /**
//     * @param context App 的 Context
//     *                获取应用程序名称
//     */
//    public static String getAppName(Context context) {
//        try {
//            PackageManager packageManager = context.getPackageManager();
//            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
//            int labelRes = packageInfo.applicationInfo.labelRes;
//            return context.getResources().getString(labelRes);
//        } catch (PackageManager.NameNotFoundException e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//
//    /**
//     * 内容类别：文章、图集、小视频，新鲜事，话题，事件，专题，活动，视觉，外链
//     * ——————————————————————
//     * 显示类型：文章、图集、小视频，新鲜事，爆料，话题，事件，专题，活动，视觉
//     * <p>
//     * 接收后台返的展示类型 sensorType:
//     * 新鲜事 2   活动 3       小视频 4
//     * 话题  9    爆料10       评论 11
//     * 图文 12    图集 13      视觉 15
//     * 专题 16    外链 17      事件 18    用户 19
//     *
//     * @param contentId      内容id
//     * @param contentTitle   内容标题
//     * @param sensorType     内容类型-展现类型
//     * @param contentChannel 频道id-后台返的
//     * @param contentTag     标签
//     * @return
//     */
//
//    public static SensorsShareBean getShareBean(String contentId, String contentTitle, String sensorType, List<String> contentChannel, String contentTag) {
//        SensorsShareBean sensorsShareBean = new SensorsShareBean();
//        sensorsShareBean.setContentID(contentId);
//        sensorsShareBean.setContentTitle(contentTitle);
//        sensorsShareBean.setSensorType(sensorType);
//        if (sensorType != null) {
//            switch (sensorType) {
//                case "CT001":
//                    sensorsShareBean.setContentShowType("图文");
//                    sensorsShareBean.setContent_category("图文");
//                    break;
//                case "CT002":
//                    sensorsShareBean.setContentShowType("图集");
//                    sensorsShareBean.setContent_category("图集");
//                    break;
//                case "CT003":
//                    sensorsShareBean.setContentShowType("视频");
//                    sensorsShareBean.setContent_category("视频");
//                    break;
//                case "CT004":
//                    sensorsShareBean.setContentShowType("外链");
//                    sensorsShareBean.setContent_category("外链");
//                    break;
//                case "CT005":
//                    sensorsShareBean.setContentShowType("专题");
//                    sensorsShareBean.setContent_category("专题");
//                    break;
//                case "CT006":
//                    sensorsShareBean.setContentShowType("话题");
//                    sensorsShareBean.setContent_category("话题");
//                    break;
//                case "CT007":
//                    sensorsShareBean.setContentShowType("新鲜事");
//                    sensorsShareBean.setContent_category("新鲜事");
//                    break;
//                case "CT008":
//                    sensorsShareBean.setContentShowType("小视频");
//                    sensorsShareBean.setContent_category("小视频");
//                    break;
//                case "CT009":
//                    sensorsShareBean.setContentShowType("活动");
//                    sensorsShareBean.setContent_category("活动");
//                    break;
//                case "CT010":
//                    sensorsShareBean.setContentShowType("评论");
//                    sensorsShareBean.setContent_category("评论");
//                    break;
//                case "CT012":
//                    sensorsShareBean.setContentShowType("商品");
//                    sensorsShareBean.setContent_category("商品");
//                    break;
//                case "CT015":
//                    sensorsShareBean.setContentShowType("圈子");
//                    sensorsShareBean.setContent_category("圈子");
//                    break;
//                default:
//                    sensorsShareBean.setContentShowType("其他");
//                    sensorsShareBean.setContent_category("其他");
//                    break;
//            }
//        } else {
//            sensorsShareBean.setContentShowType("其他");
//            sensorsShareBean.setContent_category("其他");
//        }
//
//        sensorsShareBean.setContentChannel(contentChannel);
//
//        return sensorsShareBean;
//    }
//
//    public static SensorsShareBean getShareBean(String createTime, long publishTime, String contentId, String contentTitle, String sensorType, List<String> contentChannel, List<String> channelName, List<CategoryBean> contentTag) {
//        SensorsShareBean sensorsShareBean = new SensorsShareBean();
//        sensorsShareBean.setContentID(contentId);
//        sensorsShareBean.setChannelName(channelName);
//        sensorsShareBean.setContentTitle(contentTitle);
//        sensorsShareBean.setContentType(sensorType);
//        if (publishTime != 0) {
//            sensorsShareBean.setPublishTime(publishTime);
//        } else {
//            sensorsShareBean.setCreateTime(createTime);
//        }
//        sensorsShareBean.setContentChannel(contentChannel);
//        sensorsShareBean.setContentTag(contentTag);
//        return sensorsShareBean;
//    }
//
//    public static SensorsShareBean getFavoriteBean(String operationType, long publishTime, String contentId, String contentTitle, String sensorType, List<String> contentChannel, List<String> channelName, List<CategoryBean> contentTag, String author_mediaId, String author_pgcId, String author_type, String author_medianame) {
//        SensorsShareBean sensorsShareBean = new SensorsShareBean();
//        sensorsShareBean.setContentID(contentId);
//        sensorsShareBean.setContentTitle(contentTitle);
//
//        sensorsShareBean.setOperationType(operationType);
//        sensorsShareBean.setContentType(sensorType);
//        sensorsShareBean.setPublishTime(publishTime);
//        sensorsShareBean.setContentChannel(contentChannel);
//        sensorsShareBean.setChannelName(channelName);
//        sensorsShareBean.setContentTag(contentTag);
//        sensorsShareBean.setAuthor_mediaId(author_mediaId);
//        sensorsShareBean.setAuthor_type(author_type);
//        sensorsShareBean.setAuthor_pgcId(author_pgcId);
//        sensorsShareBean.setAuthor_medianame(author_medianame);
//
//
//        return sensorsShareBean;
//    }
//
//    /**
//     * 内容曝光
//     */
//    public static final int EVENT_CONTENT_EXPOSURE = 1;
//
//    /**
//     * 内容点击
//     */
//    public static final int EVENT_CLICK_WEB_NEWS_DETAIL = 2;
//
//    /**
//     * 内容详情浏览
//     */
//    public static final int EVENT_VIEW_WEB_NEWS_DETAIL = 3;
//
//    /**
//     * 内容曝光、内容点击、内容详情浏览
//     *
//     *
//     */
//    public static void contentEvent(String content_ID, String contentTitle,
//                                    List<CategoryBean> contentTag, List<String> channel_id, List<String> channelName, String contentType,
//                                    String publish_time, String author_mediaId, String author_pgcId, String author_type, String author_medianame) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("contentId", content_ID);
//            properties.put("contentTitle", contentTitle);
//            if (UserData.getUserInfo() != null) {
//                properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                properties.put("mediaName", UserData.getUserInfo().getName());
//                properties.put("mediaType", UserData.getUserInfo().getMediaType());
//            }
//            properties.put("author_mediaId", author_mediaId);
//            properties.put("author_pgcId", author_pgcId);
//            properties.put("author_type", author_type);
//            properties.put("author_medianame", author_medianame);
//            JSONArray tagArray = new JSONArray();
//            if (contentTag != null) {
//                for (CategoryBean tag : contentTag) {
//                    tagArray.put(StringUtil.setStrText(tag.getTitle()));
//                }
//            }
//            properties.put("contentTag", tagArray);
//            JSONArray jsonArrayChannelId = new JSONArray();
//            if (channel_id != null) {
//                for (String s : channel_id) {
//                    jsonArrayChannelId.put(s);
//                }
//            }
//            properties.put("channelID", jsonArrayChannelId);
//            JSONArray channelNameJsonList = new JSONArray();
//
//            if (channelName != null && channelName.size() > 0) {
//                for (String contentChannel : channelName) {
//                    channelNameJsonList.put(contentChannel);
//                }
//            }
//            properties.put("channelName", channelNameJsonList);
//            properties.put("contentType", contentType);
//            if (!TextUtils.isEmpty(publish_time)) {
//                properties.put("publishTime", DateUtils.getUTCTime(Long.parseLong(publish_time)));
//            }
//            SensorsDataAPI.sharedInstance().track("contentDetailView", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 关注按钮点击埋点
//     */
//    public static void attentionClick(String interestedId, String mediaType, String operationType) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("interested_mediaId", interestedId);
//            properties.put("interested_mediaType", mediaType);
//            if (operationType != null) {
//                if (operationType.equals("1") || operationType.equals("2")) {
//                    properties.put("operationType", "取消关注");
//                } else if (operationType.equals("0") || operationType.equals("3")) {
//                    properties.put("operationType", "关注");
//                }
//            } else {
//                properties.put("operationType", "关注");
//            }
//            SensorsDataAPI.sharedInstance().track("interest", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 关注按钮点击埋点
//     */
//    public static void attentionAppClick(String interestedId, String mediaType, String operationType) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("interested_mediaId", interestedId);
//            properties.put("interested_mediaType", mediaType);
//            if (operationType.equals("0") || operationType.equals("3")) {
//                properties.put("operationType", "取消关注");
//            } else if (operationType.equals("1") || operationType.equals("2")) {
//                properties.put("operationType", "关注");
//            }
//            SensorsDataAPI.sharedInstance().track("interest", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 点赞按钮点击埋点
//     */
//    public static void likeClick(String operationType, String likeType, String contentId, String contentTitle, List<CategoryBean> contentTag, String contentType, List<String> channelId, List<String> channelName, long publishTime, String author_mediaId, String author_pgcId, String author_type, String author_medianame) {
//        try {
//            JSONObject properties = new JSONObject();
//            if (operationType.equals("0")) {
//                properties.put("operationType", "取消点赞");
//            } else if (operationType.equals("1")) {
//                properties.put("operationType", "点赞");
//            }
//            properties.put("author_mediaId", author_mediaId);
//            properties.put("author_pgcId", author_pgcId);
//            properties.put("author_type", author_type);
//            properties.put("author_medianame", author_medianame);
//
//            properties.put("likeType", likeType);
//            properties.put("contentId", contentId);
//            properties.put("contentTitle", contentTitle);
//            if (UserData.getUserInfo() != null) {
//                properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                properties.put("mediaName", UserData.getUserInfo().getName());
//                properties.put("mediaType", UserData.getUserInfo().getMediaType());
//            }
//            JSONArray tagArray = new JSONArray();
//            if (contentTag != null) {
//                for (CategoryBean tag : contentTag) {
//                    tagArray.put(StringUtil.setStrText(tag.getTitle()));
//                }
//            }
//            properties.put("contentTag", tagArray);
//            properties.put("contentType", contentType);
//            JSONArray channelJsonList = new JSONArray();
//            if (channelId != null && channelId.size() > 0) {
//                for (String contentChannel : channelId) {
//                    channelJsonList.put(contentChannel);
//                }
//            }
//            properties.put("channelID", channelJsonList);
//            JSONArray channelNameJsonList = new JSONArray();
//            if (channelName != null && channelName.size() > 0) {
//                for (String contentChannel : channelName) {
//                    channelNameJsonList.put(contentChannel);
//                }
//            }
//            properties.put("channelName", channelNameJsonList);
//            properties.put("publishTime", DateUtils.getUTCTime(publishTime));
//            SensorsDataAPI.sharedInstance().track("like", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /***
//     * 推荐
//     * @param sensorsBean
//     */
//    public static void recommend(SensorsShareBean sensorsBean, int event_duration) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("contentId", sensorsBean.getContentID());
//            JSONArray channelJsonList = new JSONArray();
//            if (sensorsBean.getContentChannel() != null) {
//                for (String contentChannel : sensorsBean.getContentChannel()) {
//                    channelJsonList.put(contentChannel);
//                }
//            }
//            properties.put("channelID", channelJsonList);
//            properties.put("event_duration", event_duration);
//            SensorsDataAPI.sharedInstance().track("recommend", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 话题详情浏览
//     */
//    public static void topicDetailsVeiw(String contentId, String contentTitle, String contentType, int topicParticipants) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("contentId", contentId);
//            properties.put("contentTitle", contentTitle);
//            properties.put("contentType", contentType);
//            properties.put("topicParticipants", topicParticipants);
//            if (UserData.getUserInfo() != null) {
//                properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                properties.put("mediaName", UserData.getUserInfo().getName());
//                properties.put("mediaType", UserData.getUserInfo().getMediaType());
//            }
//            SensorsDataAPI.sharedInstance().track("topicDetailsVeiw", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 专题详情浏览
//     */
//    public static void specialDetail(String specialId, String specialType, String specialTitle) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("specialId", specialId);
//            properties.put("specialType", specialType);
//            properties.put("specialTitle", specialTitle);
//            if (UserData.getUserInfo() != null) {
//                properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                properties.put("mediaName", UserData.getUserInfo().getName());
//                properties.put("mediaType", UserData.getUserInfo().getMediaType());
//            }
//            SensorsDataAPI.sharedInstance().track("specialDetail", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static void videoPlay(SensorsShareBean sensorsShareBean, List<String> channelId, List<String> channelName, double videoTime, int playTimes) {
//        if (sensorsShareBean != null) {
//            try {
//                JSONObject properties = new JSONObject();
//                properties.put("contentId", sensorsShareBean.getContentID());
//                properties.put("contentTitle", sensorsShareBean.getContentTitle());
//                if (UserData.getUserInfo() != null) {
//                    properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                    properties.put("mediaName", UserData.getUserInfo().getName());
//                    properties.put("mediaType", UserData.getUserInfo().getMediaType());
//                }
//                JSONArray contentTagList = new JSONArray();
//                if (sensorsShareBean.getContentTag() != null && sensorsShareBean.getContentTag().size() > 0) {
//                    for (CategoryBean contentTag : sensorsShareBean.getContentTag()) {
//                        contentTagList.put(StringUtil.setStrText(contentTag.getTitle()));
//                    }
//                }
//                properties.put("author_mediaId", sensorsShareBean.getAuthor_mediaId());
//                properties.put("author_pgcId", sensorsShareBean.getAuthor_pgcId());
//                properties.put("author_type", sensorsShareBean.getAuthor_type());
//                properties.put("author_medianame", sensorsShareBean.getAuthor_medianame());
//                properties.put("contentTag", contentTagList);
//                properties.put("contentType", sensorsShareBean.getContentType());
//                JSONArray channelJsonList = new JSONArray();
//                if (channelId != null && channelId.size() > 0) {
//                    for (String contentChannel : channelId) {
//                        channelJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelID", channelJsonList);
//                JSONArray channelNameJsonList = new JSONArray();
//                if (channelName != null && channelName.size() > 0) {
//                    for (String contentChannel : channelName) {
//                        channelNameJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelName", channelNameJsonList);
//                properties.put("videoTime", videoTime);
//                properties.put("playTimes", playTimes);
//                properties.put("publishTime", DateUtils.getUTCTime(sensorsShareBean.getPublishTime()));
//                SensorsDataAPI.sharedInstance().track("videoPlay", properties);
//
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    public static void videoEnd(SensorsShareBean sensorsShareBean, List<String> channelId, List<String> channelName, double videoTime, int playTimes, int playCompletionTimes, long playDuration) {
//        if (sensorsShareBean != null) {
//            try {
//                JSONObject properties = new JSONObject();
//                properties.put("contentId", sensorsShareBean.getContentID());
//                if (UserData.getUserInfo() != null) {
//                    properties.put("mediaId", UserData.getUserInfo().getMediaId());
//                    properties.put("mediaName", UserData.getUserInfo().getName());
//                    properties.put("mediaType", UserData.getUserInfo().getMediaType());
//                }
//                properties.put("author_mediaId", sensorsShareBean.getAuthor_mediaId());
//                properties.put("author_pgcId", sensorsShareBean.getAuthor_pgcId());
//                properties.put("author_type", sensorsShareBean.getAuthor_type());
//                properties.put("author_medianame", sensorsShareBean.getAuthor_medianame());
//                properties.put("contentTitle", sensorsShareBean.getContentTitle());
//                JSONArray contentTagList = new JSONArray();
//                if (sensorsShareBean.getContentTag() != null && sensorsShareBean.getContentTag().size() > 0) {
//                    for (CategoryBean contentTag : sensorsShareBean.getContentTag()) {
//                        contentTagList.put(StringUtil.setStrText(contentTag.getTitle()));
//                    }
//                }
//                properties.put("contentTag", contentTagList);
//                properties.put("contentType", sensorsShareBean.getContentType());
//                JSONArray channelJsonList = new JSONArray();
//                if (channelId != null && channelId.size() > 0) {
//                    for (String contentChannel : channelId) {
//                        channelJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelID", channelJsonList);
//                JSONArray channelNameJsonList = new JSONArray();
//                if (channelName != null && channelName.size() > 0) {
//                    for (String contentChannel : channelName) {
//                        channelNameJsonList.put(contentChannel);
//                    }
//                }
//                properties.put("channelName", channelNameJsonList);
//                properties.put("videoTime", videoTime);
//                properties.put("playTimes", playTimes + 1 + playCompletionTimes);
//                properties.put("playCompletionTimes", playCompletionTimes);
//                properties.put("playDuration", playDuration / 1000);
//                properties.put("publishTime", DateUtils.getUTCTime(sensorsShareBean.getPublishTime()));
//                SensorsDataAPI.sharedInstance().track("videoEnd", properties);
//
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    /***
//     * 推荐位展示
//     * @param advertSpaceName 位置名称
//     * @param advertSpaceId 位置ID
//     * @param advertId 推荐ID
//     * @param contentId 内容ID
//     * @param contentTitle 内容标题
//     * @param contentType 内容类别
//     * @param publishTime 发布时间
//     */
//    public static void advertView(String advertSpaceName, String advertSpaceId, String advertId, String contentId, String contentTitle, String contentType, long publishTime, String url) {
//        try {
//
//            JSONObject properties = new JSONObject();
//            properties.put("advertSpaceName", advertSpaceName);
//            properties.put("advertSpaceId", advertSpaceId);
//            properties.put("advertId", advertId);
//            properties.put("contentId", contentId);
//            properties.put("contentTitle", contentTitle);
//            properties.put("contentType", contentType);
//            properties.put("publishTime", DateUtils.getUTCTime(publishTime));
//            properties.put("url", url);
//            SensorsDataAPI.sharedInstance().track("advertView", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /***
//     * 推荐位点击
//     * @param advertSpaceName 位置名称
//     * @param advertSpaceId 位置ID
//     * @param advertId 推荐ID
//     * @param contentId 内容ID
//     * @param contentTitle 内容标题
//     * @param contentType 内容类别
//     * @param publishTime 发布时间
//     */
//    public static void advertClick(String advertSpaceName, String advertSpaceId, String advertId, String contentId, String contentTitle, String contentType, long publishTime, String url) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("advertSpaceName", advertSpaceName);
//            properties.put("advertSpaceId", advertSpaceId);
//            properties.put("advertId", advertId);
//            properties.put("contentId", contentId);
//            properties.put("contentTitle", contentTitle);
//            properties.put("contentType", contentType);
//            properties.put("publishTime", DateUtils.getUTCTime(publishTime));
//            properties.put("url", url);
//            SensorsDataAPI.sharedInstance().track("advertClick", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /***
//     * 推荐位跳过
//     * @param advertSpaceName 位置名称
//     * @param advertSpaceId 位置ID
//     * @param advertId 推荐ID
//     * @param contentId 内容ID
//     * @param contentTitle 内容标题
//     * @param contentType 内容类别
//     * @param publishTime 发布时间
//     */
//    public static void advertSkip(String advertSpaceName, String advertSpaceId, String advertId, String contentId, String contentTitle, String contentType, long publishTime, String url) {
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("advertSpaceName", advertSpaceName);
//            properties.put("advertSpaceId", advertSpaceId);
//            properties.put("advertId", advertId);
//            properties.put("contentId", contentId);
//            properties.put("contentTitle", contentTitle);
//            properties.put("contentType", contentType);
//            properties.put("publishTime", DateUtils.getUTCTime(publishTime));
//            SensorsDataAPI.sharedInstance().track("advertSkip", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    public static void videoEndLiveTrack(Context context,BaseSearchBean liveContentBean,
//                                         long playDuration, int playCompletionTimes) {
//        if (liveContentBean == null) {
//            return;
//        }
//        if (!SharedPrefHelper.getInstance(context).getFirstProtocol()) {
//            return ;
//        }
//        try {
//            JSONObject properties = new JSONObject();
//
//            properties.put("playDuration", playDuration);
//            properties.put("playCompletionTimes", playCompletionTimes);
//            properties.put("contentTitle", liveContentBean.getTitle());
//            if (liveContentBean.getContentType() != null) {
//                properties.put("contentType", liveContentBean.getContentType());
//            }
//            properties.put("contentId", liveContentBean.getId());
//
//            if (liveContentBean.getVideo() != null && liveContentBean.getVideo().size() > 0 && liveContentBean.getVideo().get(0).getLength() != null) {
//                properties.put("videoTime", StringUtil.getVideoTimeLength(liveContentBean.getVideo().get(0).getLength()));
//            }
//            properties.put("playTimes", liveContentBean.getPlayCount() + playCompletionTimes);
//            properties.put("publishTime", DateUtils.getUTCTime(liveContentBean.getCreateTimeStamp()));
//
//            properties.put("author_mediaId", StringUtil.setStrText(liveContentBean.getMediaId()));
//            properties.put("author_pgcId",  StringUtil.setStrText(liveContentBean.getPgcId()));
//            properties.put("author_type",  StringUtil.setStrText(liveContentBean.getMediaType()));
//            properties.put("author_medianame",  StringUtil.setStrText(liveContentBean.getMediaName()));
//            SensorsDataAPI.sharedInstance().track("videoEnd", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 退出直播
//     *
//     * @param liveContentBean
//     */
//    public static void exitLiveTrack(BaseSearchBean liveContentBean, long durationSecond) {
//        if (liveContentBean == null) {
//            return;
//        }
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("live_id", liveContentBean.getId());
//            properties.put("liveTitle", liveContentBean.getTitle());
//            properties.put("owner_uid", "pgc_" + StringUtil.setStrText(liveContentBean.getPgcId()));
//            properties.put("nickname", StringUtil.setStrText(liveContentBean.getMediaName()));
////            properties.put("anchorLevel", baseSearchBean.getTitle());
////            properties.put("anchorLabel", baseSearchBean.getTitle());
//            properties.put("liveParticipants", Long.parseLong(StringUtil.setIntText(liveContentBean.getViewPersonCount())));
//            String liveStatus = StringUtil.setStrText(liveContentBean.getLiveStatus());
//            if ("3".equals(liveStatus)) {
//                properties.put("participationType", "未开始");
//            } else if ("4".equals(liveStatus)) {
//                properties.put("participationType", "直播中");
//            } else if ("5".equals(liveStatus)) {
//                properties.put("participationType", "暂停");
//            } else if ("6".equals(liveStatus)) {
//                properties.put("participationType", "已结束");
//            } else if ("8".equals(liveStatus)) {
//                properties.put("participationType", "回顾");
//            }
//            properties.put("leave_time", DateUtils.getUTCTime(System.currentTimeMillis()));
//            properties.put("duration", durationSecond / 1000);
//            SensorsDataAPI.sharedInstance().track("exitLive", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    public static void joinLiveTrack(BaseSearchBean liveDetailBean) {
//        if (liveDetailBean == null) {
//            return;
//        }
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("live_id", liveDetailBean.getId());
//            properties.put("liveTitle", liveDetailBean.getTitle());
//            properties.put("owner_uid", "pgc_" + StringUtil.setStrText(liveDetailBean.getPgcId()));
//            properties.put("nickname", StringUtil.setStrText(liveDetailBean.getMediaName()));
////            properties.put("anchorLevel", baseSearchBean.getTitle());
////            properties.put("anchorLabel", baseSearchBean.getTitle());
//            properties.put("liveParticipants", Long.parseLong(StringUtil.setIntText(liveDetailBean.getViewPersonCount())));
//            String liveStatus = StringUtil.setStrText(liveDetailBean.getLiveStatus());
//            if ("3".equals(liveStatus)) {
//                properties.put("participationType", "未开始");
//            } else if ("4".equals(liveStatus)) {
//                properties.put("participationType", "直播中");
//            } else if ("5".equals(liveStatus)) {
//                properties.put("participationType", "暂停");
//            } else if ("6".equals(liveStatus)) {
//                properties.put("participationType", "已结束");
//            } else if ("8".equals(liveStatus)) {
//                properties.put("participationType", "回顾");
//            }
//            properties.put("join_time", DateUtils.getUTCTime(System.currentTimeMillis()));
//            SensorsDataAPI.sharedInstance().track("joinLive", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    public static void videoPlayLiveTrack(Context context,BaseSearchBean liveContentBean, int playCompletionTimes) {
//        if (liveContentBean == null) {
//            return;
//        }
//        if (!SharedPrefHelper.getInstance(context).getFirstProtocol()) {
//            return ;
//        }
//        try {
//            JSONObject properties = new JSONObject();
//            properties.put("contentTitle", liveContentBean.getTitle());
//
//            if (liveContentBean.getContentType() != null) {
//                properties.put("contentType", liveContentBean.getContentType());
//            }
//            properties.put("contentId", liveContentBean.getId());
//            //直播的viewCount是观看数
//            if (liveContentBean.getVideo() != null && liveContentBean.getVideo().size() > 0 && liveContentBean.getVideo().get(0).getLength() != null) {
//                properties.put("videoTime", StringUtil.getVideoTimeLength(liveContentBean.getVideo().get(0).getLength()));
//            }
//            properties.put("playTimes", liveContentBean.getPlayCount() + playCompletionTimes);
//            properties.put("publishTime", DateUtils.getUTCTime(liveContentBean.getCreateTimeStamp()));
//
//            properties.put("author_mediaId", StringUtil.setStrText(liveContentBean.getMediaId()));
//            properties.put("author_pgcId", StringUtil.setStrText(liveContentBean.getPgcId()));
//            properties.put("author_type", StringUtil.setStrText(liveContentBean.getMediaType()));
//            properties.put("author_medianame", StringUtil.setStrText(liveContentBean.getMediaName()));
//            SensorsDataAPI.sharedInstance().track("videoPlay", properties);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//    }
//
}
