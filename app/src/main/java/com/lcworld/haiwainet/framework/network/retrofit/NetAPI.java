package com.lcworld.haiwainet.framework.network.retrofit;

import com.lcworld.haiwainet.ali.AdvertOutBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.attention.bean.AttentionDeatilsResponse;
import com.lcworld.haiwainet.ui.attention.bean.AttentionResponse;
import com.lcworld.haiwainet.ui.attention.bean.DynamicdetailsResponse;
import com.lcworld.haiwainet.ui.attention.bean.MemberTopicsResponse;
import com.lcworld.haiwainet.ui.attention.bean.PersonageResponse;
import com.lcworld.haiwainet.ui.attention.response.NewsPostChildResponse;
import com.lcworld.haiwainet.ui.circle.bean.AttentionCircleBean;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.AbordListResponse;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.AdVertIdBean;
import com.lcworld.haiwainet.ui.home.bean.AppointmentBean;
import com.lcworld.haiwainet.ui.home.bean.AtlasBean;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelResponse;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ContentListResponse;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeFigureBean;
import com.lcworld.haiwainet.ui.home.bean.FlashBean;
import com.lcworld.haiwainet.ui.home.bean.LiveMessageBean;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.home.bean.OtherNewsResponse;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.bean.ScanLoginBean;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.home.bean.SmallVideoDetailResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDriectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutResponse;
import com.lcworld.haiwainet.ui.home.response.CommtentDatailsResponse;
import com.lcworld.haiwainet.ui.home.response.HotSelectedResponse;
import com.lcworld.haiwainet.ui.home.response.NewChannelResponse;
import com.lcworld.haiwainet.ui.home.response.NewsDetailsResponse;
import com.lcworld.haiwainet.ui.home.response.NewsPostResponse;
import com.lcworld.haiwainet.ui.home.response.NewsResponse;
import com.lcworld.haiwainet.ui.home.response.NewsTagResponse;
import com.lcworld.haiwainet.ui.home.response.SearchHaikeHaoResponse;
import com.lcworld.haiwainet.ui.home.response.SearchHotKeyResponse;
import com.lcworld.haiwainet.ui.home.response.SearchNewsResponse;
import com.lcworld.haiwainet.ui.home.response.SemiColumnBeanResponse;
import com.lcworld.haiwainet.ui.home.response.SpecialDetailResponse;
import com.lcworld.haiwainet.ui.home.response.TitlSeminarResponse;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.PhoneNumberExistResponse;
import com.lcworld.haiwainet.ui.login.bean.ProtocolBean;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.bean.VerificationCodeResponse;
import com.lcworld.haiwainet.ui.main.bean.AppUpdateResponse;
import com.lcworld.haiwainet.ui.main.bean.AuthInfoResponse;
import com.lcworld.haiwainet.ui.main.bean.FilesResponse;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.main.bean.HuatiFreshResponse;
import com.lcworld.haiwainet.ui.main.bean.OSSResponse;
import com.lcworld.haiwainet.ui.main.bean.ProtocolBeanAbstract;
import com.lcworld.haiwainet.ui.main.bean.PublishResponseBean;
import com.lcworld.haiwainet.ui.main.bean.PutImagesResponse;
import com.lcworld.haiwainet.ui.main.bean.SearchHuatiResponse;
import com.lcworld.haiwainet.ui.main.bean.ShieldItemDataResponse;
import com.lcworld.haiwainet.ui.main.bean.ThemeColor;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;
import com.lcworld.haiwainet.ui.mine.bean.AbroadStudyResponse;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;
import com.lcworld.haiwainet.ui.mine.bean.CoupleBackResponse;
import com.lcworld.haiwainet.ui.mine.bean.MessageAllCountBean;
import com.lcworld.haiwainet.ui.mine.bean.MessageDetailResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyConcernsResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyMsgResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyPersonalResponse;
import com.lcworld.haiwainet.ui.mine.bean.MyTracksResponse;
import com.lcworld.haiwainet.ui.mine.bean.ProvincesBean;
import com.lcworld.haiwainet.ui.mine.bean.QuestionClassResponse;
import com.lcworld.haiwainet.ui.mine.bean.SchoolBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingListBean;
import com.lcworld.haiwainet.ui.mine.bean.UserDetailsResponse;
import com.lcworld.haiwainet.ui.nearby.bean.EventContent;
import com.lcworld.haiwainet.ui.nearby.bean.IndexMapResponse;
import com.lcworld.haiwainet.ui.nearby.bean.PersonResponse;
import com.lcworld.haiwainet.ui.nearby.bean.PlaceResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsResponseNew;
import com.lcworld.haiwainet.ui.nearby.bean.TrajectoryContent;
import com.lcworld.haiwainet.ui.video.bean.ColumnBean;
import com.lcworld.haiwainet.ui.video.bean.TopCircleCardBean;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;
import java.util.Map;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import retrofit2.http.Streaming;
import retrofit2.http.Url;
import rx.Observable;

/**
 * Created by hh on 2017/5/12.
 */

public interface NetAPI {
    /**
     * 国家列表
     */
    @GET(ApiConfig.URL_COUNTRY)
    Observable<AddressResponse> getCountry();

    /**
     * 热门国家列表
     */
    @GET(ApiConfig.URL_HOT_COUNTRY)
    Observable<AddressResponse> getHotCountry();

    /**
     * 留学国家列表
     */
    @GET(ApiConfig.URL_ABORD_COUNTRY)
    Observable<AddressResponse> getAbroadCountry();

