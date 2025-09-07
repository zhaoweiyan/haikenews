package com.lcworld.haiwainet.framework.network.retrofit;

/**
 * Created by hh on 2017/5/12.
 */

public interface ApiConfig {
    String HK_APPID = "HKBBXWSSK";

    /************************************** 用户模块*************************************/

    public static String getVerificationCode = "authentication/sms/every/captcha";   //获取验证码---张威
    public static String TEST_CODE = "media/permission/verify/every/sms";   //验证验证码---张威
    public static String CHANGE_PHONE = "media/ugc/online/change/phone";   //变更手机号---张威

    String login_haiwai = "authentication/login";   //手机号登录
    String BIND_LOGIN = "authentication/every/grant";   //第三方绑定手机号
    String resetpassword = "media/ugc/retrieve/every/pwd";   //找回密码。重置密码（张威有重置密码的接口，但是需求上重置密码不需要旧密码，就用了找回密码的接口）
    String BIND_SUBMIT_APPEAL = "media/every/accountAppeal";   //账号申诉--中原
    String URL_MY_COLLECTION = "self/selfCollection/pageQuery";  //我的收藏---中原
    String URL_DELETE_COLLECTION = "self/selfCollection/{contentCodes}";//批量删除收藏--中原
    String URL_MY_MSG = "ucenter/message/list.do";  //我的消息
    String URL_OSS = "material/region/every/list";  //我的oss列表--润远
    String USER_INFO = "media/ugc/{id}";   //获取用户信息----张威
    public static String URL_AMEND = "media/ugc/{id}";//修改用户详情---张威
    String RESISTER = "media/ugc/register";   //注册---张威--海客新闻这个接口不再使用，海客视频依然再用，需要密码加密20221027
    String WITHDRAW_ACCOUNT = "media/ugc/cancel";   //注销---张威
    String URL_PGC_LOGIN = "authentication/change/account";   //pgc登录---张威
    String URL_REFRESH_TOKEN = "authentication/token/refresh";   //刷新token-----张威
    String URL_AUTHORIZATION_BINDING = "media/authorization/binding";   //账号与安全第三方绑定-----张威
    String URL_AUTHORIZATION_LIST = "media/authorization/list";   //账号与安全第三方绑定列表-----张威
    String URL_PGCLIST = "media/ugc/pgcs";   //获取pgc列表---张威
    String EnsureRequest = "media/member/add";   //运营要请---张威
    public static String URL_AUTHORIZATION_RELIEVE = "media/authorization/relieve";//解绑三方

    /************************************** 首页*************************************/
    String URL_THEMECOLOR = "self/theme/every/{productCode}";//主题色更改
    String URL_COUNTRY = "dictionary/dicCountrys/every/list";//国家列表---中原
    String URL_HOT_COUNTRY = "dictionary/dicCountrys/every/hot";//热门国家列表---中原
    String URL_ABORD_COUNTRY = "dictionary/circle/dicCountrys/every/list";//留学国家列表---中原
    String URL_SCHOOL = "sns/circles/school/every/{code}";//学校列表---坤雨

    public static String URL_PROVINCE = "dictionary/dicCountryDistricts/provinces/list/every/{country}";//省份列表--中原
    public static String URL_PROVINCE_UNCN = "hk-service-dictionary/dicCountryDistricts/provinces/list/{country}";//国外城市列表
    public static String URL_CITY = "dictionary/dicCountryDistricts/city/list/every/{code}";//城市列表

    public static String URL_COLUMN = "column/channels/subscribes/every/list";//频道订阅---润远
    public static String URL_COLUMN_VIDEO = "column/info/list/every/normal";//视频栏目订阅---润远

    public static String URL_RECOMMEND_VIDEO_TOP = "search/recommend/every/recommendCard";//视频列表顶部的圈子

