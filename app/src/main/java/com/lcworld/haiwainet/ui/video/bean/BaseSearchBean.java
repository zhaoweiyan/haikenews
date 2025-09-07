package com.lcworld.haiwainet.ui.video.bean;

import android.text.TextUtils;

import com.google.gson.annotations.JsonAdapter;
import com.lcworld.haiwainet.ali.AdAliBean;
import com.lcworld.haiwainet.ali.BaseAdBean;
import com.lcworld.haiwainet.framework.gson.IllegalJsonDeserializer;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.AppAudioBean;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.LiveBean;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.holder.ContentDetailsType;
import com.lcworld.haiwainet.ui.home.holder.ContentType;

import org.litepal.crud.DataSupport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@JsonAdapter(IllegalJsonDeserializer.class)
public class BaseSearchBean extends DataSupport implements WrapContent, Serializable {
    /**
     * 用户信息
     */
    private String mediaName;//": "ugc媒体号101",
    private String mediaGender;//": "f",
    private String mediaIcon;//": "https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg",
    private String mediaSignature;//": "ugc媒体号签名",
    private String mediaId;//": "101",
    private String pgcId;//": "101",
    private ExtBean ext;
    private String mediaType;
    private String mediaIsIdentification;  //1是已认证只有pgc并且认证通过的才展示大V mediaIsIdentification ------ pgc是否认证  1是已认证 0未认证
    private String mediaIsPartner;//1 白名单 0 非白名单
    /**
     * 城市信息
     */

    private String country;//": "中国",
    private String districtCode;//": "110101",
    private String city;//": "北京",
    private String province;//": "北京",
    private String countryCode;//": "86",
    private String address;//": "北京市东城区仓南胡同14号",
    private String district;//": "东城区额",
    private String longitude;
    private String latitude;
    /**
     * 内容信息
     */
    private String releaseTime;//": "2019-01-01 10:10:10",
    private String releaseTimeStamp;
    private String auditStatus;//AUDIT-00审核中 AUDIT-01通过  AUDIT-02未通过  AUDIT-03草稿--小幺鸡字典那里找
    private String isMod;//0是首次发布  1是已编辑
    private String title;//": "小视频Ab标题",

    private String recommend_title;//专门为推荐列表专题内容准备的标题,
    private String content;//": "小视频Ab内容",
    private List<String> cover;//;
    private List<RelatedTopicBean> relatedTopic;
    private String id;//": "2",
    private String summary;//": "小视频Ab摘要",
    private String createTime;//": "2019-01-01 10:10:10",
    private String createTimeStamp;
    private String updateTime;
    private String updateTimeStame;
    private String sortOrder;//": "1",
    private String priority;//": "1",
    private String creator;
    private String tags;
    private String score;
    private String status;
    private String copyrightlevel;
    private String viewCount;
    private String sourceType;
    private String osKey;
    private String hasImg;
    public String shareUrl;//": "www.baidu.com",
    private List<ImageListBean> imageList;
    /**
     * 内容搜索的圈子使用这个
     */
    private List<RelatedCircleBean> relatedCircle;
    /**
     * 视频详情页的投票
     */
    private List<RelatedVoteBean> votes;
    /**
     * 海友圈我喜欢的关联的内容，字段非空则代表我喜欢的关联的内容有圈子
     */

    private RelatedCircleBean likeCircle;
    private List<AtBean> at;
    private List<String> imgs;
    private List<String> tag;

    private String disclaimers;//特别声明
    private String posterUrl;//海报
    private String isPoster;//1有海报，0没海报
    private String relatedType;
    private String isOriginal;//是否原创，0:原创，1:转载

    /**
     * 首页推荐交互需要的字段信息
     */
    private RecommendInfo recommendInfo;
    private String isDelete = "0";
    /**
     * 直播列表和详情用的字段
     */

    private String screenType;
    private String liveStatus = "0";  //1:待审核 2:未通过 3:未开始（审核通过）4:直播中 5:暂停中 6:已结束 7:删除 8:回放中
    private String liveNoticeSwitch;
    private String liveNotice;
    private String commentSwitch; //1可以评论0不可以评论; 付轩0303-碰到null就当可以评论处理
    private String flashCommentType;//闪评类型  FCT01  默认  FCT02用户自定义 FCT03关闭
    private Boolean isRemind = false;//是否预约提醒---当未登录时，不返回这个字段，所以默认是false
    private String viewPersonCount;//在线人数
    private String viewPersonBeautify;//在线人数 20221128 张威宇鹏讨论，最终直播的列表和详情全部用这个美化后的字段
    private String beginTimeStamp;
    private List<LiveBean> live;
    private int isOnlineCount;   //是否显示直播观看人数  1是显示，其他不显示
    private String onlineCount;  //观看人数数值


    /**
     * 专为快讯准备的时间
     */
    private String kaTimes;
    private String kaTimeStamp;

    /**
     * related  相关，只在不是当前内容的情况下使用，例如，评论，或者爆料的相关内容标题或者图片
     * 图文图集和视觉，ugc详情，展示的就是标题和摘要都是title和summary
     */
    private String relatedTitle;
    private String relatedCover;

    private String anonymous;
    private String coverType;
    private String showType;
    //    private List<Special> special;
    private List<RelatedNewsBean> relatedNews;
    private List<BaseSearchBean> breakingList;
    private String isH5;
    private String relatedMediaId;
    private String relatedMediaType;
    private String relatedPgcId;
    private String parentId;
    private String isAuthor;
    private String toMediaId;
    private String toPgcId;
    private String author;
    private String executiveEditor;
    private String toMediaType;
    private String toMediaIsAuthor;
    private String recommendType;
    /**
     * 这个字段在专题tab那使用
     * 但是为了简便，现在在视频列表tab那第三个位置的专题卡片那里，借用一下这个字段去使用
     */
    private List<BaseSearchBean> specialList;

