package com.luck.picture.lib;

/**
 * 作者 Wang
 * 日期 2017/8/30.
 * 描述
 */

public class MessageEvent<T> {

    public static final int LANGUAGE_SWITH = 1000;  //语言切换更新
    public static final int NIGHT_SWITH = 1001;  //夜间模式切换更新
    public static final int REFRESH_LISTVIEW = 1002; //首页结合刷新
    public static final int REFRE_ATTENTION_LIST = 1003;  //刷新关注动态列表
    public static final int REFRE_SEARCH_TOPICLIST = 1009;  //刷新搜索爆料和新鲜事列表关注状态
    public static final int REFRE_SEARCH_TOPICLIST_LIKE = 1011;  //刷新搜索爆料和新鲜事列表点赞状态
    public static final int REFRE_ATTENTION_DETAILS = 1004;  //刷新关注详情
    public static final int REFRE_MY_DYNAMIC = 1005;  //刷新我的动态
    public static final int NEAR_TOPICE = 1007;//刷新附近的新鲜事
    public static final int PUBLISH = 1008;//发布爆料成功
    public static final int REFRE_REFRESH_MYINFO = 1010;//刷新我的信息
    public static final int REFRE_REFRESH_NEWR_PERSON = 1012;//刷新附近的人
    public static final int REFRE_REFRESH_TRACKS = 1013;//刷新我的足迹
    public static final int REFRE_REFRESH_HOME = 1014;//刷新首页
    public static final int REFRE_REFRESH_MAIN = 1023;
    public static final int REFRE_REFRESH_RECOMMEND = 1015;//刷新首页的推荐页
    public static final int REFRESH_NEWS_COMMENT = 1016;//刷新新闻评论详情页
    public static final int REFRESH_NEWS_DETAIL = 1017;//刷新新闻详情页
    public static final int REFRESH_NEWS_DISCLOSE = 1018;//刷新新闻爆料详情页
    public static final int REFRESH_MY_ATTENTION = 1019;//刷新我的关注
    public static final int REFRESH_MY_FANS = 1020;//刷新我的粉丝
    public static final int REFRESH_SEARCH_DYNAMIC = 1021;//刷新搜索动态列表
    public static final int REFRE_REFRESH_HOME_MODE = 1026;//刷新首页


    public static final int REFRE_ACT_DETAIL = 10000;//刷新活动详情页，评论页和咨询页
    public static final int REFRESH_MY_ATTENTION_WEIYAN = 10001;//上边有个刷新关注的方法，可是用那个体验不好，导致需要整个页面刷新，所以，自己做这个


    //刷新轨迹列表页
    public static final int REFRESH_EVENTS_LIST = 1025;

    public static final int REFRE_NEWS_LIST = 1027;//新闻刷新
    public static final int NOINTEREST_NEWS_LIST = 1039;//不感兴趣，删除相应position数据
    public static final int CLEARNEARPEOPLE_NEWS_LIST = 1040;//不感兴趣，删除相应position数据
    public static final int UPDATE_CHANNELS = 1043;//栏目重置（无论是添加栏目，还是删除栏目，页面返回前统一发送该消息更新栏目集合）
    public static final int REFRESH_COMMENT = 1041;//刷新评论列表
    public static final int CLEAR_CACHE = 1042;//清楚缓存

    public static final int HOME_HIDE = 1038;//homefragment隐藏

    //事件触发
    public static final int DELETE_TOPIC = 1022;//新鲜事/爆料删除
    public static final int DELETE_TOPIC_POST = 1024;//评论删除
    public static final int ADD_ATT = 10231;//添加关注人
    public static final int DELECT_ATT = 1032;//删除关注人
    public static final int PUBLISH_FINISH = 1030;//发布爆料成功
    public static final int LOGIN_SUCC = 1034;//登录成功
    public static final int LOGIN_LOGOUT = 10351;//登录成功

    //销毁国家和省份界面
    public static final int COUNTRY_FINISH = 1031;
    public static final int UPDATA_HOME_COLUMN = 1032;//修改首页栏目
    public static final int SELECT_NEWS = 1033;//选择新闻

    //添加新鲜事地图覆盖物
    public static final int ADD_TOCIC_OVERLAY = 1035;
    //添加附近的人地图覆盖物
    public static final int ADD_PERSON_OVERLAY = 1036;
    // 添加爆料和评论的地图覆盖物
    public static final int ADD_REPORT_COMMENT_OVERLAY = 1050;
    //刷新附近新鲜事
    public static final int REFRESH_NEARBY_TOPICS = 1060;
    //跳转到附近fragment
    public static final int TURN_TO_NEARBY = 1061;
    //app下载成功
    public static final int DOWN_SUCCESS = 1077;

    //搜索地点
    public static final int SEARCH_LOCAL = 1038;

    /**
     * 主题颜色更换
     */
    public static final int THEME_CHANGE = 1091;

    //视频操作
    public static final int TYPE_FINISH_VIDEO_VIEW_ACTIVYT = 10020;
    public static final int TYPE_LIVE_SEE_BACK_GOTO_FULL_SCREEN = 10021;
    public static final int TYPE_CHANGE_TO_UN_FULL_SECREEN = 10023;

    public static final int SET_TOOLBAR_LAYOUT_HEIGHT = 100234;


    //我的收藏编辑（资讯）
    public static final int EDIT_COLLEC_NEWS = 10001;
    //我的收藏编辑（事件）
    public static final int EDIT_COLLEC_EVENTS = 10002;
    //取消我的收藏编辑（资讯）
    public static final int UNEDIT_COLLEC_NEWS = 10003;
    //取消我的收藏编辑（事件）
    public static final int UNEDIT_COLLEC_EVENTS = 10004;
    //删除成功
    public static final int DELETE_SUCC = 10005;

    //取消活动成功
    public static final int CANCEL_SUCC = 1000000;
    //微信登陆成功
    public static final int LOGIN_WECHAT = 1000001;

    public static final int LIKE = 0x00001111;//点赞
    public static final int CANCEL_LIKE = 0x00002222;//取消点赞
    public static final int ADD_COMMENT = 0x00003333;//增加一条评论
    public static final int REDUCE_COMMENT = 0x00006666;//减少一条评论
    public static final int DELETE_COMMENT = 0x00004444;//删除评论
    public static final int DELETE_FRESH_THING = 0x00005555;//删除新鲜事


    private int code;
    private T data;
    private String param1;
    private String param2;
    private Object object;
    private int param3;

    public int getParam3() {
        return param3;
    }

    public void setParam3(int param3) {
        this.param3 = param3;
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

    public MessageEvent(int code, String param1) {
        this.code = code;
        this.param1 = param1;
    }

    public MessageEvent(int code, int param3, Object object) {
        this.code = code;
        this.param3 = param3;
        this.object = object;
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

}