    /************************************** 搜索*************************************/
    String URL_SEARCH_HOTWORD = "search/hotWordList/every/{productCode}";  //热词搜索--付轩
    String URL_SEARCH_MEDIA = "search/every/mediaSearch";  //媒体号搜索--付轩
    String URL_QUERY_ALL = "search/every/contentSearch";  //内容搜索--付轩
    String URL_QUERY_IMAGETEXT = "search/every/contentDetail";  //图文详情--吕杰
    String URL_QUERY_HOT_CIRCLE = "search/every/hotCircleRecommendSearch";  //最热圈子--付轩
    String URL_RELATE_VIDEO = "search/every/videoSearch";  //关联视频--吕杰
    /*************************************直播******************************************/
    String URL_QUERY_LIVE = "search/every/liveSearch";  //直播列表/详情--吕杰
    String URL_SEND_LIVE_MESSAGE = "webcast/barrage/every/send";  //直播发送评论
    String URL_PUSH_NOTIFICATION_MESSAGE = "message/pushs/every/message";  //通知消息
    String URL_CLICK_NOTIFICATION_MESSAGE = "message/pushs/every/click";  //点击通知消息

    String URL_LIVE_HISTORY_MESSAGE = "webcast/barrage/every/history";  //历史消息
    String API_MESSAGE_SUBRECORDS = "message/subrecords";  //预约直播
    String API_FLASH_LIST = "webcast/flash/comment/page";  //闪屏列表
    String API_NEWS_FLASH_LIST = "search/comment/every/flashComment";  //详情页闪屏列表-吕杰
    /************************************** 视频模块*************************************/
    String URL_DELETE_MY_VIDEO_PUBLISH = "content/publish/info/{code}";//删除我的视频--已发布的----张威
    String URL_DELETE_MY_VIDEO_EDIT = "content/edit/info/{code}";//删除我的视频--未发布的---张威
    /****************************************行为接口************************************/
    String URL_BEHAVIOR = "hk-service-message/messages";//评论、点赞、关注接口
    String URL_UP = "sns/likes/every/anyone";//点赞接口，为了游客点赞--中原，20231129，宇鹏沟通，之前的弃用了，，统一用这个、支持游客点赞，反复点赞
    String URL_SEND_COMMENT = "comment/comments";//发表评论接口--坤雨
    String URL_SEND_FLASH_COMMENT = "comment/comments/every/flashComment";//发布闪评接口--中原
    String URL_SEND_ATTENTION = "sns/snsFollow";//去关注接口--中原
    public static String URL_ATTENTION = "sns/snsFollow/page";//关注列表--中原

    public static String URL_FANS = "sns/fans/page";//粉丝列表
    String URL_SEARCH_COMMENTSEARCH = "search/every/commentSearch";//评论列表--吕杰
    String URL_NEWS_COLLECTION = "self/every/selfCollection";  //收藏或取消收藏--中原
    public static String URL_REPORT = "security/reports";//举报---坤雨


    /************************************** 话题模块*************************************/
    public static String URL_SEARCH_HUATI = "sns/topics/pageForApp";//话题搜索----中原
    public static String URL_CREATE_HUATI = "sns/topics"; //话题创建--中原
    public static String URL_HUATI_DETAIL = "sns/topics/every/{topicId}"; //话题详情--中原
    /************************************** 我的模块*************************************/
    String MY_SMALL_VIDEO = "query/query/article";//我的小视频--刘昊
    public static String URL_COUPLE_BACK = "self/feedback";//意见反馈--中原
    public static String URL_GET_QUESTION = "dictionary/dictionarys/page";//意见反馈的分类--中原
    public static String AbrodStudyStatus = "dictionary/dictionaryIndexs/page?havaChild=1";//字典索引（留学阶段）--中原
    public static String URL_APKUPDATE = "self/productVersion/every/verifyLastVersion";//app升级--中原
    /************************************** 上传模块*************************************/
    public static String URL_IMAGE = "material/materials";//上传图片--润远
    /************************************** 活动模块*************************************/
    public static String URL_MY_PUBLISH_ACT = "activity/contents/release";//我发布的活动列表--坤雨
    public static String URL_MY_JOIN_ACT = "activity/contents/join";//我参与的活动列表---坤雨
    public static String URL_TREE_TYPE = "activity/types";//树型活动分类---坤雨
    public static String URL_POST_ACT = "activity/contents";//发布活动---坤雨