    /**
     * 2:刷新条目 3:banner 4:推荐横视频 5:banner和话题 6:第一时间。其他情况看文档字典
     * 7:留学banner 8:留学板块 9:留学慕课  10 热门圈子  11发现banner 12  ugc  13  专题小图  14海客号
     * 15安全提醒 16: 直播banner 17广告流  18 海友圈顶部的热门和我的圈子  19 视频列表的专题卡片（那里有个换一换按钮）
     */
    private String contentType;
    private String outLink;

    /**
     * 横滑列表
     */
    private List<AdBean> promotionList;
    /**
     * 成智留学慕课
     */
    private boolean isExpand;
    private List<FirstTimeBean.DataBean> firstTime;
    private List<BaseSearchBean> moocs;
    /**
     * 隐藏来源为海客号的，责编字段
     */
    private List<String> productCode;
    /**
     * 标签字段
     */
    private List<CategoryBean> category;
    /**
     * 永祥圈子使用的
     */

    private String templateType;
    private String relatedNewsId;
    private String relatedId;
    private String shortTitle;
    private List<Channel> channel;
    private List<Channel> column;
    private List<ChildChannelBean> childChannelData;
    /*******************安全提醒*********************/
    private List<SecurityReminderBean.DataBean> securityReminderlData;
    private String tixingUrl;
    /*******************安全提醒*********************/
    private List<CircleBean> circleBeanList;
    /**
     * 视频列表和海友圈顶部的圈子卡片，各种样式
     */
    private TopCircleCardBean topCircleCardBean = new TopCircleCardBean();

    private List<CommentListBean.DataBean> commentList;
    private Origin origin;

    private String docType; //内容类型  （图文article，图集picture，视频video，外链outlink，新鲜事fresh，小视频smallvideo，活动activity，话题topic，
    /**
     * 视频信息
     */
    List<VideoBean> video;
    /**
     * 自定义添加文章详情页的音频bean----用于和音频详情页的音频区分
     */
    private AppAudioBean appAudioBean;
    /**
     * 自定义添加视频列表音频是否正在播放
     */
    public Boolean isPlay = false;
    /**
     * 各种统计数据
     */
    public String playCount;
    public String readCount;
    public String upCount;
    public String commentCount;
    public String contentCount;
    public String collectCount;
    public String shareCount;
    /**
     * 圈子喜欢  0是不喜欢
     */
    public int isLike;
    /**
     * 是否点赞收藏等
     *
     * @return
     */

    public Boolean isUp = false;
    public Boolean isCollect = false;
    public Boolean isBlack = false;
    public String followType;//关注状态 0未关注，1已关注，2互相关注 3被关注 付轩
    public String freshType;//新鲜事类型0普通1爆料2转发
    /**
     * 我的历史专有id
     */
    private String historyId;
    /**
     * 神策统计信息
     *
     * @return
     */
    private boolean selected;
    private String exp_id;
    private String strategy_id;
    private String retrieve_id;
    private String log_id;
    private String sensorType;


    private boolean isChecked;
    private boolean isShareContent = false;//是否分享详细内容
    private SearchHaikeHaoBean searchHaikeHaoBean;

    private String upSwitch = "1"; //点赞开关，0:关，1:开；没有默认1
    private String flashSwitch = "1"; //是否支持闪评，0:关，1:开；没有默认1

    public String getDisclaimers() {
        return disclaimers;
    }

    public void setDisclaimers(String disclaimers) {
        this.disclaimers = disclaimers;
    }

    public String getUpSwitch() {
        return upSwitch;
    }

    public void setUpSwitch(String upSwitch) {
        this.upSwitch = upSwitch;
    }

    public String getFlashSwitch() {
        return flashSwitch;
    }

    public void setFlashSwitch(String flashSwitch) {
        this.flashSwitch = flashSwitch;
    }

    public String getMediaIsPartner() {
        return mediaIsPartner;
    }

    public void setMediaIsPartner(String mediaIsPartner) {
        this.mediaIsPartner = mediaIsPartner;
    }

    public int getIsOnlineCount() {
        return isOnlineCount;
    }

    public void setIsOnlineCount(int isOnlineCount) {
        this.isOnlineCount = isOnlineCount;
    }

    public String getOnlineCount() {
        return onlineCount;
    }

    public void setOnlineCount(String onlineCount) {
        this.onlineCount = onlineCount;
    }

    public List<LiveBean> getLive() {
        return live;
    }

    public void setLive(List<LiveBean> live) {
        this.live = live;
    }

    public String getViewPersonCount() {
        return viewPersonCount;
    }

    public void setViewPersonCount(String viewPersonCount) {
        this.viewPersonCount = viewPersonCount;
    }

    public String getViewPersonBeautify() {
        return viewPersonBeautify;
    }

    public void setViewPersonBeautify(String viewPersonBeautify) {
        this.viewPersonBeautify = viewPersonBeautify;
    }

    public String getBeginTimeStamp() {
        return beginTimeStamp;
    }

    public void setBeginTimeStamp(String beginTimeStamp) {
        this.beginTimeStamp = beginTimeStamp;
    }

    public Boolean getIsRemind() {
        return isRemind;
    }

    public void setIsRemind(Boolean isRemind) {
        this.isRemind = isRemind;
    }

    public String getFlashCommentType() {
        return flashCommentType;
    }

    public void setFlashCommentType(String flashCommentType) {
        this.flashCommentType = flashCommentType;
    }

    public String getLiveNoticeSwitch() {
        return liveNoticeSwitch;
    }

