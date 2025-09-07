package com.lcworld.haiwainet.ui.home.holder;

public interface ContentType {
    int COMMON = 0x0000;
    int IMG1 = 0x0001;
    int IMG3 = 0x0002;
    int VIDEO = 0x0003;
    int ATLAS = 0x0004;
    int UGC = 0x0006;//新鲜事  小视频  爆料
    int HISTORY = 0x0007;
    int BANNER_AND_HOT = 0x0008;
    int BANNER_AND_TOPIC = 0x0011;
    int FIRST_TIME = 0x0012;
    int SPECIAL_IMG_SMALL = 0x0013;
    int SPECIAL_IMG_BIG = 0x0014;
    int SPECIAL_IMG_SIGNAL = 0x0025;
    int SPECIAL_IMG_MULTIPLE = 0x0015;
    int RECOMMEND_VIDEO_TOP = 0x0016;
    int SPECIAL_IMG_NO = 0x0028;

    int SMALL_VIDEO = 0x0027; //专为横滑做小视频类型
    int LIVE = 0x0028;
    int RECOMMEND_RELATED_NEWS = 0x0022;
    int SEARCH_TOPIC = 0x0088;
    int HOR_CIRCLE = 0x0089;
    /**
     * 留学banner
     */
    int STUDY_ABROAD_BANNER = 0X0017;
    /**
     * 留学板块
     */
    int STUDY_ABROAD_PLATE = 0x0018;
    /**
     * 留学慕课
     */
    int STUDY_ABROAD_MOOCS = 0x0019;
    /**
     * 热门圈子
     */
    int POPULAR_CIRCLE = 0x0020;
    /**
     * 搜索海客号
     */
    int SEARCH_HAIKEHAO = 0x0021;
    /**
     * 搜索海客号
     */
    int DISCOVER_BANNER = 0x0023;
    /**
     * 安全提醒
     */
    int SAFETY_REMINDER_LIST = 0x0024;
    /**
     * 横滑卡片
     */
    int HOR_CARD = 0x0026;

    /**
     * 直播banner
     */
    int BANNER_LIVE = 0x0029;
    /**
     * 推荐广告流
     */
    int RECOMMEND_AD = 0x0030;
    /**
     * 超级汇川广告流
     */
    int RECOMMEND_AD_ALI = 0x0033;
    /**
     * 海友圈我喜欢的，顶部热门圈子和我的圈子
     */
    int HAICIRCLE_MYLIKE = 0x0031;
    /**
     * 视频列表的专题卡片（那里有个换一换按钮）
     */
    int SPEICAL_VIDEO = 0x0032;
}