    public static String URL_DELETE_PUBLISH_ACT = "activity/contents/batch";//批量删除我发布的活动----坤雨
    public static String URL_DELETE_JOIN_ACT = "activity/registers/batch";//批量删除我参与的活动---坤雨
    public static String URL_CANCEL_ACT = "activity/registers";//取消活动报名---坤雨
    //以下：咨询倪工说等等，
    public static String URL_REFISTER_ACT = "/hk-service-activity/activity/register";//活动报名

    public static String URL_ACT_DATA = "hk-service-activity/activity/register/data";//获取活动数据
    public static String URL_ACT_JOINER = "hk-service-activity/activity/register/register";//获取活动参与者列表
    public static String URL_SEND_MSG = "hk-service-activity/activity/register/group";//群发通知
    public static String URL_ACT_CHAT = "hk-service-message/qaInfo/appPage";//获取活动咨询列表
    public static String URL_ACT_ASK_QUESTION = "hk-service-message/qaInfo";//活动提问问题
    public static String URL_ACT_COMMENT = "comment/v1/HKBBXWSSK/list";//获取活动评论列表
    public static String URL_ACT_COMMENT_SEND = "behavior/v3/HKBBXWSSK/comment";//发布活动评论
    public static String URL_ACT_COMMENT_UP = "behavior/v1/HKBBXWSSK/upcomment";//点赞活动评论
    public static String URL_ACT_COMMENT_DELETE = "comment/v1/HKBBXWSSK/del";//删除活动评论
    /************************************** 圈子模块*************************************/
    public static String URL_MY_CIRCLE = "search/circle/likeCircle";//我的圈子---吕杰，之前的我的圈子废掉了20210428

    public static String URL_HOT_CIRCLE = "search/circle/every/hotCircle";//热门圈子，用的海客视频的
    public static String URL_CIRCLE = "sns/circles/every/page";//发现圈子---坤雨
    public static String URL_CIRCLE_RELATE = "search/circle/every/contentList";//圈子关联的内容
    public static String URL_CIRCLE_LIKE = "search/circle/every/contentLikeList";//我喜欢的圈子关联的内容

    public static String URL_COMMEND_VIDEO = "search/recommend/every/video";//视频推荐---吕杰
    public static String URL_LIST_VIDEO = "search/recommend/every/videoRecommend";//视频详情列表---吕杰
    public static String URL_COMMEND_CIRCLE = "search/circle/every/recommendCircle";//圈子推荐---吕杰
    public static String API_ALL_CIRCLE = "search/circle/every/allCircle";  //全部圈子   ---吕杰
    public static String URL_ALL_CIRCLE_NEWS = "search/circle/every/allImgCircle";  //全部圈子关联内容列表   ---吕杰

    public static String URL_COMMEND_HOME = "search/recommend/every/recommendSearch";//首页推荐-吕杰
    public static String URL_COMMEND_TOP = "search/recommend/every/showTop";//首页置顶-吕杰

    public static String URL_JOIN_CIRCLE = "sns/circles/every/media";//打卡圈子

    public static String URL_CIRCLE_DETAIL = "sns/circles/every/{circleId}";//圈子详情

    /************************************** 新鲜事*************************************/

    public static String PUBLISH = "sns/contents";   //发表新鲜事--坤雨
    String URL_DELETE_UGC = "sns/contents/{id}";//删除我的新鲜事--坤雨


    public static String URL_MORE_REPORET = "hk-service-sns/sns/freshnews/news";
    public static String URL_CONCERN_TOPICS = "sns/topic/loadConcernTopics.do?";//关注(新鲜事列表)
    public static String URL_TOPIC_DETAILS = "sns/topic/detail.do?";//我的动态详情

