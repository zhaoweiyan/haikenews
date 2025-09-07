package com.lcworld.haiwainet.contant;

public class Constants {

    /**
     * contentType 内容类型   （CT001：图文，CT002：图集，CT003：视频，CT004：外链，CT005：专题，CT006：话题，CT007：新鲜事，CT008：小视频，CT009：活动，CT010：评论，CT011：事件，CT012：商品,CT013回复,CT014投票,CT015 圈子,CT017直播）
     */
    public static final String TYPE_ARTICLE = "CT001";
    public static final String TYPE_ALTAS = "CT002";
    public static final String TYPE_VIDEO = "CT003";
    public static final String TYPE_OUTLINK = "CT004";
    public static final String TYPE_SPECIAL = "CT005";
    public static final String TYPE_TOPIC = "CT006";
    public static final String TYPE_FREASH = "CT007";
    public static final String TYPE_SMALL_VIDEO = "CT008";
    public static final String TYPE_ACTIVITY = "CT009";
    public static final String TYPE_COMMENT = "CT010";
    public static final String TYPE_EVENT = "CT011";
    public static final String TYPE_GOODS = "CT012";
    public static final String TYPE_REPLY = "CT013";
    public static final String TYPE_VOTE = "CT013";
    public static final String TYPE_CIRCLE = "CT015";
    public static final String TYPE_PERSONALDETAILS = "CT016";
    public static final String TYPE_LIVE = "CT017";
    public static final String TYPE_AD = "CT018";
    /**
     * 内容搜索 基础数据结构类
     */
    public static final String BASESEARCH_BEAN = "base_search_bean";
    /**
     * ProductCode; 产品编码（PRD001：海客新闻，PRD002：海客视频，PRD003：海客主站）
     * SUT01  编辑平台  SUT02 客户端平台  SUT03 海客户平台
     */
    public static final String PRODUCTCODE = "PRD001";
    public static final String SOURCETYPE = "SUT02";
    /**
     * 审核状态
     * AUDIT-00审核中 AUDIT-01通过  AUDIT-02未通过  AUDIT-03草稿--小幺鸡字典那里找
     */
    public static final String AuditStatus_WAIT = "AUDIT-00";
    public static final String AuditStatus_PASS = "AUDIT-01";
    public static final String AuditStatus_NOPASS = "AUDIT-02";
    public static final String AuditStatus_EDIT = "AUDIT-03";
    /**
     * type 类型（注册：register，找回密码：retrieve_pwd，修改密码：modify_pwd--修改密码可登录已有账号  登录：login）
     */
    public static final String Verify_Register = "register";
    public static final String Verify_Find_Pwd = "retrieve_pwd";
    public static final String Verify_Modify_Pwd = "modify_pwd";
    public static final String Verify_Login = "login";
    /**
     * 登录类型
     */
    public static final String Login_Pwd = "login-001";
    public static final String Login_Wechat = "login-002";
    public static final String Login_QQ = "login-003";
    public static final String Login_WeiBo = "login-004";
    public static final String Login_IOS = "login-005";
    public static final String Login_Sms = "login-006";

    /**
     * 跳转首页还是视频模块还是详情还是列表
     */
    public static final String JUMP_ROOT_HOME = "rootHome";//首页
    public static final String JUMP_ROOT_VIDEO = "rootVideo";//视频

    public static final String JUMP_ROOT_FLASH = "rootFlash";//快讯
    public static final String JUMP_ROOT_DETAIL = "rootDetail";//详情
    public static final String JUMP_ROOT_LIST = "rootList";//列表详情
    public static final String JUMP_ROOT_FIND = "rootFind";//海客号
    public static final String JUMP_SOS = "sos";//紧急求助
    /**
     * 跳转首页还是视频模块还是详情还是列表
     */
    public static final String JUMP_ANQUANTIXING = "anquantixing";//安全提醒
    public static final String JUMP_TONGZHIGONGGAO = "tongzhigonggao";//通知公告
    public static final String JUMP_LINGSHIXINWEN = "lingshixinwen";//领事新闻
    /**
     * 跳转首页的各个fragment
     */
    public static final String JUMP_HOME_RECOMMEND = "recIndex";//首页推荐
    public static final String JUMP_VIDEO_RECOMMEND = "videoRec";//视频推荐
    public static final String JUMP_ACTIVITY = "activityIndex";//首页活动
    public static final String JUMP_MOOCS = "liuxueMuke";//留学慕课
    public static final String JUMP_LINGSHI = "lingshiIndex";//领事服务
    public static final String JUMP_REFRESH = "followIndex";//跳转关注列表
    public static final String JUMP_LIUXUE = "liuxueIndex";//跳转留学页面
    public static final String JUMP_LVYOU = "lvyouIndex";//跳转旅游页面
    public static final String JUMP_FORWORD = "forward";//侨70周年
    public static final String JUMP_NEWSPAPER = "newsPaper";//读报
    public static final String JUMP_H5 = "html5";//跳H5
    public static final String JUMP_SPICAL = "specialIndex";//专题详情
    public static final String JUMP_TOPIC = "topicIndex";//话题详情
    public static final String JUMP_CIRCLE_DETAIL = "circleIndex";//圈子详情
    public static final String JUMP_FIND_CIRCLE = "findCircleIndex";//发现圈子
    public static final String JUMP_SMALL_VIDEO = "tinyVideo";//小视频
    public static final String JUMP_LIVE_VIDEO = "webcast";//直播
    public static final String JUMP_HAI_CIRCLE = "friendsCircle";//海友圈
    /**
     * 活动--相关
     */
    public static final int ACTIVITY_REQUEST_CODE_FOR_ACT_TYPE = 10000;
    public static final int ACTIVITY_REQUEST_CODE_ACT_MSG = 10001;
    public static final int REQUEST_CODE_PLACE = 10002;

