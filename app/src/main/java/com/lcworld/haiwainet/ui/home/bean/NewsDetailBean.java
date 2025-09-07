package com.lcworld.haiwainet.ui.home.bean;

import com.google.gson.annotations.JsonAdapter;
import com.lcworld.haiwainet.framework.gson.IllegalJsonDeserializer;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by 李振强 on 2018/11/15.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
@JsonAdapter(IllegalJsonDeserializer.class)
public class NewsDetailBean {


    /**
     * newsId : 1064054762953834498
     * newsCode : 1064054762953834498
     * title : 欧盟警告英国：延迟脱欧需额外支付100亿英镑
     * shortTitle : null
     * summary : null
     * contentType : 1
     * shareUrl : http://news.haiwainet.cn/n/2018/1115/c3541083-31437659.html
     * outLink : null
     * author : 海外网
     * editor : 海外网
     * releaseTime : 2018-11-18 15:16:39
     * priority : 1
     * createTime : 2018-11-18 15:16:39
     * lastModifyTime : 2018-11-18 15:16:39
     * longitude :
     * latitude : null
     * countryCode : 70102
     * auditstatus : 2
     * showType : 1
     * location : 布鲁塞尔
     * snsOrginId : 0
     * hiddenMap : 1
     * recommendBit : null
     * flowId : 1
     * status : 1
     * comments : null
     * contentId : 386
     * content : 英国的脱欧计划再次遭到了来自欧盟的打击!当地时间11月17日晚，欧盟警告英国延迟脱欧需要额外支付约100亿英镑。经过一年多的拉锯谈判，欧盟14日宣布与英国达成脱欧协议，允许英国延长脱欧过渡期。而据英国《卫报》17日报道，英国首相特雷莎•梅上月告知欧盟领导人她可能需要再多“几个月”的时间达成英国与欧盟的贸易协议。欧盟认为，贸易协议基于欧盟的经济体系，过渡期要延长至少要晚一年。17日晚，欧盟明确表示英国若延迟一年脱欧，需要在390亿英镑的“脱欧分手费”的基础上再向欧盟支付100亿英镑。
     * originUrl : string
     * categoryId : 1
     * columnList : []
     * shoulderTitle : null
     * viceTitle : ”
     * keyWord : 欧盟,脱欧,英国
     * extend : 扩展字段
     * templateCode : 1
     * columnCode : null
     * columnName : null
     * nodeType : null
     * origin : {"sourceName":"1","sourceCode":"海外网"}
     * imgList : []
     * relationNewsList : []
     * atlasList : []
     * videoUrl : null
     * videoSize : null
     * videoDesc : null
     */

    private String newsId;                       //新闻id
    private String newsCode;                     //新闻id
    private String title;                        //新闻的标题
    private Object shortTitle;
    private String summary;                      //摘要
    private int contentType=0;                     // 1、2 图文 3 图集 5 视频 8 外链
    private String shareUrl;                     //分享链接
    private String outLink;                      //外链
    /**
     * 发稿人:  userId
     * 作者:  author
     * 责编:  executiveEditor
     */
    private String userId;
    private String author;                       //作者
    private String executiveEditor;


    private String countryCodeTwo;



    private String editor;
    private String releaseTime;                  //发布时间
    private String createTime;                   //创建时间
    private String lastModifyTime;               //上次修改时间
    private double longitude;                    //经度
    private double latitude;                     //纬度
    private int countryCode;
    private int showType;
    private String location;                     //位置
    private int snsOrginId;
    private int hiddenMap;                       //是否显示地图，0不显示，1显示
    private Object recommendBit;
    private int flowId;
    private int status;
    private int comments;
    private String contentId;
    private String content;                     //新闻内容
    private String originUrl;
    private String categoryId;
    private String shoulderTitle;
    private String viceTitle;
    private String keyWord;                     //关键字
    private String extend;
    private Object columnCode;
    private Object columnName;
    private Object nodeType;
    private OriginBean origin;                  //新闻来源
    private String videoUrl;                    //视频
    private String videoLength;            //视频长度
    private String videoDesc;                   //视频描述
    private String mediaId;
    private int collectionFlag;