    /**
     * 学校列表
     */
    @GET(ApiConfig.URL_SCHOOL)
    Observable<BaseDataResponse<List<SchoolBean>>> getSchool(@Path("code") String code);

    @FormUrlEncoded
    @POST(ApiConfig.URL_RECOMMEND_COUNTRY)
    Observable<AddressResponse> getRecommendCountry(@FieldMap Map<String, Object> map);

    /**
     * 省份列表
     */
    @GET(ApiConfig.URL_PROVINCE)
    Observable<AddressResponse> getProvinceUnCN(@Path("country") String countryName);

    /**
     * 省份列表
     */
    @GET(ApiConfig.URL_PROVINCE)
    Observable<BaseDataResponse<List<ProvincesBean>>> getProvince(@Path("country") String countryCode);

    /**
     * 城市列表
     */
    @GET(ApiConfig.URL_CITY)
    Observable<BaseDataResponse<List<ProvincesBean>>> getCity(@Path("code") String provinceId);

    /**
     * 意见反馈
     */
    @POST(ApiConfig.URL_COUPLE_BACK)
    Observable<CoupleBackResponse> getCoupleBack(@Body Map<String, Object> map);

    /**
     * 中国+86
     */
    @POST(ApiConfig.URL_COUNTRY_CODE)
    Observable<BaseDataResponse<CountryCodeBean>> getCountryCode(@Body Map<String, Object> map);

    @POST(ApiConfig.URL_PROTOCOL)
    Observable<BaseDataResponse<ProtocolBean>> getProtocol(@Body Map<String, Object> map);

    /**
     * 签到
     */
    @POST(ApiConfig.URL_SAVE_SIGN)
    Observable<BaseResponse> saveSign(@Body Map<String, Object> map);

    /**
     * 签到列表
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_LIST_CHECK)
    Observable<MyTracksResponse> listCheck(@FieldMap Map<String, Object> map);

    /**
     * 发表新鲜事
     */
    @POST(ApiConfig.PUBLISH)
    Observable<BaseDataResponse<PublishResponseBean>> publish(@Body RequestBody body);

    /**
     * 发表爆料
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_SAVE_TOPIC)
    Observable<BaseResponse> saveNewTopic(@FieldMap Map<String, Object> map);


    /**
     * 动态
     */
    @POST(ApiConfig.URL_TOPICS)
    Observable<TopicsResponseNew> dynamic(@Body Map<String, Object> map);

    /**
     * 其他用户动态
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_MEMBERTOPICS)
    Observable<MemberTopicsResponse> memberTopics(@FieldMap Map<String, Object> map);

    /**
     * 关注(新鲜事列表)
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_CONCERN_TOPICS)
    Observable<AttentionResponse> concernTopics(@FieldMap Map<String, Object> map);

    /**
     * 我的动态详情(新鲜事详情)
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_TOPIC_DETAILS)
    Observable<AttentionDeatilsResponse> detail(@FieldMap Map<String, Object> map);

    /**
     * 获取oss
     */
    @GET(ApiConfig.URL_OSS)
    Observable<BaseDataResponse<OSSResponse>> getOssList();

    /**
     * 新闻爆料详情接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_NEWS_TOPIC_DETAILS)
    Observable<AttentionDeatilsResponse> newTopicDetail(@FieldMap Map<String, Object> map);

//    /**
//     * 首页栏目
//     */
//    @FormUrlEncoded
//    @POST(ApiConfig.URL_QUERY)
//    Observable<ColumnResponse> query(@FieldMap Map<String, Object> map);

    /**
     * 首页栏目列表
     */
    @POST(ApiConfig.URL_COLUMN)
    Observable<NewChannelResponse> column(@Body RequestBody body);

    /**
     * 视频栏目列表
     */
    @POST(ApiConfig.URL_COLUMN_VIDEO)
    Observable<BaseDataResponse<List<ColumnBean>>> columnVideo(@Body RequestBody body);

    /**
     * 视频栏目列表
     */
    @POST(ApiConfig.URL_RECOMMEND_VIDEO_TOP)
    Observable<BaseDataResponse<TopCircleCardBean>> getRecommendVideoTop(@Body RequestBody body);

    /**
     * 栏目标签
     */
    @GET(ApiConfig.URL_TAG)
    Observable<NewsTagResponse> tag(@QueryMap Map<String, Object> map);

    @POST(ApiConfig.URL_SAVE_COLUMN)
    Observable<BaseResponse> saveColumn(@Body RequestBody body);

//    /**
//     * 栏目修改
//     */
//    @FormUrlEncoded
//    @POST(ApiConfig.URL_UPDATE_COLUMN)
//    Observable<ChannelResponse> updateUserColumns(@FieldMap Map<String, Object> map);
//
//    /**
//     * 删除栏目
//     */
//    @FormUrlEncoded
//    @POST(ApiConfig.URL_DEL_COLUMN)
//    Observable<ChannelResponse> deleteUserColumn(@FieldMap Map<String, Object> map);
//
//    /**
//     * 添加栏目
//     */
//    @FormUrlEncoded
//    @POST(ApiConfig.URL_SAVE_COLUMN)
//    Observable<ChannelResponse> saveUserColumn(@FieldMap Map<String, Object> map);

    /**
     * 置顶新闻
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_QUERTY_TOP_NEWS)
    Observable<NewsResponse> queryTopNew(@FieldMap Map<String, Object> map);

    /**
     * 我的足迹
     */
    @POST(ApiConfig.URL_MY_TRACKS)
    Observable<MyTracksResponse> mySign(@Body Map<String, Object> map);

    /**
     * 删除动态
     */
    @DELETE(ApiConfig.PUBLISH)
    Observable<BaseResponse> deleteTopic(@QueryMap Map<String, Object> map);