    public static final String PARAMS_ACT_TYPE_TAG = "params_act_type_tag";
    public static final String PARAMS_ACT_TYPE_MSG_NEED = "params_act_type_msg_need";
    public static final String PARAMS_ACT_TYPE_MSG_NEED_BUFFER = "params_act_type_msg_need_buffer";

    public static final String IMG = "img";
    public static final String P = "p";


    public static final String KEY_TYPE = "type";
    public static final String KEY_COLUMNID = "columnId";  //栏目id
    public static final String KEY_CHANNELCODE = "channelCode";  //栏目id
    public static final String KEY_TIXING_URL = "tixingUrl";  //栏目id
    public static final String KEY_COLUMNNAME = "columnName";  //栏目id
    public static final String KEY_SECRET = "asdd21314454";

    public static final int PAGE_SIZE = 10;

    public static final String COLUMN = "column";
    public static final String WECHAT_APP_ID = "wx6650fbf3d82f9082";


    public static boolean isfullscreen = false;

    /**
     * 语言选择
     */
    public static final String MODE_LANGUAGE_EN = "language_en";  //英文语言
    public static final String MODE_LANGUAGE_CH = "language_ch";    //中文简体语言
    public static final String MODE_LANGUAGE_TW = "language_tw";    //中文繁体语言

    /**
     * 夜間模式
     */
    public static final String MODE_NIGHT = "night";
    public static final String MODE_DAY = "day";

    /**
     * wifi下图片显示
     */
    public static final String MODE_WIFI_ON = "wifi_on";  //开启
    public static final String MODE_WIFI_OFF = "wifi_off"; //关闭

    /**
     * 根据类型放置默认图片
     */
    public static final String DEFAULT_VISION = "default_vison";  //默认视觉图
    public static final String DEFAULT_SMALL = "default_small"; //默认小视频图
    public static final String DEFAULT_SPIACL = "default_spical"; //默认专题图


    /**
     * 新闻推送
     */
    public static final String MODE_PUSH_ON = "push_on";  //开启
    public static final String MODE_PUSH_OFF = "push_off"; //关闭
    public static final int KEYBOAR_DHIDE = 3;
    /**
     * sharesdk 分享取消
     */
    public static final int MSG_SHARE_CANCLE = 113;

    /**
     * sharesdk 分享失败
     */
    public static final int MSG_SHARE_ERROR = 114;
    /**
     * qq登录成功
     */
    public static final int MSG_QQ_LOGIN_SUCCESS = 115;
    public static final int MSG_QQ_LOGIN_FAIL = 116;
    /**
     * sina登录成功
     */
    public static final int MSG_SINA_LOGIN_SUCCESS = 117;
    public static final int MSG_SINA_LOGIN_FAIL = 118;
    /**
     * weixin登录成功
     */
    public static final int MSG_WEIXIN_LOGIN_SUCCESS = 119;
    public static final int MSG_WEIXIN_LOGIN_FAIL = 120;
    public static final int MSG_FRAGMENTDOWNLOAD_CLICK = 1025;
    public static final int MSG_FRAGMENT_CLICK_FATHER = 1026;
    public static final int MSG_FRAGMENTDOWNLOAD_CLICK_FAIL = 1027;

    /**
     * 字体大小
     */
    public static final String MODE_FONT_SMALL = "size_small";
    public static final String MODE_FONT_MIDDLE = "size_middle";
    public static final String MODE_FONT_LARGE = "size_large";
    public static final String MODE_FONT_LARGEST = "size_largest";

    /**
     * 区分图片类型
     */
    public static final String PHOTO_TYPE = "file";
    /**
     * 第三方登录服务端需要的字符串
     **/
    public static final String LOGIN_LOCAL = "local";
    public static final String LOGIN_QQ = "QQ";
    public static final String LOGIN_SINA = "SinaWeibo";
    public static final String LOGIN_DSINA = "weibo";
    public static final String LOGIN_WECHAT = "weichat";
    public static final String LOGIN_DWECHAT = "Wechat";
    public static boolean NO_CLIENT = false;
    /**
     * weather is login by third party
     */
    public static boolean isThirdPatyLogin = false;



    public static final String COUNTRY = "country";
    public static final String PROVINCE = "province";
    public static final String CITY = "city";


    public static int PAPER_WIDTH = 0;
    public static int PAPER_HEIGHT = 0;


    /**
     * 评论类型
     */
    public static final String COMMENT_TYPE_NORMAL = "normal";
    public static final String COMMENT_TYPE_FLASH = "human-flash";

    /**
     * 分享的默认图片地址
     */
//    public static final String WX_SHARE_URL = "https://mk.haiwainet.cn/image/2024/3/6/c6a97e34-9378-4f55-abed-1e8e481eb777.png?id=86663366-dc7a-4746-8adb-c5431ece3fc3";//测试环境
    public static final String WX_SHARE_URL = "http://mpic.haiwainet.cn/appattachment/haike_300.jpg";//正式环境
}