    public void setLiveNoticeSwitch(String liveNoticeSwitch) {
        this.liveNoticeSwitch = liveNoticeSwitch;
    }

    public String getLiveNotice() {
        return liveNotice;
    }

    public void setLiveNotice(String liveNotice) {
        this.liveNotice = liveNotice;
    }

    public String getCommentSwitch() {
        return commentSwitch;
    }

    public void setCommentSwitch(String commentSwitch) {
        this.commentSwitch = commentSwitch;
    }

    public String getScreenType() {
        return screenType;
    }

    public void setScreenType(String screenType) {
        this.screenType = screenType;
    }

    public String getLiveStatus() {
        return liveStatus;
    }

    public void setLiveStatus(String liveStatus) {
        this.liveStatus = liveStatus;
    }

    public List<AdBean> getPromotionList() {
        return promotionList;
    }

    public void setPromotionList(List<AdBean> promotionList) {
        this.promotionList = promotionList;
    }

    public String getIsMod() {
        return isMod;
    }

    public void setIsMod(String isMod) {
        this.isMod = isMod;
    }

    public String getHistoryId() {
        return historyId;
    }

    public void setHistoryId(String historyId) {
        this.historyId = historyId;
    }

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public String getPlayCount() {
        return playCount;
    }

    public void setPlayCount(String playCount) {
        this.playCount = playCount;
    }

    public String getReadCount() {
        return readCount;
    }

    public void setReadCount(String readCount) {
        this.readCount = readCount;
    }

    public String getIsPoster() {
        return isPoster;
    }

    public void setIsPoster(String isPoster) {
        this.isPoster = isPoster;
    }

    /**
     * 列表显示类型
     *
     * @return
     */
    public int getItemType() {
        switch (StringUtil.setStrText(contentType)) {
            case "CT001"://图文
            case "CT002"://图集
            case "CT004"://外链
                if (cover != null) {
                    switch (cover.size()) {
                        case 1:
                            switch (StringUtil.setStrText(coverType)) {
                                case "CVT01":
                                    return ContentType.IMG1;
                                case "CVT03":
                                    return ContentType.ATLAS;
                                default:
                                    return ContentType.COMMON;

                            }
                        case 3:
                            return ContentType.IMG3;
                        default:
                            return ContentType.COMMON;
                    }
                } else {
                    return ContentType.COMMON;
                }
            case "CT003"://视频
                return ContentType.VIDEO;
            case "CT020"://横滑卡片
                return ContentType.HOR_CARD;
            case "CT007"://新鲜事
            case "CT008"://小视频
                return ContentType.UGC;
            /**
             * 20230904  吕杰宇鹏更改recommendType类型
             * http://api-doc.haiwainet.com.cn/api-doc/doc/3O5d0eokF5
             *     单文字    1
             *     单小图    2
             *     多图    3,4
             *     单大图    5
             *     单大图   无/其它
             */
            case "CT005"://专题
                if (!TextUtils.isEmpty(recommendType)) {
                    if ("1".equals(recommendType)) {
                        return ContentType.SPECIAL_IMG_NO;
                    } else if ("2".equals(recommendType)) {
                        return ContentType.SPECIAL_IMG_SMALL;
                    } else if ("3".equals(recommendType) || "4".equals(recommendType)) {
                        return ContentType.SPECIAL_IMG_MULTIPLE;
                    } else {
                        return ContentType.SPECIAL_IMG_BIG;
                    }
                } else {
                    return ContentType.SPECIAL_IMG_BIG;
                }
            case "2":
                return ContentType.HISTORY;
            case "3":
                return ContentType.BANNER_AND_HOT;
            case "4":
                return ContentType.RECOMMEND_VIDEO_TOP;
            case "5":
                return ContentType.BANNER_AND_TOPIC;
            case "6":
                return ContentType.FIRST_TIME;
            case "7":
                return ContentType.STUDY_ABROAD_BANNER;
            case "8":
                return ContentType.STUDY_ABROAD_PLATE;
            case "9":
                return ContentType.STUDY_ABROAD_MOOCS;
            case "10":
                return ContentType.POPULAR_CIRCLE;
            case "11":
                return ContentType.DISCOVER_BANNER;
            case "12":
                return ContentType.UGC;
            case "13":
                return ContentType.SPECIAL_IMG_SMALL;
            case "14":
                return ContentType.SEARCH_HAIKEHAO;
            case "15":
                return ContentType.SAFETY_REMINDER_LIST;
            case "16":
                return ContentType.BANNER_LIVE;
            case "17":
                return ContentType.RECOMMEND_AD;
            case "20":
                return ContentType.RECOMMEND_AD_ALI;
            case "18":
                return ContentType.HAICIRCLE_MYLIKE;
            case "19":
                return ContentType.SPEICAL_VIDEO;
            case "CT006":
                return ContentType.SEARCH_TOPIC;
            case "CT015":
                return ContentType.HOR_CIRCLE;
            case "CT017":
                return ContentType.LIVE;
            default:
                return ContentType.COMMON;

        }
    }

    /**
     * 内容详情类型
     *
     * @return
     */
    public int getContentDetailsType() {
        switch (StringUtil.setStrText(contentType)) {
            case "CT002"://图集
                return ContentDetailsType.ATLAS;
            case "CT004"://外链
                return ContentDetailsType.OUT_LINK;
            case "CT003"://视频
                return ContentDetailsType.VIDEO;
            case "CT007"://新鲜事
            case "CT008"://小视频
                return ContentDetailsType.UGC;
            case "CT005"://专题
                return ContentDetailsType.SPECIAL;
            case "CT017"://直播
                return ContentDetailsType.LIVE;
            default:
                return ContentDetailsType.NEWS;
        }
    }