    public static String URL_TOPICS = "sns/freshnews/user";//动态,我的或他人的
    public static String DELETE_TOPIC2 = "sns/post/deletePost.do?";//删除跟帖
    public static String NEAR_TOPICS = "sns/topic/nearTopics.do?";//附近的新鲜事
    // create by lugq
    public static String NEAR_TOPICS_NEW = "hk-service-file/es/sns/queryFreshnews";//附近的新鲜事
    public static String USER_TOPIC_DETAILS = "sns/topic/userTopicDetail.do";//个人详情
    public static String USER_DELETE_POST = "sns/post/deletePost.do?";//删除跟帖

    /************************************** 新闻*************************************/

    public static String URL_TAG = "sns/tagLib?";
    public static String URL_SAVE_COLUMN = "column/channels/subscribes/every/save";
    public static String URL_QUERTY_TOP_NEWS = "cms/content/queryTopNew.do?";  //置顶新闻
    public static String URL_NEWS_DETAIL = "hk-service-news/news/publish/{newsCode}";  //新闻详情
    public static String URL_TITLE_SEMINAR_COLUMN = "cms/special/querySpecialNewIndex.do?";  //首页专题列表
    public static String URL_SEMINAR_COLUMN = "cms/special/querySpecials.do?";  //首页专题列表
    public static String URL_TITLE_SEMINAR_COLUMN_SINGLE = "cms/special/queryNewsBySpecialContentId.do?";  //单个专题列表
    public static String URL_SAVE_TOPIC = "cms/content/saveNewTopic.do?";  //发布爆料
    public static String URL_NEWPOSTONREVIEWLIST = "cms/content/newPostDetail.do?";  //新闻评论的详情接口
    public static String URL_NEWS_TOPIC_DETAILS = "cms/content/newTopicDetail.do?";  //新闻爆料详情接口
    public static String URL_NEWSUNINTEREST = "security/uninterested";  //新闻不感兴趣(新增)


    public static String URL_MY_HISTORY = "search/viewHistroySearch";  //我的历史-----付轩
    public static String URL_DELETE_MY_HISTORY = "search/deleteViewHistroy";  //删除我的历史---付轩


    public static String URL_DELETE_HISTORY = "hk-service-file/search/keyWord/{id}";  //删除搜索历史记录
    public static String URL_CATEGORY_DETAIL = "hk-service-special/6.0.0/special/client/every/detail";  //专题详情
    public static String URL_SPEICAL_VIDEO = "search/recommend/every/special";  //视频列表专题卡片
    public static String URL_CATEGORY_NNEWS = "hk-service-special/6.0.0/special/android/every/more";  //专题更多


    public static String URL_ATLAS_DETAILS = "hk-service-news/news/publish/{newsCode}";  //图集详情

    public static String URL_COUNTRY_CODE = "material/location/every/phonecode";//中国+86

    public static String URL_PROTOCOL = "self/product/protocol/every/detailUrl";//用户协议和隐私政策

    public static String URL_GET_URLS_BY_IDS = "file/img/getUrlsByIds.do ";//获取图片地址
    public static String URL_HOT_NEWS_SELECT = "cms/content/loadHotSpotsMore.do";//热点新闻精选


    public static String URL_SEARCH_UNCN_POI = "api/hk-service-activity/activity/country/hint";//国外查询


    public static String URL_HUATI_FRESH = "hk-service-sns/sns/freshnews/topic"; //根据话题查新鲜事
    public static String URL_HUATI_FRESH2 = "hk-service-file/es/sns/queryFreshnewsByTopic"; //根据话题和位置查新鲜事
    public static String URL_NEARBY_TOPIC = "hk-service-file/search/comprehensive";


    public static String URL_NEARBY_SERVICE = "hk-service-file/es/news/queryNews";

    public static String URL_NEARBY_ACT = "hk-service-file/es/activity/queryActivity";

    public static String URL_PLACE = "hk-service-activity/activity/country/address";//根据做标记计算位置

    //    public static String  URL_NEARBY_TWO_MEETINGS = "hk-service-news/columns/special/resource";//地图两会列表
    public static String URL_NEARBY_TWO_MEETINGS = "recommend/subject_query";//地图两会列表
    public static String URL_ABROAD = "hk-service-news/channels/mixed/{columnId}";//地图两会列表
    /************************************** 读报模块——国内版*************************************/