    private ArrayList<String> channelId=new ArrayList<>();    //频道内容集合---如果为空，默认推荐

    private List<MaterialBean> imgList;               //分享的缩略图url
    private List<NewsInfoBean> relationNewsIndex;           //相关新闻列表
    private List<MaterialBean> atlasList;                  //图集
    private List<TopicsBean> snsTopicList;
    private Integer sourceType = 0;    //1：系统，2：ugc  个人，3:pgc  海客号，4：后台CMS
    private String mediaDescribe;
    private String mediaName;
    private String mediaIcon;
    private int careStatus;
    private String strContent;
    private String videoPlayCount;
    private String sensorType;

    public String getCountryCodeTwo() {
        return countryCodeTwo;
    }

    public void setCountryCodeTwo(String countryCodeTwo) {
        this.countryCodeTwo = countryCodeTwo;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getExecutiveEditor() {
        return executiveEditor;
    }

    public void setExecutiveEditor(String executiveEditor) {
        this.executiveEditor = executiveEditor;
    }

    public String getVideoLength() {
        return videoLength;
    }

    public void setVideoLength(String videoLength) {
        this.videoLength = videoLength;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public ArrayList<String> getChannelId() {
        return channelId;
    }

    public void setChannelId(ArrayList<String> channel) {
        this.channelId = channel;
    }

    public String getVideoPlayCount() {
        return videoPlayCount;
    }

    public void setVideoPlayCount(String videoPlayCount) {
        this.videoPlayCount = videoPlayCount;
    }

    public String getStrContent() {
        return strContent;
    }

    public void setStrContent(String strContent) {
        this.strContent = strContent;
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

    public int getCareStatus() {
        return careStatus;
    }

    public void setCareStatus(int careStatus) {
        this.careStatus = careStatus;
    }

    public String getMediaDescribe() {
        return mediaDescribe;
    }

    public void setMediaDescribe(String mediaDescribe) {
        this.mediaDescribe = mediaDescribe;
    }

    public Integer getSourceType() {
        return sourceType;
    }

    public void setSourceType(Integer sourceType) {
        this.sourceType = sourceType;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public List<NewsInfoBean> getRelationNewsIndex() {
        return relationNewsIndex;
    }

    public void setRelationNewsIndex(List<NewsInfoBean> relationNewsIndex) {
        this.relationNewsIndex = relationNewsIndex;
    }

    public List<TopicsBean> getFreshnewsList() {
        return freshnewsList;
    }

    public void setFreshnewsList(List<TopicsBean> freshnewsList) {
        this.freshnewsList = freshnewsList;
    }

    private List<TopicsBean> freshnewsList;

    public List<TopicsBean> getSnsTopicList() {
        return snsTopicList;
    }

    public void setSnsTopicList(List<TopicsBean> snsTopicList) {
        this.snsTopicList = snsTopicList;
    }


    public int getCollectionFlag() {
        return collectionFlag;
    }

    public void setCollectionFlag(int collectionFlag) {
        this.collectionFlag = collectionFlag;
    }

    public String getNewsId() {
        return newsId;
    }

    public void setNewsId(String newsId) {
        this.newsId = newsId;
    }

    public String getNewsCode() {
        return newsCode;
    }

    public void setNewsCode(String newsCode) {
        this.newsCode = newsCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Object getShortTitle() {
        return shortTitle;
    }

    public void setShortTitle(Object shortTitle) {
        this.shortTitle = shortTitle;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getContentType() {
        return contentType;
    }

    public void setContentType(int contentType) {
        this.contentType = contentType;
    }

    public String getShareUrl() {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public String getOutLink() {
        return outLink;
    }

    public void setOutLink(String outLink) {
        this.outLink = outLink;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getEditor() {
        return editor;
    }

    public void setEditor(String editor) {
        this.editor = editor;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }


    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getLastModifyTime() {
        return lastModifyTime;
    }

    public void setLastModifyTime(String lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public int getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(int countryCode) {
        this.countryCode = countryCode;
    }


    public int getShowType() {
        return showType;
    }

    public void setShowType(int showType) {
        this.showType = showType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getSnsOrginId() {
        return snsOrginId;
    }

    public void setSnsOrginId(int snsOrginId) {
        this.snsOrginId = snsOrginId;
    }

    public int getHiddenMap() {
        return hiddenMap;
    }

    public void setHiddenMap(int hiddenMap) {
        this.hiddenMap = hiddenMap;
    }

    public Object getRecommendBit() {
        return recommendBit;
    }

    public void setRecommendBit(Object recommendBit) {
        this.recommendBit = recommendBit;
    }

    public int getFlowId() {
        return flowId;
    }

    public void setFlowId(int flowId) {
        this.flowId = flowId;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getComments() {
        return comments;
    }

    public void setComments(int comments) {
        this.comments = comments;
    }

    public String getContentId() {
        return contentId;
    }

    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getOriginUrl() {
        return originUrl;
    }

    public void setOriginUrl(String originUrl) {
        this.originUrl = originUrl;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getShoulderTitle() {
        return shoulderTitle;
    }

    public void setShoulderTitle(String shoulderTitle) {
        this.shoulderTitle = shoulderTitle;
    }

    public String getViceTitle() {
        return viceTitle;
    }

    public void setViceTitle(String viceTitle) {
        this.viceTitle = viceTitle;
    }

    public String getKeyWord() {
        return keyWord;
    }

    public void setKeyWord(String keyWord) {
        this.keyWord = keyWord;
    }

    public String getExtend() {
        return extend;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }


    public Object getColumnCode() {
        return columnCode;
    }

    public void setColumnCode(Object columnCode) {
        this.columnCode = columnCode;
    }

    public Object getColumnName() {
        return columnName;
    }

    public void setColumnName(Object columnName) {
        this.columnName = columnName;
    }

    public Object getNodeType() {
        return nodeType;
    }

    public void setNodeType(Object nodeType) {
        this.nodeType = nodeType;
    }

    public OriginBean getOrigin() {
        return origin;
    }

    public void setOrigin(OriginBean origin) {
        this.origin = origin;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }


    public String getVideoDesc() {
        return videoDesc;
    }

    public void setVideoDesc(String videoDesc) {
        this.videoDesc = videoDesc;
    }


    public List<MaterialBean> getImgList() {
        return imgList;
    }

    public void setImgList(List<MaterialBean> imgList) {
        this.imgList = imgList;
    }

    public List<NewsInfoBean> getrelationNewsIndex() {
        return relationNewsIndex;
    }

    public void setrelationNewsIndex(List<NewsInfoBean> relationNewsIndex) {
        this.relationNewsIndex = relationNewsIndex;
    }

    public List<MaterialBean> getAtlasList() {
        return atlasList;
    }

    public void setAtlasList(List<MaterialBean> atlasList) {
        this.atlasList = atlasList;
    }

    public static class OriginBean {
        /**
         * sourceName : 1
         * sourceCode : 海外网
         */
        private String icon;
        private String sourceName;
        private String sourceCode;

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getSourceName() {
            return sourceName;
        }

        public void setSourceName(String sourceName) {
            this.sourceName = sourceName;
        }

        public String getSourceCode() {
            return sourceCode;
        }

        public void setSourceCode(String sourceCode) {
            this.sourceCode = sourceCode;
        }
    }

    public static class MaterialBean {

        /**
         * id : 682
         * newsCode : 1064060969827491841
         * materialType : 2
         * materialUrl : http://192.168.12.201/e9cbcd49-9dd7-4cc3-a5bd-85e1cd23a572.jpeg
         * materialSize : null
         * materialDesc : null
         * sort : 1
         * status : 1
         */

        private int id;
        private String newsCode;
        private int materialType;
        private String materialUrl;
        private String materialDesc;
        private int sort;
        private int status;
        private String materialSize;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getNewsCode() {
            return newsCode;
        }

        public void setNewsCode(String newsCode) {
            this.newsCode = newsCode;
        }

        public int getMaterialType() {
            return materialType;
        }

        public void setMaterialType(int materialType) {
            this.materialType = materialType;
        }

        public String getMaterialUrl() {
            return materialUrl;
        }

        public void setMaterialUrl(String materialUrl) {
            this.materialUrl = materialUrl;
        }

        public String getMaterialSize() {
            return materialSize;
        }

        public void setMaterialSize(String materialSize) {
            this.materialSize = materialSize;
        }

        public String getMaterialDesc() {
            return materialDesc;
        }

        public void setMaterialDesc(String materialDesc) {
            this.materialDesc = materialDesc;
        }

        public int getSort() {
            return sort;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }
    }

    public class EventIndexBean {

        /**
         * id : 2
         * type : null
         * sourceName : null
         * title : 9.11突发事件 杨建巍1222
         * description : 美国总统克林顿发表声明，谴责9.11恐怖袭击
         * priority : null
         * showType : 4
         * shareUrl :
         * startTime : null
         * endTime : null
         * eventLastTime : null
         * trackPathUrl : http://192.168.12.201/87a5bcfe-c4b8-4298-aad8-ef7fc5758646.png
         * startLocation : null
         * endLocation : null
         * careStatus : 0
         * videoPlayCount : 0
         * videoLength : 0
         * commentCount : 0
         * likeCount : 0
         * imgClickCount : 0
         */

        private int id;
        private Object type;
        private Object sourceName;
        private String title;
        private String description;
        private Object priority;
        private int showType;
        private String shareUrl;
        private Object startTime;
        private Object endTime;
        private Object eventLastTime;
        private String trackPathUrl;
        private Object startLocation;
        private Object endLocation;
        private int careStatus;
        private int videoPlayCount;
        private String videoLength;
        private int commentCount;
        private int likeCount;
        private int imgClickCount;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public Object getType() {
            return type;
        }

        public void setType(Object type) {
            this.type = type;
        }

        public Object getSourceName() {
            return sourceName;
        }

        public void setSourceName(Object sourceName) {
            this.sourceName = sourceName;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public Object getPriority() {
            return priority;
        }

        public void setPriority(Object priority) {
            this.priority = priority;
        }

        public int getShowType() {
            return showType;
        }

        public void setShowType(int showType) {
            this.showType = showType;
        }

        public String getShareUrl() {
            return shareUrl;
        }

        public void setShareUrl(String shareUrl) {
            this.shareUrl = shareUrl;
        }

        public Object getStartTime() {
            return startTime;
        }

        public void setStartTime(Object startTime) {
            this.startTime = startTime;
        }

        public Object getEndTime() {
            return endTime;
        }

        public void setEndTime(Object endTime) {
            this.endTime = endTime;
        }

        public Object getEventLastTime() {
            return eventLastTime;
        }

        public void setEventLastTime(Object eventLastTime) {
            this.eventLastTime = eventLastTime;
        }

        public String getTrackPathUrl() {
            return trackPathUrl;
        }

        public void setTrackPathUrl(String trackPathUrl) {
            this.trackPathUrl = trackPathUrl;
        }

        public Object getStartLocation() {
            return startLocation;
        }

        public void setStartLocation(Object startLocation) {
            this.startLocation = startLocation;
        }

        public Object getEndLocation() {
            return endLocation;
        }

        public void setEndLocation(Object endLocation) {
            this.endLocation = endLocation;
        }

        public int getCareStatus() {
            return careStatus;
        }

        public void setCareStatus(int careStatus) {
            this.careStatus = careStatus;
        }

        public int getVideoPlayCount() {
            return videoPlayCount;
        }

        public void setVideoPlayCount(int videoPlayCount) {
            this.videoPlayCount = videoPlayCount;
        }

        public String getVideoLength() {
            return videoLength;
        }

        public void setVideoLength(String videoLength) {
            this.videoLength = videoLength;
        }

        public int getCommentCount() {
            return commentCount;
        }

        public void setCommentCount(int commentCount) {
            this.commentCount = commentCount;
        }

        public int getLikeCount() {
            return likeCount;
        }

        public void setLikeCount(int likeCount) {
            this.likeCount = likeCount;
        }

        public int getImgClickCount() {
            return imgClickCount;
        }

        public void setImgClickCount(int imgClickCount) {
            this.imgClickCount = imgClickCount;
        }
    }
}
