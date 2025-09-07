package com.lcworld.haiwainet.receiver;

/**
 * 作者 Wang
 * 日期 2017/8/30.
 * 描述
 */

public class MessageEvent<T> {

    public static final int LANGUAGE_SWITH = 1000;  //语言切换更新
    public static final int REFRE_REFRESH_RECOMMEND = 1015;//刷新首页的推荐页
    public static final int REFRE_REFRESH_HOME_MODE = 1026;//刷新首页
    public static final int REFRESH_PULISHVIDEO_PROGRESS = 10011;//刷新首页加载进度


    public static final int REFRE_ACT_DETAIL = 10000;//刷新活动详情页，评论页和咨询页

    public static final int REFRE_NEWS_LIST = 1027;//新闻刷新
    public static final int NOINTEREST_NEWS_LIST = 1039;//不感兴趣，删除相应position数据
    public static final int UPDATE_CHANNELS = 1043;//栏目重置（无论是添加栏目，还是删除栏目，页面返回前统一发送该消息更新栏目集合）
    public static final int CLEAR_CACHE = 1042;//清楚缓存

    public static final int HOME_HIDE = 1038;//homefragment隐藏

    //事件触发
    public static final int DELETE_TOPIC = 1022;//新鲜事/爆料删除
    public static final int PUBLISH_FINISH = 1030;//发布爆料成功
    public static final int LOGIN_SUCC_ = 1035;//登录成功
    public static final int LOGIN_FAIL_ = 1036;//登录成功
    public static final int LOGIN_LOGOUT = 10351;//登录成功
    public static final int CHHANGE_PHONE_SUCC= 10352;//修改手机号成功

    //销毁国家和省份界面
    public static final int COUNTRY_FINISH = 1031;
    public static final int SELECT_NEWS = 1033;//选择新闻
    //跳转到附近fragment
    public static final int TURN_TO_NEARBY = 1061;
    //app下载成功
    public static final int DOWN_SUCCESS = 1077;


    public static final int TYPE_LIVE_SEE_BACK_GOTO_FULL_SCREEN = 10021;

    public static final int SET_TOOLBAR_LAYOUT_HEIGHT = 100234;

    //删除成功
    public static final int DELETE_SUCC = 10005;
    public static final int DELETE_SUCC_ALL = 10006;

    //取消活动成功
    public static final int CANCEL_SUCC = 1000000;
    //微信登陆成功
    public static final int LOGIN_WECHAT = 1000001;


    //学校保存成功
    public static final int SCHOOLBEAN = 1000002;

    public static final int Publish_Progress = 1000003;//发布进度
    public static final int Publish_Cover = 1000004;//发布的封面图

    public static final int JPUSH_SEND = 0x00008887;//通知栏推送
    public static final int PUSH_SEND_WORKER = 100235;//15分钟一个轮询

    public static final int ARTICLE_REPLY_COMMENT = 0x00008888;//删除新鲜事
    public static final int FRESH_REPLY_COMMENT = 0x00009999;//删除新鲜事
    public static final int VIDEO_REPLY_COMMENT = 0x00008899;//删除新鲜事

    public static final int ARTICLE_DELETE_REPLY = 0x00008088;//删除文章回复
    public static final int FRESH_DELETE_REPLY = 0x00009099;//删除新鲜事回复
    public static final int VIDEO_DELETE_REPLY = 0x00008099;//删除视频回复

    public static final int ARTICLE_DELETE_COMMENT = 0x00000888;//删除文章评论
    public static final int FRESH_DELETE_COMMENT = 0x00000999;//删除新鲜事评论
    public static final int VIDEO_DELETE_COMMENT = 0x00000899;//删除视频评论

    public static final int ARTICLE_PRAISED_REPLY = 0x00000088;//删除文章回复
    public static final int FRESH_PRAISED_REPLY = 0x00000099;//删除新鲜事回复
    public static final int VIDEO_PRAISED_REPLY = 0x00000099;//删除视频回复

    public static final int ARTICLE_PRAISED_COMMENT = 0x00000808;//删除文章评论
    public static final int FRESH_PRAISED_COMMENT = 0x00000909;//删除新鲜事评论
    public static final int VIDEO_PRAISED_COMMENT = 0x00000809;//删除视频评论

    public static final int ARTICLE_REFRESH = 0x00000880;//刷新文章
    public static final int ALTAS_REFRESH = 0x00000881;//刷新图集
    public static final int VIDEO_REFRESH = 0x00000890;//刷新视频
    public static final int FRESH_REFRESH = 0x00000990;//刷新新鲜事

    public static final int PUBLISH_CIRCLE = 0x00000991;//发布圈子



    public static final int GUANZHU_SUCC = 0x00000891;//关注成功

    public static final int Bitmap_SUCC = 0x00000892;//截屏成功

    public static final int LIVE_APPOINTMENT_SUCC = 0x00000893;//直播预约或取消预约成功




    private int code;
    private T data;
    private T data1;
    private String param1;
    private String param2;
    private Object object;
    private int param3;
    private int param4;


    public int getParam3() {
        return param3;
    }

    public void setParam3(int param3) {
        this.param3 = param3;
    }

    public int getParam4() {
        return param4;
    }

    public void setParam4(int param4) {
        this.param4 = param4;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public MessageEvent(int code) {
        this.code = code;
    }

    public MessageEvent(int code, T data) {
        this.code = code;
        this.data = data;
    }
    public MessageEvent(int code, T data, T data1) {
        this.code = code;
        this.data = data;
        this.data1 = data1;
    }

    public MessageEvent(int code, String param1) {
        this.code = code;
        this.param1 = param1;
    }

    public MessageEvent(int code, String param1,int param3) {
        this.code = code;
        this.param1 = param1;
        this.param3 = param3;
    }

    public MessageEvent(int code, int param3, Object object) {
        this.code = code;
        this.param3 = param3;
        this.object = object;
    }

    public MessageEvent(int code, int param3, int param4) {
        this.code = code;
        this.param3 = param3;
        this.param4 = param4;
    }
    public MessageEvent(int code, int param3, String param2, int param4) {
        this.code = code;
        this.param3 = param3;
        this.param2 = param2;
        this.param4 = param4;
    }

    public MessageEvent(int code, int param3, String param2) {
        this.code = code;
        this.param3 = param3;
        this.param2 = param2;
    }

    public MessageEvent(int code, int param3) {
        this.code = code;
        this.param3 = param3;
    }

    public MessageEvent(int code, String param1, String param2) {
        this.code = code;
        this.param1 = param1;
        this.param2 = param2;
    }

    public String getParam1() {
        return param1;
    }

    public void setParam1(String param1) {
        this.param1 = param1;
    }

    public String getParam2() {
        return param2;
    }

    public void setParam2(String param2) {
        this.param2 = param2;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData1() {
        return data1;
    }

    public void setData1(T data1) {
        this.data1 = data1;
    }

}