    public static String URL_PREPAPER = "prod/common/api/papers/prepaper.php?";  //版面和往期接口
    public static String URL_GETLIST = "prod/common/api/papers/paperlist.php?";   //人民日报电子报-版面接口或者目录接口
    public static String URL_GET_DETAILS = "prod/common/api/papers/paperdetail.php?";   //人民日报电子报详情接口

    //210826   吕杰最新读报接口
    public static String URL_NEWS_PAPER_COVER = "behavior/hwb/every/paperlisttwo";   //读报封面
    public static String URL_NEWS_PAPER_DATE = "behavior/hwb/every/prepaper";   //读报日期
    public static String URL_NEWS_PAPER = "behavior/hwb/every/paperlist";   //读报版面

    /************************************** 读报模块——海外版*************************************/

    public static String URL_HW_GETNEWS = "prod/common/api/papers/paperlist.php?";   //人民日报海外版电子报-版面接口或者目录接口
    public static String URL_GET_HW_DETAILS = "prod/common/api/papers/paperdetail.php?";   //人民日报海外版详情接口


    /************************************** 我的模块--*************************************/

    public static String URL_USER_DETAILS = "ucenter/userDetail.do?";//用户详情
    public static String URL_RECOMMEND_COUNTRY = "app/local/countryList.do";


    public static String URL_MY_TRACKS = "hk-service-self/userSign/aMonth";//我的足迹
    public static String URL_SAVE_SIGN = "hk-service-self/userSign";//签到
    public static String URL_LIST_CHECK = "ucenter/sign/listCheck.do";//签到列表
    public static String URL_UPLOADAVATAR = "ucenter/updateAvatar.do/{memberid}";//上传头像
    public static String URL_UNBINDTHIRDPAT = "ucenter/member/auth/unbundThirdPart.do";//解绑三方

    String URL_MY_MESSAGE_COINT = "message/contents/count/total";//我的消息---王润远


    public static String URL_MESSAGE_DETAIL = "hk-service-message/messages/page";//消息列表

    public static String URL_MESSAGE_DELETE = "hk-service-message/messages/array/{ids}";

    /************************************其他用户--*************************************/


    public static String URL_MEMBERTOPICS = "sns/topic/memberTopics.do";//其他用户动态


    /************************************阿里云视频上传--*************************************/
    public static String API_IMAGE_AUTHINFO = "material/certificate/image";
    public static String API_VIDEO_AUTHINFO = "material/certificate/video";
    String URL_VIDEO_UPLOAD = "content/edit/info/add";//内容发布---小幺鸡上是坤雨，实际是张威

    /************************************事件--*************************************/
    public static String URL_EVENT_CONTENT = "app/event/eventAggregateMap.do";//地图事件聚合
    public static String URL_TRAJECTORY_CONTENT = "app/event/trackTracing.do";//地图事件聚合
    public static String URL_EVENT_FOLLOW = "app/event/eventCollect";//事件关注

    // create by lugq
    public static String URL_AGGREGATEMAP = "app/nearby/aggregateMap.do";
    public static String URL_NEARBY_PEOPLE = "app/nearby/persons.do";
    public static String URL_NEWS_NearBy = "app/nearby/nearByNews";
    String URL_HAIKEHAO_ATTENTION_CONTENT = "hk-service-message/pushs/page";
    String URL_HAIKE_RECOMMEND = "recommend/Resys";
    String URL_SWEEP_CODE_AUTHORIZATION = "authentication/every/scan";


    String URL_RECOMMEND_AD = "search/recommend/every/advert";//推荐流广告---吕杰
    String URL_RECOMMEND = "column/adverts/positions/every/materials";//推荐位---润远
    String URL_CHILD_CHANNEL = "column/info/list/every/tree";//子频道---润远
    String URL_DISCOVER_CHANNEL = "column/info/list/every/normal";//发现频道
    String URL_SECURITY_REMINDER = "search/every/contentSearch";//发现频道

    String URL_FIRST_TIME_LIST = "message/pushs/every/page";//润远--快讯
    String URL_MEDIA_MEMBER = "media/member/admin";  //管理员变更--张威