    /**
     * 删除动态(跟帖)
     */
    @FormUrlEncoded
    @POST(ApiConfig.DELETE_TOPIC2)
    Observable<BaseResponse> deleteTopic2(@FieldMap Map<String, Object> map);

    /**
     * 新闻详情
     */
    @GET(ApiConfig.URL_NEWS_DETAIL)
    Observable<NewsDetailsResponse> newDetail(@Path("newsCode") String newsCode, @QueryMap Map<String, Object> map);

    /**
     * 我的收藏
     */
    @POST(ApiConfig.URL_MY_COLLECTION)
    Observable<BaseSearchResponse> myCollection(@Body Map<String, Object> map);

    /**
     * 我的消息
     */
    @POST(ApiConfig.MESSAGE_CONTENTS_COUNT)
    Observable<MyMsgResponse> userMessages(@Body RequestBody body);

    /**
     * 设置为已读
     */
    @PUT(ApiConfig.MESSAGE_CONTENTS_READ)
    Observable<MyMsgResponse> messageContents(@Body RequestBody body);

    /**
     * 删除消息
     */
    @POST(ApiConfig.MESSAGE_CONTENTS_DELETE)
    Observable<MyMsgResponse> deleteMessageContents(@Body RequestBody body);

    /**
     * 删除所有消息
     */
    @POST(ApiConfig.MESSAGE_CONTENTS_CLEAR)
    Observable<MyMsgResponse> deleteAllMessageContents(@Body RequestBody body);

    /**
     * 我的消息
     */
    @POST(ApiConfig.MESSAGE_CONTENTS_PAGE)
    Observable<MyMsgResponse> messageContentsPage(@Body RequestBody body);

    /**
     * 附近的新鲜事
     */
    @FormUrlEncoded
    @POST(ApiConfig.NEAR_TOPICS)
    Observable<TopicsResponse> nearTopics(@FieldMap Map<String, Object> map);

    /**
     * 我的
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_USER_DETAILS)
    Observable<MyPersonalResponse> myDetail(@FieldMap Map<String, Object> map);

    /**
     * 首页专题新闻列表
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_TITLE_SEMINAR_COLUMN)
    Observable<TitlSeminarResponse> titlSeminar(@FieldMap Map<String, Object> map);

    /**
     * 专题列表
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_SEMINAR_COLUMN)
    Observable<SemiColumnBeanResponse> semiColumn(@FieldMap Map<String, Object> map);

    /**
     * 单个专题新闻列表
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_TITLE_SEMINAR_COLUMN_SINGLE)
    Observable<MyPersonalResponse> singleSeminar(@FieldMap Map<String, Object> map);

    /**
     * 附近页查看更多新鲜事
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_NEWS_NearBy)
    Observable<NewsResponse> nearByNews(@FieldMap Map<String, Object> map);

    /**
     * 新闻评论的详情接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_NEWPOSTONREVIEWLIST)
    Observable<CommtentDatailsResponse> newPostOnReviewList(@FieldMap Map<String, Object> map);

    /**
     * 个人详情
     */
    @FormUrlEncoded
    @POST(ApiConfig.USER_TOPIC_DETAILS)
    Observable<PersonageResponse> userTopicDetail(@FieldMap Map<String, Object> map);


    /**
     * 新闻不感兴趣(新增)
     */
    @POST(ApiConfig.URL_NEWSUNINTEREST)
    Observable<BaseResponse> newsUninterest(@Body RequestBody body);

    /**
     * 1
     */
    @GET(ApiConfig.URL_SEARCH_MEDIA)
    Observable<SearchNewsResponse> searchNews(@QueryMap Map<String, Object> map);

    /**
     * 获取问题分类
     */
    @POST(ApiConfig.URL_GET_QUESTION)
    Observable<QuestionClassResponse> getQuestion(@Body RequestBody body);


    /**
     * 搜索历史
     */
    @GET(ApiConfig.URL_SEARCH_HOTWORD)
    Observable<SearchHotKeyResponse> searchHotWordData(@Path("productCode") String productCode);

    /**
     * 我的历史
     */
    @POST(ApiConfig.URL_DELETE_MY_HISTORY)
    Observable<BaseResponse> deleteMyHistoryData(@Body RequestBody body);

    /**
     * 删除我的历史
     */
    @POST(ApiConfig.URL_MY_HISTORY)
    Observable<BaseSearchResponse> getMyHistoryData(@Body RequestBody body);

    /**
     * 删除搜索历史记录
     */
    @DELETE(ApiConfig.URL_DELETE_HISTORY)
    Observable<BaseResponse> deleteHistoryData(@Path("id") String id);

    /**
     * 删除跟帖
     */
    @FormUrlEncoded
    @POST(ApiConfig.USER_DELETE_POST)
    Observable<BaseResponse> deletePost(@FieldMap Map<String, Object> map);

    /**
     * 专题详情
     */
    @GET(ApiConfig.URL_CATEGORY_DETAIL)
    Observable<SpecialDetailResponse> categoryDetail(@QueryMap Map<String, Object> map);

    /**
     * 视频列表专题卡片
     */
    @POST(ApiConfig.URL_SPEICAL_VIDEO)
    Observable<BaseSearchResponse> getSpecialVideo(@Body RequestBody body);


    /**
     * 专题更多
     */
    @GET(ApiConfig.URL_CATEGORY_NNEWS)
    Observable<SearchNewsResponse> specialMore(@QueryMap Map<String, Object> map);