    /**
     * 分割线类型
     */
    public int getDivideType() {
        switch (StringUtil.setStrText(contentType)) {
            case "CT007"://新鲜事
            case "CT008"://小视频
                return ContentType.UGC;
            case "13":
            case "CT005"://专题
                return ContentType.SPECIAL_IMG_BIG;
            case "2":
                return ContentType.HISTORY;
            case "3":
                return ContentType.BANNER_AND_HOT;
            case "4":
                return ContentType.RECOMMEND_VIDEO_TOP;
            case "5":
                return ContentType.BANNER_AND_TOPIC;
            case "6":
                return ContentType.FIRST_TIME;
            case "7":
                return ContentType.STUDY_ABROAD_BANNER;
            case "8":
                return ContentType.STUDY_ABROAD_PLATE;
            case "9":
                return ContentType.STUDY_ABROAD_MOOCS;
            case "10":
                return ContentType.POPULAR_CIRCLE;
            case "11":
                return ContentType.DISCOVER_BANNER;
            case "14":
                return ContentType.SEARCH_HAIKEHAO;
            default:
                return ContentType.COMMON;

        }
    }

    public String getDocType() {
        return docType;
    }

    public void setDocType(String docType) {
        this.docType = docType;
    }

    /**
     * 是否是专题
     *
     * @return
     */
    public boolean isSpecial() {
        return "CT005".equals(contentType);
    }

    /**
     * 是否是推荐页单小图专题样式
     *
     * @return
     */
    public boolean isRecommendSmallImgSpecial() {
        return isSpecial() && "2".equals(recommendType);
    }

    /**
     * 是否是推荐页无图专题样式
     *
     * @return
     */
    public boolean isRecommendNOImgSpecial() {
        return isSpecial() && "1".equals(recommendType);
    }

    public String getFreshType() {
        return freshType;
    }

    public void setFreshType(String freshType) {
        this.freshType = freshType;
    }

    public String getRelatedType() {
        return relatedType;
    }

    public void setRelatedType(String relatedType) {
        this.relatedType = relatedType;
    }

    public String getIsH5() {
        return isH5;
    }

    public void setIsH5(String isH5) {
        this.isH5 = isH5;
    }

    public String getRelatedMediaId() {
        return relatedMediaId;
    }

    public void setRelatedMediaId(String relatedMediaId) {
        this.relatedMediaId = relatedMediaId;
    }

    public String getRelatedMediaType() {
        return relatedMediaType;
    }

    public void setRelatedMediaType(String relatedMediaType) {
        this.relatedMediaType = relatedMediaType;
    }

    public String getKaTimes() {
        return kaTimes;
    }

    public void setKaTimes(String kaTimes) {
        this.kaTimes = kaTimes;
    }

    public String getKaTimeStamp() {
        return kaTimeStamp;
    }

    public void setKaTimeStamp(String kaTimeStamp) {
        this.kaTimeStamp = kaTimeStamp;
    }

    public String getRecommendType() {
        return recommendType;
    }

    public void setRecommendType(String recommendType) {
        this.recommendType = recommendType;
    }

    public List<BaseSearchBean> getSpecialList() {
        return specialList;
    }

    public void setSpecialList(List<BaseSearchBean> specialList) {
        this.specialList = specialList;
    }


    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getRelatedPgcId() {
        return relatedPgcId;
    }