    String URL_FIRST_TIME_RECOMMENDED_FIGURE = "column/adverts/positions/every/list";
    String URL_COMMENT_REPLIES = "comment/replies";
    String URL_HAIKE_DETAILS = "hk-service-news/media/{id}/index";


    String shield_item = "security/uninterested/item/every/page";//获取屏蔽内容


    String URL_MY_VIDEO = "content/v1/" + HK_APPID + "/video/find/me";
    String URL_UPDATE_USER = "media/v1/" + HK_APPID + "/media/info/update";
    //之前用的这个，现在用下边这个，为了已关注未关注
    String URL_ALL_MEDIA = "media/v1/" + HK_APPID + "/media/query/list";//随机数量的媒体号

    String URL_RANDOM_MEDIA = "media/v1/" + HK_APPID + "/media/random";//所有的的媒体号
    public static String URL_GET_NEWS_POST = "comment/v1/" + HK_APPID + "/list";
    public static String verifyphonenumberisexist = "auth/v1/" + HK_APPID + "/check";   //验证手机号是否已注册


    public static String URL_POST_LIST = "comment/v1/" + HK_APPID + "/list_childs";//子评论


    public static String URL_BUBEN_IMAGE = "upload/v1/" + HK_APPID + "/local/stream/image/single";//上传图片
    String URL_BUBEN_SMALL_VIDEO = "content/v1/" + HK_APPID + "/video/find";//我的小视频列表
    String URL_BUBEN_SMALL_VIDEO_MAIN = "content/v1/video/find";//小视频列表
    String URL_BUBEN_SMALL_VIDEO_DETAIL = "view/v3/" + HK_APPID + "/article/{mid}";//小视频详情
    String URL_DELETE_COMMENT = "comment/comments/{id}";//删除评论---坤雨
    String URL_ADVERTOUT = "search/recommend/every/advertOut";//是否显示汇川广告


    public static String URL_MESSAGE_READE = "hk-service-message/message/read";//粉丝页调用去清理消息
    public static String URL_DYNAMIC_DETAILS = "hk-service-sns/sns/freshnews/detail";//消息跳动态详情
    public static String URL_VISION_COUNT = "hk-service-file/index/addOne";//增加视觉播放次数

    /**
     * ----------我的消息------------
     **/
    String MESSAGE_CONTENTS_COUNT = "message/contents/count/type";//查询未读内容消息数量-----王润远
    String MESSAGE_CONTENTS_PAGE = "message/contents/page";//查询内容服务消息-----王润远
    String MESSAGE_CONTENTS_READ = "message/contents/read";//设置为已读消息-----王润远
    String MESSAGE_CONTENTS_DELETE = "message/contents/delete";//删除内容消息-----王润远
    String MESSAGE_CONTENTS_CLEAR = "message/contents/clear";//删除全部内容消息-----王润远
    String PRODUCT_PROTOCOL = "self/product/protocol/every/{productCode}";//用户协议-----齐中原

    String RECOMMEND_ATLAS_ = "search/recommend/every/relatedRecommend";//推荐视频/图集------二郎  20230823改成吕杰的接口

    /**
     * 广告的获取，是单独的接口
     * baseUrl是 http://advert-test.haiwainet.com.cn/
     *
     * 更换成haike的域名
     */
    String AD_NET = "search/advert/every/advertDetail";
    String URL_REPORT_AD = "search/advert/reportAdd";//广告系统的举报---吕杰
    String URL_UNINTEREST_AD = "search//advert/noInterested";//广告系统的不感兴趣---吕杰
    /**
     * 广告的统计--点击
     * baseUrl是 http://statistics-test.haiwainet.com.cn
     */
    String AD_STATISTICS_CLICK = "/api/ad/click";
    /**
     * 阅读
     */
    String AD_STATISTICS_READ = "/api/ad/read";
    /**
     * 播放
     */
    String AD_STATISTICS_PLAY = "/api/ad/play";
    /**
     * 播放
     */
    String AD_STATISTICS_VALID_READ = "/api/ad/valid/play";

}