    /**
     * 用户协议
     */
    @GET(ApiConfig.PRODUCT_PROTOCOL)
    Observable<ProtocolBeanAbstract> getProductProtocol(@Path("productCode") String productCode);

    /**
     * 图集详情
     */
    @GET(ApiConfig.URL_ATLAS_DETAILS)
    Observable<NewsDetailsResponse> atlasDetail(@Path("newsCode") String newsCode, @QueryMap Map<String, Object> map);

    @FormUrlEncoded
    @POST(ApiConfig.URL_GET_URLS_BY_IDS)
    Observable<List<AtlasBean>> getUrlsByIds(@FieldMap Map<String, Object> map);

    /**
     * app版本检测
     */
    @POST(ApiConfig.URL_APKUPDATE)
    Observable<AppUpdateResponse> appUpdate(@Body RequestBody body);

    /**
     * 举报接口
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_REPORT)
    Observable<BaseResponse> report(@Body RequestBody body);

    /**
     * app下载
     */
    @Streaming
    @GET
    Call<ResponseBody> downloadFileWithDynamicUrlSync(@Url String fileUrl);

    /**
     * 主题色检查
     */
    @GET(ApiConfig.URL_THEMECOLOR)
    Observable<ThemeColor> checkThemeColor(@Path("productCode") String productCode);

    /**
     * 地图事件聚合
     */
    @GET(ApiConfig.URL_EVENT_CONTENT)
    Observable<EventContent> eventContent(@QueryMap Map<String, Object> map);

    /**
     * 地图事件轨迹
     */
    @GET(ApiConfig.URL_TRAJECTORY_CONTENT)
    Observable<TrajectoryContent> trajectoryContent(@QueryMap Map<String, Object> map);

    /**
     * 关注事件
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_EVENT_FOLLOW)
    Observable<BaseResponse> eventFollow(@FieldMap Map<String, Object> map);

    @FormUrlEncoded

    // create by lugq
    @POST(ApiConfig.URL_AGGREGATEMAP)
    Observable<IndexMapResponse> mapIndex(@FieldMap Map<String, Object> map);

    // create by lugq
    @FormUrlEncoded
    @POST(ApiConfig.URL_NEARBY_PEOPLE)
    Observable<PersonResponse> nearbyPeople(@FieldMap Map<String, Object> map);

    /**
     * 附近的新鲜事
     */
    @POST(ApiConfig.NEAR_TOPICS_NEW)
    Observable<TopicsResponseNew> nearTopicsNew(@Body Map<String, Object> map);

    /**
     * 热点精选
     *
     * @param map
     * @return
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_HOT_NEWS_SELECT)
    Observable<HotSelectedResponse> hotNewsSelect(@FieldMap Map<String, Object> map);

    /**
     * 批量删除收藏
     *
     * @param contentCodes
     * @return
     */
    @DELETE(ApiConfig.URL_DELETE_COLLECTION)
    Observable<BaseResponse> deleteCollections(@Path("contentCodes") String contentCodes);

    //消息数量
    @POST(ApiConfig.URL_MY_MESSAGE_COINT)
    Observable<MessageAllCountBean> message(@Body Map<String, Object> map);

    //消息详情：关注，评论，活动，赞
    @POST(ApiConfig.URL_MESSAGE_DETAIL)
    Observable<MessageDetailResponse> messageDetail(@Body Map<String, Object> map);

    //消息的批量删除
    @DELETE(ApiConfig.URL_MESSAGE_DELETE)
    Observable<BaseResponse> messageDelete(@Path("ids") String ids);

    //媒体号搜索 2
    @POST(ApiConfig.URL_SEARCH_MEDIA)
    Observable<SearchHaikeHaoResponse> searchMedia(@Body RequestBody body);

    //媒体号搜索3
    @POST(ApiConfig.URL_SEARCH_MEDIA)
    Observable<BaseDataResponse<List<UserBean>>> searchMediainfo(@Body RequestBody body);

    //媒体号搜索
    @POST(ApiConfig.URL_REFRESH_TOKEN)
    Observable<BaseDataResponse<TokenBean>> refreshToken(@Body RequestBody body);

    //pgc登录
    @POST(ApiConfig.URL_PGC_LOGIN)
    Observable<BaseDataResponse<LoginBean>> getPgcLogin(@Body RequestBody body);

    @POST(ApiConfig.URL_SEARCH_HUATI)
    Observable<SearchHuatiResponse> searchHuati(@Body RequestBody body);

    //上传图片（海外网）
    @Multipart
    @POST(ApiConfig.URL_IMAGE)
    Observable<PutImagesResponse> putImage(@Part MultipartBody.Part[] map);

    //创建话题
    @POST(ApiConfig.URL_CREATE_HUATI)
    Observable<BaseDataResponse<HuatiBean>> createHuati(@Body RequestBody body);


    @POST(ApiConfig.URL_HUATI_FRESH2)
    Observable<HuatiFreshResponse> huati2(@Body Map<String, Object> tempMap);

    //话题的icon,title,关注人数
    @GET(ApiConfig.URL_HUATI_DETAIL)
    Observable<BaseDataResponse<HuatiBean>> getHuatiDetail(@Path("topicId") String topicId);

    /**
     * 广告位
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_RECOMMEND)
    Observable<AdResponse> ad(@Body RequestBody body);

    @GET(ApiConfig.URL_RECOMMEND_AD)
    Observable<AdResponse> adRecommend();


    /**
     * 新闻收藏
     */
    @POST(ApiConfig.URL_NEWS_COLLECTION)
    Observable<BaseResponse> newsCollection(@Body RequestBody body);