    public void setRelatedPgcId(String relatedPgcId) {
        this.relatedPgcId = relatedPgcId;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getIsAuthor() {
        return isAuthor;
    }

    public void setIsAuthor(String isAuthor) {
        this.isAuthor = isAuthor;
    }

    public String getToMediaId() {
        return toMediaId;
    }

    public void setToMediaId(String toMediaId) {
        this.toMediaId = toMediaId;
    }

    public String getToPgcId() {
        return toPgcId;
    }

    public void setToPgcId(String toPgcId) {
        this.toPgcId = toPgcId;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getExecutiveEditor() {
        return executiveEditor;
    }

    public void setExecutiveEditor(String executiveEditor) {
        this.executiveEditor = executiveEditor;
    }

    public String getToMediaType() {
        return toMediaType;
    }

    public void setToMediaType(String toMediaType) {
        this.toMediaType = toMediaType;
    }

    public String getToMediaIsAuthor() {
        return toMediaIsAuthor;
    }

    public void setToMediaIsAuthor(String toMediaIsAuthor) {
        this.toMediaIsAuthor = toMediaIsAuthor;
    }

    public List<Channel> getColumn() {
        return column;
    }

    public void setColumn(List<Channel> column) {
        this.column = column;
    }

    /**
     * 是否是小视频
     *
     * @return
     */
    public boolean isSmallVideo() {
        return "CT008".equals(contentType);
    }

    public String getRelatedTitle() {
        return relatedTitle;
    }

    public void setRelatedTitle(String relatedTitle) {
        this.relatedTitle = relatedTitle;
    }

    public String getFollowType() {
        return followType;
    }

    public void setFollowType(String followType) {
        this.followType = followType;
    }


    public String getAnonymous() {
        return anonymous;
    }

    public void setAnonymous(String anonymous) {
        this.anonymous = anonymous;
    }

    public String getShareCount() {
        return shareCount;
    }

    public void setShareCount(String shareCount) {
        this.shareCount = shareCount;
    }

    public String getShortTitle() {
        return shortTitle;
    }

    public void setShortTitle(String shortTitle) {
        this.shortTitle = shortTitle;
    }

    public List<String> getChannel() {
        if (channel != null) {
            List<String> list = new ArrayList<>();
            for (Channel ch : channel) {
                list.add(ch.getId());
            }
            return list;
        }
        return null;
    }

    public void setChannel(List<String> channel) {
        if (channel != null) {
            if (this.channel == null) {
                this.channel = new ArrayList<>();
            }
            for (String s : channel) {
                Channel c = new Channel();
                c.setId(s);
                this.channel.add(c);
            }
        }
    }

    public void setChannelTitle(List<String> channel) {
        if (channel != null) {
            if (this.channel == null) {
                this.channel = new ArrayList<>();
            }
            for (String s : channel) {
                Channel c = new Channel();
                c.setTitle(s);
                this.channel.add(c);
            }
        }
    }

    public List<String> getChannelTitle() {
        if (channel != null) {
            List<String> list = new ArrayList<>();
            for (Channel ch : channel) {
                list.add(ch.getTitle());
            }
            return list;
        }
        return null;
    }


    public String getMediaIsIdentification() {
        return mediaIsIdentification;
    }

    public void setMediaIsIdentification(String mediaIsIdentification) {
        this.mediaIsIdentification = mediaIsIdentification;
    }

    public String getTemplateType() {
        return templateType;
    }

    public void setTemplateType(String templateType) {
        this.templateType = templateType;
    }

    public String getRelatedNewsId() {
        return relatedNewsId;
    }

    public String getRelatedId() {
        return relatedId;
    }

    public List<CommentListBean.DataBean> getCommentList() {
        return commentList;
    }

    public void setCommentList(List<CommentListBean.DataBean> commentList) {
        this.commentList = commentList;
    }

    public void setRelatedId(String relatedId) {
        this.relatedId = relatedId;
    }

    public void setRelatedNewsId(String relatedNewsId) {
        this.relatedNewsId = relatedNewsId;
    }

    public String getShowType() {
        return showType;
    }

    public void setShowType(String showType) {
        this.showType = showType;
    }

//    public List<Special> getSpecial() {
//        return special;
//    }
//
//    public void setSpecial(List<Special> special) {
//        this.special = special;
//    }


    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getOutlink() {
        return outLink;
    }

    public void setOutlink(String outLink) {
        this.outLink = outLink;
    }

    public String getRelatedCover() {
        return relatedCover;
    }

    public void setRelatedCover(String relatedCover) {
        this.relatedCover = relatedCover;
    }

    public String getCoverType() {
        return coverType;
    }

    public void setCoverType(String coverType) {
        this.coverType = coverType;
    }

    public String getMediaIcon() {
        return mediaIcon;
    }

    public void setMediaIcon(String mediaIcon) {
        this.mediaIcon = mediaIcon;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }

    public String getReleaseTimeStamp() {
        return releaseTimeStamp;
    }

    public void setReleaseTimeStamp(String releaseTimeStamp) {
        this.releaseTimeStamp = releaseTimeStamp;
    }

    public String getCreateTimeStamp() {
        return createTimeStamp;
    }

    public void setCreateTimeStamp(String createTimeStamp) {
        this.createTimeStamp = createTimeStamp;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getUpdateTimeStame() {
        return updateTimeStame;
    }

    public void setUpdateTimeStame(String updateTimeStame) {
        this.updateTimeStame = updateTimeStame;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }


    public List<String> getCover() {
        return cover;
    }

    public void setCover(List<String> cover) {
        this.cover = cover;
    }

    public List<RelatedNewsBean> getRelatedNews() {
        return relatedNews;
    }

    public void setRelatedNews(List<RelatedNewsBean> relatedNews) {
        this.relatedNews = relatedNews;
    }

    public List<BaseSearchBean> getBreakingList() {
        return breakingList;
    }

    public void setBreakingList(List<BaseSearchBean> breakingList) {
        this.breakingList = breakingList;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }


    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }


    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }


    public String getShareUrl() {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }


    public String getExp_id() {
        return exp_id;
    }

    public void setExp_id(String exp_id) {
        this.exp_id = exp_id;
    }

    public String getStrategy_id() {
        return strategy_id;
    }

    public void setStrategy_id(String strategy_id) {
        this.strategy_id = strategy_id;
    }

    public String getRetrieve_id() {
        return retrieve_id;
    }

    public void setRetrieve_id(String retrieve_id) {
        this.retrieve_id = retrieve_id;
    }

    public String getLog_id() {
        return log_id;
    }

    public void setLog_id(String log_id) {
        this.log_id = log_id;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }


    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRecommend_title() {
        return recommend_title;
    }

    public void setRecommend_title(String recommend_title) {
        this.recommend_title = recommend_title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public String getViewCount() {
        return viewCount;
    }

    public void setViewCount(String viewCount) {
        this.viewCount = viewCount;
    }

    public String getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(String commentCount) {
        this.commentCount = commentCount;
    }

    public String getContentCount() {
        return contentCount;
    }

    public void setContentCount(String contentCount) {
        this.contentCount = contentCount;
    }

    public String getUpCount() {
        return StringUtil.setIntText(upCount);
    }

    public void setUpCount(String upCount) {
        this.upCount = upCount;
    }

    public Boolean getUp() {
        return isUp;
    }

    public void setUp(Boolean up) {
        isUp = up;
    }

    public Boolean getCollect() {
        return isCollect;
    }

    public void setCollect(Boolean collect) {
        isCollect = collect;
    }

    public Boolean getBlack() {
        return isBlack;
    }

    public void setBlack(Boolean black) {
        isBlack = black;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getOsKey() {
        return osKey;
    }

    public void setOsKey(String osKey) {
        this.osKey = osKey;
    }


    public ExtBean getExt() {
        return ext;
    }

    public void setExt(ExtBean ext) {
        this.ext = ext;
    }

    public List<ImageListBean> getImgList() {
        return imageList;
    }

    public void setImgList(List<ImageListBean> imageList) {
        this.imageList = imageList;
    }

    public List<RelatedVoteBean> getVotes() {
        return votes;
    }

    public void setVotes(List<RelatedVoteBean> votes) {
        this.votes = votes;
    }

    public List<RelatedCircleBean> getRelatedCircle() {
        return relatedCircle;
    }

    public void setRelatedCircle(List<RelatedCircleBean> relatedCircle) {
        this.relatedCircle = relatedCircle;
    }

    public RelatedCircleBean getLikeCircle() {
        return likeCircle;
    }

    public void setLikeCircle(RelatedCircleBean likeCircle) {
        this.likeCircle = likeCircle;
    }

    public List<AtBean> getAt() {
        return at;
    }

    public void setAt(List<AtBean> at) {
        this.at = at;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public List<String> getImgs() {
        return imgs;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public List<String> getTag() {
        return tag;
    }

    public void setTag(List<String> tag) {
        this.tag = tag;
    }

    private AdContentBean adContentBean;
    private AdAliBean adAliContentBean;


    public String getDistrictCode() {
        return districtCode;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = districtCode;
    }

    public String getMediaGender() {
        return mediaGender;
    }

    public void setMediaGender(String mediaGender) {
        this.mediaGender = mediaGender;
    }

    public String getMediaSignature() {
        return mediaSignature;
    }

    public void setMediaSignature(String mediaSignature) {
        this.mediaSignature = mediaSignature;
    }

    public String getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getCopyrightlevel() {
        return copyrightlevel;
    }

    public void setCopyrightlevel(String copyrightlevel) {
        this.copyrightlevel = copyrightlevel;
    }

    public String getHasImg() {
        return hasImg;
    }

    public void setHasImg(String hasImg) {
        this.hasImg = hasImg;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getPgcId() {
        return pgcId;
    }

    public void setPgcId(String pgcId) {
        this.pgcId = pgcId;
    }

    public AdContentBean getAdContentBean() {
        return adContentBean;
    }

    public void setAdContentBean(AdContentBean adContentBean) {
        this.adContentBean = adContentBean;
    }

    public AdAliBean getAdAliContentBean() {
        return adAliContentBean;
    }

    public void setAdAliContentBean(AdAliBean adAliContentBean) {
        this.adAliContentBean = adAliContentBean;
    }

    public SearchHaikeHaoBean getSearchHaikeHaoBean() {
        return searchHaikeHaoBean;
    }

    public void setHaikeData(SearchHaikeHaoBean searchHaikeHaoBean) {
        this.searchHaikeHaoBean = searchHaikeHaoBean;
    }

    public boolean isExpand() {
        return isExpand;
    }

    public void setExpand(boolean expand) {
        isExpand = expand;
    }

    public List<VideoBean> getVideo() {
        return video;
    }

    public void setVideo(List<VideoBean> video) {
        this.video = video;
    }

    public AppAudioBean getAppAudioBean() {
        return appAudioBean;
    }

    public void setAppAudioBean(AppAudioBean appAudioBean) {
        this.appAudioBean = appAudioBean;
    }

    private boolean watch;

    public boolean isWatch() {
        return watch;
    }

    public void setWatch(boolean watch) {
        this.watch = watch;
    }

    private MediaInfoBean mediaInfo;

    public MediaInfoBean getMediaInfo() {
        return mediaInfo;
    }

    public void setMediaInfo(MediaInfoBean mediaInfoBean) {
        this.mediaInfo = mediaInfoBean;
    }

    public void setChildChannel(List<ChildChannelBean> childChannelData) {
        this.childChannelData = childChannelData;
    }

    public List<SecurityReminderBean.DataBean> getSecurityReminderlData() {
        return securityReminderlData;
    }

    public void setSecurityReminderlData(List<SecurityReminderBean.DataBean> securityReminderlData) {
        this.securityReminderlData = securityReminderlData;
    }

    public String getTixingUrl() {
        return tixingUrl;
    }

    public void setTixingUrl(String tixingUrl) {
        this.tixingUrl = tixingUrl;
    }

    public List<String> getProductCode() {
        return productCode;
    }

    public void setProductCode(List<String> productCode) {
        this.productCode = productCode;
    }

    public List<CategoryBean> getCategory() {
        return category;
    }

    public void setCategory(List<CategoryBean> category) {
        this.category = category;
    }

    public List<BaseSearchBean> getMoocs() {
        return moocs;
    }

    public void setMoocs(List<BaseSearchBean> moocs) {
        this.moocs = moocs;
    }


    public List<ChildChannelBean> getChildChannelData() {
        return childChannelData;
    }

    public List<CircleBean> getCircleBeanList() {
        return circleBeanList;
    }

    public void setCircleBeanList(List<CircleBean> circleBeanList) {
        this.circleBeanList = circleBeanList;
    }

    public TopCircleCardBean getTopCircleCardBean() {
        return topCircleCardBean;
    }

    public void setTopCircleCardBean(TopCircleCardBean topCircleCardBean) {
        this.topCircleCardBean = topCircleCardBean;
    }

    public Origin getOrigin() {
        return origin;
    }

    public void setOrigin(Origin origin) {
        this.origin = origin;
    }

    public void setFirstTime(List<FirstTimeBean.DataBean> firstTime) {
        this.firstTime = firstTime;
    }

    public List<FirstTimeBean.DataBean> getFirstTime() {
        return firstTime;
    }

    public void isShareContent(boolean isShareContent) {
        this.isShareContent = isShareContent;
    }

    public Boolean getIsShareContent() {
        return isShareContent;
    }


    public static class RelatedCircleBean implements Serializable {
        /**
         * id : 1
         * title : 圈子1
         * cover : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
         */

        private String id;
        private String title;
        private String cover;
        private String icon;

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getCover() {
            return cover;
        }

        public void setCover(String cover) {
            this.cover = cover;
        }
    }

    public static class RelatedVoteBean implements Serializable {

        private String id;
        private String title;
        private String coverUr;
        private String contentUrl;
        private Long endDate = 0l;
        private String icon;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getCoverUr() {
            return coverUr;
        }

        public void setCoverUr(String coverUr) {
            this.coverUr = coverUr;
        }

        public String getContentUrl() {
            return contentUrl;
        }

        public void setContentUrl(String contentUrl) {
            this.contentUrl = contentUrl;
        }

        public Long getEndDate() {
            if (endDate != null && endDate > 0) {
                return endDate * 1000;
            } else {
                return 0l;
            }
        }

        public void setEndDate(Long endDate) {
            this.endDate = endDate;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }
    }

    public static class RelatedTopicBean implements Serializable {
        /**
         * cover : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
         * id : 1
         * title : 话题1
         * <p>
         * ---------冬贺提的bug，发现这里cover是集合，改了--又问了付轩，该是字符串
         */

        private String cover;
        private String id;
        private String title;

        public String getCover() {
            return cover;
        }

        public void setCover(String cover) {
            this.cover = cover;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }


    public static class Special {
        private String cover;
        private String id;
        private String title;

        public String getCover() {
            return cover;
        }

        public void setCover(String cover) {
            this.cover = cover;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }

    public static class MediaInfoBean {
        private String name;
        private String icon;
        private String cover;
        private int status;
        private String describe;
        private String sex;
        private String address;
        private String country;
        private String province;
        private String city;
        private String email;
        private String longitude;
        private String latitude;
        private int media_id;
        private int source_type;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getCover() {
            return cover;
        }

        public void setCover(String cover) {
            this.cover = cover;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getDescribe() {
            return describe;
        }

        public void setDescribe(String describe) {
            this.describe = describe;
        }

        public String getSex() {
            return sex;
        }

        public void setSex(String sex) {
            this.sex = sex;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }


        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getLongitude() {
            return longitude;
        }

        public void setLongitude(String longitude) {
            this.longitude = longitude;
        }

        public String getLatitude() {
            return latitude;
        }

        public void setLatitude(String latitude) {
            this.latitude = latitude;
        }

        public int getMedia_id() {
            return media_id;
        }

        public void setMedia_id(int media_id) {
            this.media_id = media_id;
        }


        public int getSource_type() {
            return source_type;
        }

        public void setSource_type(int source_type) {
            this.source_type = source_type;
        }


    }

    public static class ExtBean implements Serializable {

        private String video_task_id;

        public String getVideo_task_id() {
            return video_task_id;
        }

        public void setVideo_task_id(String video_task_id) {
            this.video_task_id = video_task_id;
        }
    }

    public static class Channel implements Serializable {
        private String id;
        private String title;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }

    public static class ImageListBean implements Serializable {
        /**
         * sort : 1
         * url : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
         */

        private String sort;
        private String url;
        private String desc;

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public String getSort() {
            return sort;
        }

        public void setSort(String sort) {
            this.sort = sort;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    public static class RelatedNewsBean implements WrapContent, Serializable {
        /**
         * contentCode : null
         * originMediaName : null
         * icon : ["https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"]
         * originMediaId : null
         * id : null
         * title : 图文1
         * mediaId : null
         * contentType : CT001
         * mediaName : null
         */

        private String contentCode;
        private String originMediaName;
        private List<String> cover;
        private String originMediaId;
        private String id;
        private String title;
        private String mediaId;
        private String contentType;
        private String mediaName;
        private String outLink;
        private String summary;

        public String getContentCode() {
            return contentCode;
        }

        public void setContentCode(String contentCode) {
            this.contentCode = contentCode;
        }

        public String getOriginMediaName() {
            return originMediaName;
        }

        public void setOriginMediaName(String originMediaName) {
            this.originMediaName = originMediaName;
        }

        public List<String> getCover() {
            return cover;
        }

        public void setCover(List<String> cover) {
            this.cover = cover;
        }

        public String getOriginMediaId() {
            return originMediaId;
        }

        public void setOriginMediaId(String originMediaId) {
            this.originMediaId = originMediaId;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getContentType() {
            return contentType;
        }

        public void setContentType(String contentType) {
            this.contentType = contentType;
        }

        public String getMediaName() {
            return mediaName;
        }

        public void setMediaName(String mediaName) {
            this.mediaName = mediaName;
        }

        public String getOutLink() {
            return outLink;
        }

        public void setOutLink(String outLink) {
            this.outLink = outLink;
        }

        public String getSummary() {
            return summary;
        }

        public void setSummary(String summary) {
            this.summary = summary;
        }
    }

    public static class SpecialBean {
    }

    public static class Origin implements Serializable {

        private String pgcId;  //付轩--转载的来源，肯定是pgc
        private String mediaName;
        private String mediaIcon;
        private String mediaQualificationType;
        private String mediaIsIdentification;   //1是已认证只有pgc并且认证通过的才展示大V mediaIsIdentification ------ pgc是否认证  1是已认证 0未认证
        private String mediaIsPartner;

        public String getPgcId() {
            return pgcId;
        }

        public void setPgcId(String pgcId) {
            this.pgcId = pgcId;
        }

        public String getMediaName() {
            return mediaName;
        }

        public void setMediaName(String mediaName) {
            this.mediaName = mediaName;
        }

        public String getMediaIcon() {
            return mediaIcon;
        }

        public void setMediaIcon(String mediaIcon) {
            this.mediaIcon = mediaIcon;
        }

        public String getMediaQualificationType() {
            return mediaQualificationType;
        }

        public void setMediaQualificationType(String mediaQualificationType) {
            this.mediaQualificationType = mediaQualificationType;
        }

        public String getMediaIsIdentification() {
            return mediaIsIdentification;
        }

        public void setMediaIsIdentification(String mediaIsIdentification) {
            this.mediaIsIdentification = mediaIsIdentification;
        }

        public String getMediaIsPartner() {
            return mediaIsPartner;
        }

        public void setMediaIsPartner(String mediaIsPartner) {
            this.mediaIsPartner = mediaIsPartner;
        }
    }

    public String getIsOriginal() {
        return isOriginal;
    }

    public void setIsOriginal(String isOriginal) {
        this.isOriginal = isOriginal;
    }

    public RecommendInfo getRecommendInfo() {
        return recommendInfo;
    }

    public void setRecommendInfo(RecommendInfo recommendInfo) {
        this.recommendInfo = recommendInfo;
    }

    public String getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(String isDelete) {
        this.isDelete = isDelete;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BaseSearchBean)) return false;
        BaseSearchBean baseSearchBean = (BaseSearchBean) o;
        return id == baseSearchBean.id;
    }

    @Override
    public String toString() {
        return "BaseSearchBean{" +
                "mediaName='" + mediaName + '\'' +
                ", mediaGender='" + mediaGender + '\'' +
                ", mediaIcon='" + mediaIcon + '\'' +
                ", mediaSignature='" + mediaSignature + '\'' +
                ", mediaId='" + mediaId + '\'' +
                ", pgcId='" + pgcId + '\'' +
                ", ext=" + ext +
                ", mediaType='" + mediaType + '\'' +
                ", mediaIsIdentification='" + mediaIsIdentification + '\'' +
                ", country='" + country + '\'' +
                ", districtCode='" + districtCode + '\'' +
                ", city='" + city + '\'' +
                ", province='" + province + '\'' +
                ", countryCode='" + countryCode + '\'' +
                ", address='" + address + '\'' +
                ", district='" + district + '\'' +
                ", longitude='" + longitude + '\'' +
                ", latitude='" + latitude + '\'' +
                ", releaseTime='" + releaseTime + '\'' +
                ", releaseTimeStamp='" + releaseTimeStamp + '\'' +
                ", auditStatus='" + auditStatus + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", cover=" + cover +
                ", relatedTopic=" + relatedTopic +
                ", id='" + id + '\'' +
                ", summary='" + summary + '\'' +
                ", createTime='" + createTime + '\'' +
                ", createTimeStamp='" + createTimeStamp + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", updateTimeStame='" + updateTimeStame + '\'' +
                ", sortOrder='" + sortOrder + '\'' +
                ", priority='" + priority + '\'' +
                ", creator='" + creator + '\'' +
                ", tags='" + tags + '\'' +
                ", score='" + score + '\'' +
                ", status='" + status + '\'' +
                ", copyrightlevel='" + copyrightlevel + '\'' +
                ", viewCount='" + viewCount + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", osKey='" + osKey + '\'' +
                ", hasImg='" + hasImg + '\'' +
                ", shareUrl='" + shareUrl + '\'' +
                ", imageList=" + imageList +
                ", relatedCircle=" + relatedCircle +
                ", at=" + at +
                ", imgs=" + imgs +
                ", tag=" + tag +
                ", relatedTitle='" + relatedTitle + '\'' +
                ", anonymous='" + anonymous + '\'' +
                ", relatedCover='" + relatedCover + '\'' +
                ", coverType='" + coverType + '\'' +
                ", showType='" + showType + '\'' +
                ", relatedNews=" + relatedNews +
                ", breakingList=" + breakingList +
                ", isH5='" + isH5 + '\'' +
                ", parentId='" + parentId + '\'' +
                ", isAuthor='" + isAuthor + '\'' +
                ", toMediaId='" + toMediaId + '\'' +
                ", toPgcId='" + toPgcId + '\'' +
                ", toMediaType='" + toMediaType + '\'' +
                ", toMediaIsAuthor='" + toMediaIsAuthor + '\'' +
                ", contentType='" + contentType + '\'' +
                ", isExpand=" + isExpand +
                ", firstTime=" + firstTime +
                ", moocs=" + moocs +
                ", outlink='" + outLink + '\'' +
                ", relatedNewsId='" + relatedNewsId + '\'' +
                ", relatedId='" + relatedId + '\'' +
                ", shortTitle='" + shortTitle + '\'' +
                ", channel=" + channel +
                ", childChannelData=" + childChannelData +
                ", tixingUrl=" + tixingUrl +
                ", securityReminderlData=" + securityReminderlData +
                ", circleBeanList=" + circleBeanList +
                ", commentList=" + commentList +
                ", origin=" + origin +
                ", docType='" + docType + '\'' +
                ", video=" + video +
                ", playCount='" + playCount + '\'' +
                ", upCount='" + upCount + '\'' +
                ", commentCount='" + commentCount + '\'' +
                ", collectCount='" + collectCount + '\'' +
                ", shareCount='" + shareCount + '\'' +
                ", isUp=" + isUp +
                ", isCollect=" + isCollect +
                ", isBlack=" + isBlack +
                ", followType='" + followType + '\'' +
                ", selected=" + selected +
                ", exp_id='" + exp_id + '\'' +
                ", strategy_id='" + strategy_id + '\'' +
                ", retrieve_id='" + retrieve_id + '\'' +
                ", log_id='" + log_id + '\'' +
                ", sensorType='" + sensorType + '\'' +
                ", isChecked=" + isChecked +
                ", adContentBean=" + adContentBean +
                ", watch=" + watch +
                ", mediaInfo=" + mediaInfo +
                '}';
    }

}