    /**
     * 关联视频
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_RELATE_VIDEO)
    Observable<BaseSearchResponse> getRelateVideo(@Body RequestBody body);

    /**
     * 评论、点赞、关注统一接口(海客新闻6.0废弃的接口----做完再删)
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_BEHAVIOR)
    Observable<Response<ResponseBody>> behavior(@Body RequestBody body);

    /**
     * 关注
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_SEND_ATTENTION)
    Observable<BaseDataResponse<AttentionBean>> sendAttention(@Body RequestBody body);

    /**
     * 点赞
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_UP)
    Observable<BaseResponse> up(@Body RequestBody body);

    /**
     * 发表评论
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_SEND_COMMENT)
    Observable<BaseDataResponse<PublishCommentBean>> sendComment(@Body RequestBody body);

    /**
     * 发表闪评
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_SEND_FLASH_COMMENT)
    Observable<BaseDataResponse<PublishCommentBean>> sendFlashComment(@Body RequestBody body);


    //附近专题
    @GET(ApiConfig.URL_NEARBY_TOPIC)
    Observable<SearchHuatiResponse> getTopics(@QueryMap Map<String, Object> tempMap);

    //附近服务
    @POST(ApiConfig.URL_NEARBY_SERVICE)
    Observable<OtherNewsResponse> nearbyService(@Body Map<String, Object> tempMap);


    /**
     * 手机号登录
     */
    @POST(ApiConfig.login_haiwai)
    Observable<BaseDataResponse<LoginBean>> login(@Body RequestBody body);


    /**
     * 账号注销
     */
    @POST(ApiConfig.WITHDRAW_ACCOUNT)
    Observable<BaseResponse> withdraw(@Body RequestBody body);

    /**
     * 第三方绑定手机号
     */
    @POST(ApiConfig.BIND_LOGIN)
    Observable<BaseDataResponse<LoginBean>> bindThirdLogin(@Body RequestBody body);

    /**
     * 账号申诉
     */
    @POST(ApiConfig.BIND_SUBMIT_APPEAL)
    Observable<BaseResponse> submitAppeal(@Body RequestBody body);


    @POST(ApiConfig.shield_item)
    Observable<ShieldItemDataResponse> queryShieldItem(@Body RequestBody body);


    @PUT(ApiConfig.URL_MESSAGE_READE)
    Observable<BaseResponse> messageRead(@Body Map<String, Object> tempMap);

    @POST(ApiConfig.URL_DYNAMIC_DETAILS)
    Observable<DynamicdetailsResponse> getdynamicDetail(@Body Map<String, Object> tempMap);

    @PUT(ApiConfig.URL_VISION_COUNT)
    Observable<BaseResponse> addVisionVideoCount(@Body Map<String, Object> tempMap);


    @POST(ApiConfig.URL_NEARBY_TWO_MEETINGS)
    Observable<ContentListResponse> nearbyTwoMeetings(@Body RequestBody body);

    @GET(ApiConfig.URL_ABROAD)
    Observable<AbordListResponse> abordList(@Path("columnId") String columnId, @QueryMap Map<String, Object> tempMap);

    @GET(ApiConfig.URL_PLACE)
    Observable<PlaceResponse> getPlace(@QueryMap Map<String, Object> tempMap);

    /**
     * 更多爆料
     *
     * @param tempMap
     * @return
     */
    @POST(ApiConfig.URL_MORE_REPORET)
    Observable<TopicsResponseNew> moreReport(@Body Map<String, Object> tempMap);


    /**
     * 视频上传获取图片凭证
     *
     * @return
     */
    @POST(ApiConfig.API_IMAGE_AUTHINFO)
    Observable<AuthInfoResponse> getImageAuthinfo(@Body RequestBody body);

    /**
     * 视频上传获取视频凭证
     *
     * @return
     */
    @POST(ApiConfig.API_VIDEO_AUTHINFO)
    Observable<AuthInfoResponse> getVideoAuthInfo(@Body RequestBody body);


    /**
     * 获取用户信息
     */
    @GET(ApiConfig.USER_INFO)
    Observable<BaseDataResponse<LoginBean>> getUserInfo(@Path("id") String mediaId);

    /**
     * 验证手机号是否已注册
     */
    @GET(ApiConfig.verifyphonenumberisexist)
    Observable<PhoneNumberExistResponse> verifyphonenumberisexist(@QueryMap Map<String, Object> map);

    /**
     * 重置密码
     */
    @POST(ApiConfig.resetpassword)
    Observable<BaseResponse> resetpassword(@Body RequestBody body);


    /**
     * 获取验证码
     */
    @POST(ApiConfig.getVerificationCode)
    Observable<VerificationCodeResponse> getVerificationCode(@Body RequestBody body);

    /**
     * 验证验证码
     */
    @POST(ApiConfig.TEST_CODE)
    Observable<BaseResponse> testCode(@Body RequestBody body);

    /**
     * 修改手机号
     */
    @PUT(ApiConfig.CHANGE_PHONE)
    Observable<BaseResponse> changePhone(@Body Map<String, Object> tempMap);


    /**
     * 注册
     */
    @POST(ApiConfig.RESISTER)
    Observable<BaseDataResponse<LoginBean>> register(@Body RequestBody body);


    /**
     * 修改用户信息
     */
    @POST(ApiConfig.URL_AMEND)
    Observable<BaseDataResponse<LoginBean>> getUserAmend(@Body RequestBody body, @Path("id") String id);

    /**
     * 绑定三方
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_AMEND)
    Observable<UserDetailsResponse> getUserAmendThirdpart(@FieldMap Map<String, Object> map);

    /**
     * 绑定三方
     */
    @PUT(ApiConfig.URL_AUTHORIZATION_BINDING)
    Observable<ThirdBindingBean> getAuthorizationBinding(@Body Map<String, Object> tempMap);

    /**
     * 账号与安全解绑三方
     */
    @PUT(ApiConfig.URL_AUTHORIZATION_RELIEVE)
    Observable<BaseResponse> getAuthorizationRelieve(@Body Map<String, Object> tempMap);

    /**
     * 绑定三方列表
     */
    @GET(ApiConfig.URL_AUTHORIZATION_LIST)
    Observable<ThirdBindingListBean> getAuthorizationList();

    /**
     * 解绑三方
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_UNBINDTHIRDPAT)
    Observable<BaseResponse> unbundThirdPart(@FieldMap Map<String, Object> map);


    /**
     * 获取新闻评论
     */
    @GET(ApiConfig.URL_GET_NEWS_POST)
    Observable<NewsPostResponse> getNewsPost(@QueryMap Map<String, Object> map);

//    /**
//     * 点赞
//     */
//    @GET(ApiConfig.URL_UP_TOPIC)
//    Observable<BaseResponse> up(@QueryMap Map<String, Object> map);

    /**
     * 子评论
     */
    @GET(ApiConfig.URL_POST_LIST)
    Observable<NewsPostChildResponse> smallPostList(@QueryMap Map<String, Object> map);

    /**
     * 关注列表
     */
    @POST(ApiConfig.URL_ATTENTION)
    Observable<BaseDataResponse<List<AttentionBean>>> getAttention(@Body RequestBody body);

    /**
     * 粉丝列表
     */
    @POST(ApiConfig.URL_FANS)
    Observable<BaseDataResponse<List<AttentionBean>>> getFans(@Body RequestBody body);

    /**
     * 我的圈子
     *
     * @return
     */
    @POST(ApiConfig.URL_MY_CIRCLE)
    Observable<BaseDataResponse<List<CircleBean>>> getMyCircle(@Body RequestBody body);

    /**
     * 热门圈子-无列表形式，不用关心它的喜欢状态
     *
     * @param body
     * @return
     */

    @POST(ApiConfig.URL_HOT_CIRCLE)
    Observable<BaseDataResponse<List<CircleBean>>> getHotCircle(@Body RequestBody body);

    /**
     * 全部圈子关联列表
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_ALL_CIRCLE_NEWS)
    Observable<BaseDataResponse<List<CircleBean>>> getAllCircleNews(@Body RequestBody body);

    /**
     * 全部圈子
     *
     * @return
     */
    @POST(ApiConfig.API_ALL_CIRCLE)
    Observable<BaseDataResponse<List<CircleBean>>> getAllCircle(@Body RequestBody body);

    /**
     * 发现圈子
     *
     * @return
     */
    @POST(ApiConfig.URL_CIRCLE)
    Observable<BaseDataResponse<List<CircleBean>>> getCircle(@Body RequestBody body);

    /**
     * 圈子关联的内容列表
     *
     * @return
     */
    @POST(ApiConfig.URL_CIRCLE_RELATE)
    Observable<BaseSearchResponse> getCircleRelate(@Body RequestBody body);

    /**
     * 我喜欢的圈子关联的内容列表
     *
     * @return
     */
    @POST(ApiConfig.URL_CIRCLE_LIKE)
    Observable<BaseSearchResponse> getCircleLike(@Body RequestBody body);


    /**
     * 圈子推荐
     *
     * @return
     */
    @POST(ApiConfig.URL_COMMEND_CIRCLE)
    Observable<BaseDataResponse<List<CircleBean>>> getCommendCircle(@Body RequestBody body);

    /**
     * 圈子详情
     *
     * @return
     */
    @GET(ApiConfig.URL_CIRCLE_DETAIL)
    Observable<BaseDataResponse<CircleBean>> getCircleDetail(@Path("circleId") String circleId, @QueryMap Map<String, Object> tempMap);

    /**
     * /**
     * 关注圈子
     *
     * @return
     */
    @POST(ApiConfig.URL_JOIN_CIRCLE)
    Observable<BaseDataResponse<AttentionCircleBean>> joinCircle(@Body RequestBody body);

    /**
     * 我的小视频列表
     *
     * @return
     */
    @POST(ApiConfig.URL_BUBEN_SMALL_VIDEO)
    Observable<BaseSearchResponse> smallVideo(@Body RequestBody body);


    /**
     * 我的视频
     *
     * @return
     */
    @GET(ApiConfig.URL_MY_VIDEO)
    Observable<BaseSearchResponse> myVideo(@QueryMap Map<String, Object> tempMap);

    //更新媒体号-布本
    @POST(ApiConfig.URL_UPDATE_USER)
    Observable<BaseResponse> updateUser(@Body Map<String, Object> tempMap);

    /**
     * 获取随机数量的媒体号
     *
     * @param tempMap
     * @return
     */
    @GET(ApiConfig.URL_RANDOM_MEDIA)
    Observable<MyConcernsResponse> getRandomMedia(@QueryMap Map<String, Object> tempMap);


    /**
     * 获取随机数量的媒体号
     *
     * @param tempMap
     * @return
     */
//    @GET(ApiConfig.URL_ALL_MEDIA)
//    Observable<MyAttentionResponse> getAllMedia(@QueryMap Map<String, Object> tempMap);
    @POST(ApiConfig.URL_ALL_MEDIA)
    Observable<BaseDataResponse<AttentionBean>> getAllMedia(@Body Map<String, Object> tempMap);

//    /**
//     * 新闻收藏
//     */
//    @POST(ApiConfig.URL_NEWS_COLLECTION)
//    Observable<BaseResponse> newCollection(@Body RequestBody body);

//    /**
//     * 评论点赞
//     *
//     * @param body
//     * @return
//     */
//    @POST
//    Observable<BaseResponse> commentUpTopic(@Body RequestBody body);


    /**
     * 小视频列表（主页的小视频列表，接口做了调整 weiyan 20190213）
     *
     * @return
     */
    @GET(ApiConfig.URL_BUBEN_SMALL_VIDEO_MAIN)
    Observable<BaseSearchResponse> smallMainVideo(@QueryMap Map<String, Object> tempMap);

    /**
     * 根据类型查询数据  查询类型，逗号分隔（图文article，图集picture，视频video，外链outlink，新鲜事fresh，小视频smallvideo，活动activity，话题topic
     *
     * @return
     */
    @POST(ApiConfig.URL_QUERY_ALL)
    Observable<BaseSearchResponse> queryAllType(@Body RequestBody body);

    /**
     * 直播列表/直播详情
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_QUERY_LIVE)
    Observable<BaseSearchResponse> queryLiveType(@Body RequestBody body);

    @POST(ApiConfig.URL_SEND_LIVE_MESSAGE)
    Observable<BaseDataResponse<LiveMessageBean>> sendLiveMessage(@Body RequestBody body);

    @POST(ApiConfig.URL_LIVE_HISTORY_MESSAGE)
    Observable<BaseDataResponse<List<LiveMessageBean>>> getLiveHistoryMessage(@Body RequestBody body);

    @POST(ApiConfig.URL_PUSH_NOTIFICATION_MESSAGE)
    Observable<BaseDataResponse<List<PushData>>> getJPushMessage(@Body RequestBody body);


    @POST(ApiConfig.URL_CLICK_NOTIFICATION_MESSAGE)
    Observable<BaseResponse> clickJPushMessage(@Body RequestBody body);

    @POST(ApiConfig.API_FLASH_LIST)
    Observable<BaseDataResponse<List<FlashBean>>> loadFlashList(@Body RequestBody body);

    @POST(ApiConfig.API_NEWS_FLASH_LIST)
    Observable<BaseDataResponse<List<NewsFlashBean>>> loadNewsFlashList(@Body RequestBody body);

    @POST(ApiConfig.API_MESSAGE_SUBRECORDS)
    Observable<AppointmentBean> getMessageSubrecords(@Body RequestBody body);

    @POST(ApiConfig.URL_QUERY_HOT_CIRCLE)
    Observable<BaseSearchResponse> queryHotCircle(@Body RequestBody body);

    /**
     * 根据类型查询数据  查询类型，逗号分隔（图文article，图集picture，视频video，外链outlink，新鲜事fresh，小视频smallvideo，活动activity，话题topic
     *
     * @return
     */
    @POST(ApiConfig.URL_QUERY_ALL)
    Observable<BaseSearchResponse> queryUGCDetails(@Body RequestBody body);

    /**
     * 查询图文详情
     *
     * @return
     */
    @POST(ApiConfig.URL_QUERY_IMAGETEXT)
    Observable<BaseSearchResponse> queryImageTextDetails(@Body RequestBody body);

    /**
     * 小视频详情
     *
     * @param mid
     * @param tempMap
     * @return
     */
    @GET(ApiConfig.URL_BUBEN_SMALL_VIDEO_DETAIL)
    Observable<SmallVideoDetailResponse> smallVideoDetail(@Path("mid") String mid, @QueryMap Map<String, Object> tempMap);

    /**
     * 是否显示汇川广告
     */
    @GET(ApiConfig.URL_ADVERTOUT)
    Observable<BaseDataResponse<AdvertOutBean>> advertOut(@QueryMap Map<String, Object> tempMap);

    /**
     * 删除评论
     *
     * @return
     */
    @HTTP(method = "DELETE", path = ApiConfig.URL_DELETE_COMMENT)
    Observable<BaseResponse> deleteComment(@Path("id") String id);

    /**
     * 视频上传
     *
     * @return
     */
    @POST(ApiConfig.URL_VIDEO_UPLOAD)
    Observable<BaseDataResponse<VideoUploadBean>> videoUpload(@Body RequestBody body);


    /**
     * 上传图片
     * 数组
     */
    @Multipart
    @POST(ApiConfig.URL_BUBEN_IMAGE)
    Observable<FilesResponse> putBubenImage(@Part MultipartBody.Part[] map);


    /**
     * 人民日报电子报-版面接口或者目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_GETLIST)
    Observable<DirectoryResponse> getDirectorylist(@FieldMap Map<String, Object> map);

    /**
     * 人民日报电子报目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_GETLIST)
    Observable<LayoutResponse> getLayoutlist(@FieldMap Map<String, Object> map);


    /**
     * 人民日报海外版电子报-版面接口或者目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_HW_GETNEWS)
    Observable<HWDriectoryResponse> getHWDirectorylist(@FieldMap Map<String, Object> map);

    /**
     * 人民日报海外版电子报-版面接口或者目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_HW_GETNEWS)
    Observable<HWLayoutResponse> getHWLayoutlist(@FieldMap Map<String, Object> map);

    /**
     * 人民日报海外版详情接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_GET_HW_DETAILS)
    Observable<HWPaperDetailResponse> getHwdetail(@FieldMap Map<String, Object> map);

    /**
     * 推荐和推荐历史
     *
     * @return
     */
    @POST(ApiConfig.URL_COMMEND_VIDEO)
    Observable<BaseSearchResponse> recommend(@Body RequestBody body);

    @POST(ApiConfig.URL_COMMEND_TOP)
    Observable<BaseSearchResponse> recommendTop(@Body RequestBody body);

    @POST(ApiConfig.URL_COMMEND_HOME)
    Observable<BaseSearchResponse> recommendList(@Body RequestBody body);

    @POST(ApiConfig.URL_LIST_VIDEO)
    Observable<BaseSearchResponse> recommendVideoList(@Body RequestBody body);

    /**
     * 扫描授权
     *
     * @return
     */
    @POST(ApiConfig.URL_SWEEP_CODE_AUTHORIZATION)
    Observable<ScanLoginBean> scanAuthentication(@Body RequestBody body);

    /**
     * 评论列表
     *
     * @return
     */
    @POST(ApiConfig.URL_SEARCH_COMMENTSEARCH)
    Observable<CommentListBean> commentSearch(@Body RequestBody body);

    /**
     * 回复评论
     *
     * @return
     */
    @POST(ApiConfig.URL_COMMENT_REPLIES)
    Observable<ReplyCommentBean> commentReplies(@Body RequestBody body);


    /**
     * 第一时间列表和快讯
     *
     * @return
     */
    @POST(ApiConfig.URL_FIRST_TIME_LIST)
    Observable<FirstTimeBean> firstTimeList(@Body RequestBody body);

    /**
     * 管理员变更
     *
     * @return
     */
    @POST(ApiConfig.URL_MEDIA_MEMBER)
    Observable<ScanLoginBean> getMediaMember(@Body RequestBody body);

    /**
     * 第一时间图片
     *
     * @return
     */
    @POST(ApiConfig.URL_FIRST_TIME_RECOMMENDED_FIGURE)
    Observable<FirstTimeFigureBean> firstTimeFigure(@Body RequestBody body);

    Observable<FirstTimeBean> firstTime(@Body RequestBody body);

    /**
     * 频道下的子频道
     *
     * @param jsonRequest
     * @return
     */
    @POST(ApiConfig.URL_CHILD_CHANNEL)
    Observable<ChildChannelResponse> childChannel(@Body RequestBody jsonRequest);

    /**
     * 发现频道
     *
     * @param jsonRequest
     * @return
     */
    @POST(ApiConfig.URL_DISCOVER_CHANNEL)
    Observable<ChildChannelResponse> discoverChannel(@Body RequestBody jsonRequest);

    /**
     * 发现频道
     *
     * @return
     */
    @POST(ApiConfig.URL_SECURITY_REMINDER)
    Observable<SecurityReminderBean> securityReminder(@Body RequestBody body);

    /**
     * pgc列表
     */
    @GET(ApiConfig.URL_PGCLIST)
    Observable<BaseDataResponse<List<LoginBean>>> getPgcList();


    /**
     * 刷新token
     */
    @GET(ApiConfig.URL_REFRESH_TOKEN)
    Observable<BaseDataResponse<TokenBean>> refreshTokenSync(@Body RequestBody body);


    /**
     * 我的小视频
     *
     * @param jsonRequest
     * @return
     */
    @POST(ApiConfig.MY_SMALL_VIDEO)
    Observable<BaseSearchResponse> mySmallVideo(@Body RequestBody jsonRequest);

    /**
     * 留学阶段
     *
     * @param jsonRequest
     * @return
     */
    @POST(ApiConfig.AbrodStudyStatus)
    Observable<BaseDataResponse<List<AbroadStudyResponse>>> getAbroadStudyStatus(@Body RequestBody jsonRequest);

    /**
     * 删除我的视频
     *
     * @return
     */
    @HTTP(method = "DELETE", path = ApiConfig.URL_DELETE_MY_VIDEO_PUBLISH)
    Observable<BaseResponse> deleteMyVideoP(@Path("code") String code);

    @HTTP(method = "DELETE", path = ApiConfig.URL_DELETE_MY_VIDEO_EDIT)
    Observable<BaseResponse> deleteMyVideoE(@Path("code") String code);

    @HTTP(method = "DELETE", path = ApiConfig.URL_DELETE_UGC)
    Observable<BaseResponse> deleteUgc(@Path("id") String id);

    /**
     * 运营邀请
     */
    @POST(ApiConfig.EnsureRequest)
    Observable<BaseDataResponse> ensureRequest(@Body RequestBody jsonRequest);

    @POST(ApiConfig.RECOMMEND_ATLAS_)
    Observable<BaseSearchResponse> recommendAtlas(@Body RequestBody jsonRequest);

    /**
     * 读报封面   210826
     */
    @POST(ApiConfig.URL_NEWS_PAPER_COVER)
    Observable<LayoutResponse> getNewsPaperCover(@Body RequestBody jsonRequest);

    /**
     * 读报最新日期
     */
    @POST(ApiConfig.URL_NEWS_PAPER_DATE)
    Observable<TitleResponse> getDate(@Body RequestBody jsonRequest);

    /**
     * 读报版面
     */
    @POST(ApiConfig.URL_NEWS_PAPER)
    Observable<LayoutResponse> getNewsPaper(@Body RequestBody jsonRequest);
    /**
     * 单独广告
     */
    @GET(ApiConfig.AD_NET)
    Observable<BaseDataResponse<AdVertBean>> getAdVert(@QueryMap Map<String, Object> map);
    /**
     * 广告系统单独举报接口
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_REPORT_AD)
    Observable<BaseResponse> reportAd(@Body RequestBody body);
    /**
     * 广告系统单独不感兴趣接口
     *
     * @param body
     * @return
     */
    @POST(ApiConfig.URL_UNINTEREST_AD)
    Observable<BaseResponse> uninterestAd(@Body RequestBody body);
}
