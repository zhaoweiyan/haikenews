package com.lcworld.haiwainet.ui.nearby.bean;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.SerializedName;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.CategoryBean;

import java.io.Serializable;
import java.util.List;

/**
 * Created by zhao
 */
public class TopicsBean implements Parcelable, WrapContent, Serializable {
    /**
     * 新鲜事id
     */
    private String freshnewsId;

    /**
     * 新鲜事类型 0新鲜事 1爆料 2小视频
     */
    private int freshnewsType;

    private String userId;

    private String mediaId;

    /**
     * 话题id
     */
    private String topicId;

    /**
     * 话题名称
     */
    private String topicName;

    private boolean map;

    /**
     * 新鲜事内容
     */
    private String content;

    /**
     * 关联新闻id
     */
    private String relatednewsId;

    /**
     * 关联新闻标题
     */
    private String relatednewsTitle;

    /**
     * 关联新闻缩略图Url
     */
    private String relatednewsUrl;


    /**
     * 是否匿名 1匿名 2不匿名
     */
    private String anonymous;

    /**
     * 是否公开 1公开 2不公开
     */
    private String isPublic;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 详细地址
     */
    private String detailedAddress;

    /**
     * 设备imei号
     */
    private String imeiNo;

    /**
     * 是否是管理员设为爆料 0否 1是
     */
    private String isAdminSet;


    /**
     * 图片外键
     */
    private String fileId;

    /**
     * 审核人
     */
    private String auditor;

    /**
     * 审核意见
     */
    private String auditMsg;


    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 最后修改时间
     */
    private String lastModifyTime;

    /**
     * 点赞数
     */
    private int upNum = 0;

    /**
     * 评论数
     */
    private int commentNum = 0;

    /**
     * 距离
     */
    private String distance;

    /**
     * 性别
     */
    private String sex;

    /**
     * 头像
     */
    private String icon;

    /**
     * 昵称
     */
    private String name;

    /**
     * 图片url
     */
    private String url;

    /**
     * 是否点赞
     */
    private String up;

    /**
     * 关注类型: 0无关注 1关注对方 2互相关注
     */
    private String concernType;

    /**
     * 图片列表
     */
    private List<String> fileList;
    private String exp_id;
    private String strategy_id;
    private String retrieve_id;
    private String log_id;
    private String sensorType;
    private List<CategoryBean> category;
    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public List<CategoryBean> getCategory() {
        return category;
    }

    public void setCategory(List<CategoryBean> category) {
        this.category = category;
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

    //小视频相关字段
    private String index;//2新鲜事4短视频
    private Media media;
    private String title;
    public Video video;
    private String summary;
    private List<String> imgs;
    private int comment_count;
    private int up_count;
    private int view_count;
    private String id;
    private boolean user_is_up;

    public boolean isUser_is_up() {
        return user_is_up;
    }

    public void setUser_is_up(boolean user_is_up) {
        this.user_is_up = user_is_up;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getView_count() {
        return view_count;
    }

    public void setView_count(int view_count) {
        this.view_count = view_count;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getUp_count() {
        return up_count;
    }

    public void setUp_count(int up_count) {
        this.up_count = up_count;
    }


    public int getComment_count() {
        return comment_count;
    }

    public void setComment_count(int comment_count) {
        this.comment_count = comment_count;
    }


    public List<String> getImgs() {
        return imgs;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }


    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }


    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }


    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }


    public Media getMedia() {
        return media;
    }

    public void setMedia(Media media) {
        this.media = media;
    }


    /**
     * 小视频URL
     */
    private String videoUrl;

    /**
     * 小视频时长
     */
    private String videoTime;

    /**
     * 小视频缩略图
     */
    private String videoImgUrl;

    /**
     * 小视频描述
     */
    private String videoMsg;

    /**
     * 小视频播放次数
     */
    private String videoCount;

    private String showType;

    private String contentType;

    private String relatednewsType;

    private String priority;
    @SerializedName(value = "sourceType", alternate = {"source_type"})
    private Integer sourceType = 2;  //来源 1系统 2 ugc 3 pgc 4 后台
    private String status;

    private String releaseTime;

    private String countryCode;

    private String describes;

    private String siteId;

    private String auditStatus;

//    private GeolocationBean geolocation;

    public String getFreshnewsId() {
        return freshnewsId;
    }

    public void setFreshnewsId(String freshnewsId) {
        this.freshnewsId = freshnewsId;
    }

    public String getRelatednewsTitle() {
        return relatednewsTitle;
    }

    public void setRelatednewsTitle(String relatednewsTitle) {
        this.relatednewsTitle = relatednewsTitle;
    }

    public String getAuditMsg() {
        return auditMsg;
    }

    public void setAuditMsg(String auditMsg) {
        this.auditMsg = auditMsg;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getShowType() {
        return showType;
    }

    public void setShowType(String showType) {
        this.showType = showType;
    }

    public String getUp() {
        return up;
    }

    public void setUp(String up) {
        this.up = up;
    }

    public String getVideoTime() {
        return videoTime;
    }

    public void setVideoTime(String videoTime) {
        this.videoTime = videoTime;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getRelatednewsType() {
        return relatednewsType;
    }

    public void setRelatednewsType(String relatednewsType) {
        this.relatednewsType = relatednewsType;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public int getFreshnewsType() {
        return freshnewsType;
    }

    public void setFreshnewsType(int freshnewsType) {
        this.freshnewsType = freshnewsType;
    }

    public String getConcernType() {
        return concernType;
    }

    public void setConcernType(String concernType) {
        this.concernType = concernType;
    }

    public String getVideoMsg() {
        return videoMsg;
    }

    public void setVideoMsg(String videoMsg) {
        this.videoMsg = videoMsg;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getIsAdminSet() {
        return isAdminSet;
    }

    public void setIsAdminSet(String isAdminSet) {
        this.isAdminSet = isAdminSet;
    }

    public int getCommentNum() {
        return commentNum;
    }

    public void setCommentNum(int commentNum) {
        this.commentNum = commentNum;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public Integer getSourceType() {
        return sourceType;
    }

    public void setSourceType(Integer sourceType) {
        this.sourceType = sourceType;
    }

    public String getVideoImgUrl() {
        return videoImgUrl;
    }

    public void setVideoImgUrl(String videoImgUrl) {
        this.videoImgUrl = videoImgUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRelatednewsId() {
        return relatednewsId;
    }

    public void setRelatednewsId(String relatednewsId) {
        this.relatednewsId = relatednewsId;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getRelatednewsUrl() {
        return relatednewsUrl;
    }

    public void setRelatednewsUrl(String relatednewsUrl) {
        this.relatednewsUrl = relatednewsUrl;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getUpNum() {
        return upNum;
    }

    public void setUpNum(int upNum) {
        this.upNum = upNum;
    }

    public String getVideoCount() {
        return videoCount;
    }

    public void setVideoCount(String videoCount) {
        this.videoCount = videoCount;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getDetailedAddress() {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }

    public String getIsPublic() {
        return isPublic;
    }

    public void setIsPublic(String isPublic) {
        this.isPublic = isPublic;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getAuditor() {
        return auditor;
    }

    public void setAuditor(String auditor) {
        this.auditor = auditor;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDescribes() {
        return describes;
    }

    public void setDescribes(String describes) {
        this.describes = describes;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getImeiNo() {
        return imeiNo;
    }

    public void setImeiNo(String imeiNo) {
        this.imeiNo = imeiNo;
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

    public String getTopicName() {
        if (topicName != null) {
            String[] split = topicName.split("@");
            return split[0];
        }
        return topicName;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public boolean isMap() {
        if (topicName != null) {
            String[] split = topicName.split("@");
            if (split.length > 1) {
                return true;
            }
        }
        return map;
    }

    public void setMap(boolean map) {
        this.map = map;
    }

    public String getSiteId() {
        return siteId;
    }

    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }

    public String getAnonymous() {
        return anonymous;
    }

    public void setAnonymous(String anonymous) {
        this.anonymous = anonymous;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

//    public GeolocationBean getGeolocation() {
//        return geolocation;
//    }
//
//    public void setGeolocation(GeolocationBean geolocation) {
//        this.geolocation = geolocation;
//    }

    public List<String> getFileList() {
        return fileList;
    }

    public void setFileList(List<String> fileList) {
        this.fileList = fileList;
    }

    public static class Media implements Parcelable {
        public String icon;
        public String name;
        public String id;
        public String describe;
        public int type;
        public boolean followed;

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getDescribe() {
            return describe;
        }

        public void setDescribe(String describe) {
            this.describe = describe;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public boolean isFollowed() {
            return followed;
        }

        public void setFollowed(boolean followed) {
            this.followed = followed;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.icon);
            dest.writeString(this.name);
            dest.writeString(this.id);
            dest.writeString(this.describe);
            dest.writeInt(this.type);
            dest.writeByte(this.followed ? (byte) 1 : (byte) 0);
        }

        public Media() {
        }

        protected Media(Parcel in) {
            this.icon = in.readString();
            this.name = in.readString();
            this.id = in.readString();
            this.describe = in.readString();
            this.type = in.readInt();
            this.followed = in.readByte() != 0;
        }

        public static final Creator<Media> CREATOR = new Creator<Media>() {
            @Override
            public Media createFromParcel(Parcel source) {
                return new Media(source);
            }

            @Override
            public Media[] newArray(int size) {
                return new Media[size];
            }
        };
    }

    public static class GeolocationBean implements Parcelable {
        private String lon;
        private String lat;

        public String getLon() {
            return lon;
        }

        public void setLon(String lon) {
            this.lon = lon;
        }

        public String getLat() {
            return lat;
        }

        public void setLat(String lat) {
            this.lat = lat;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.lon);
            dest.writeString(this.lat);
        }

        public GeolocationBean() {
        }

        protected GeolocationBean(Parcel in) {
            this.lon = in.readString();
            this.lat = in.readString();
        }

        public static final Creator<GeolocationBean> CREATOR = new Creator<GeolocationBean>() {
            @Override
            public GeolocationBean createFromParcel(Parcel source) {
                return new GeolocationBean(source);
            }

            @Override
            public GeolocationBean[] newArray(int size) {
                return new GeolocationBean[size];
            }
        };
    }

    public static class Video implements Parcelable {
        private long video_length;
        private int video_height;
        private int video_width;
        private String url;

        public int getVideo_height() {
            return video_height;
        }

        public void setVideo_height(int video_height) {
            this.video_height = video_height;
        }

        public int getVideo_width() {
            return video_width;
        }

        public void setVideo_width(int video_width) {
            this.video_width = video_width;
        }

        public long getVideo_length() {
            return video_length;
        }

        public void setVideo_length(long video_length) {
            this.video_length = video_length;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeLong(this.video_length);
            dest.writeString(this.url);
        }

        public Video() {
        }

        protected Video(Parcel in) {
            this.video_length = in.readLong();
            this.url = in.readString();
        }

        public static final Creator<Video> CREATOR = new Creator<Video>() {
            @Override
            public Video createFromParcel(Parcel source) {
                return new Video(source);
            }

            @Override
            public Video[] newArray(int size) {
                return new Video[size];
            }
        };
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.freshnewsId);
        dest.writeInt(this.freshnewsType);
        dest.writeString(this.userId);
        dest.writeString(this.mediaId);
        dest.writeString(this.topicId);
        dest.writeString(this.topicName);
        dest.writeString(this.content);
        dest.writeString(this.relatednewsId);
        dest.writeString(this.relatednewsTitle);
        dest.writeString(this.relatednewsUrl);
        dest.writeString(this.anonymous);
        dest.writeString(this.isPublic);
        dest.writeString(this.longitude);
        dest.writeString(this.latitude);
        dest.writeString(this.detailedAddress);
        dest.writeString(this.imeiNo);
        dest.writeString(this.isAdminSet);
        dest.writeString(this.fileId);
        dest.writeString(this.auditor);
        dest.writeString(this.auditMsg);
        dest.writeString(this.createTime);
        dest.writeString(this.lastModifyTime);
        dest.writeInt(this.upNum);
        dest.writeInt(this.commentNum);
        dest.writeString(this.distance);
        dest.writeString(this.sex);
        dest.writeString(this.icon);
        dest.writeString(this.name);
        dest.writeString(this.url);
        dest.writeString(this.up);
        dest.writeString(this.concernType);
        dest.writeStringList(this.fileList);
        dest.writeString(this.index);
        dest.writeParcelable(this.media, flags);
        dest.writeString(this.title);
        dest.writeParcelable(this.video, flags);
        dest.writeString(this.summary);
        dest.writeStringList(this.imgs);
        dest.writeInt(this.comment_count);
        dest.writeInt(this.up_count);
        dest.writeInt(this.view_count);
        dest.writeString(this.id);
        dest.writeString(this.videoUrl);
        dest.writeString(this.videoTime);
        dest.writeString(this.videoImgUrl);
        dest.writeString(this.videoMsg);
        dest.writeString(this.videoCount);
        dest.writeString(this.showType);
        dest.writeString(this.contentType);
        dest.writeString(this.relatednewsType);
        dest.writeString(this.priority);
        dest.writeValue(this.sourceType);
        dest.writeString(this.status);
        dest.writeString(this.releaseTime);
        dest.writeString(this.countryCode);
        dest.writeString(this.describes);
        dest.writeString(this.siteId);
        dest.writeString(this.auditStatus);
        dest.writeByte(this.user_is_up ? (byte) 1 : (byte) 0);
//        dest.writeParcelable(this.geolocation, flags);
    }

    public TopicsBean() {
    }

    protected TopicsBean(Parcel in) {
        this.freshnewsId = in.readString();
        this.freshnewsType = in.readInt();
        this.userId = in.readString();
        this.mediaId = in.readString();
        this.topicId = in.readString();
        this.topicName = in.readString();
        this.content = in.readString();
        this.relatednewsId = in.readString();
        this.relatednewsTitle = in.readString();
        this.relatednewsUrl = in.readString();
        this.anonymous = in.readString();
        this.isPublic = in.readString();
        this.longitude = in.readString();
        this.latitude = in.readString();
        this.detailedAddress = in.readString();
        this.imeiNo = in.readString();
        this.isAdminSet = in.readString();
        this.fileId = in.readString();
        this.auditor = in.readString();
        this.auditMsg = in.readString();
        this.createTime = in.readString();
        this.lastModifyTime = in.readString();
        this.upNum = in.readInt();
        this.commentNum = in.readInt();
        this.distance = in.readString();
        this.sex = in.readString();
        this.icon = in.readString();
        this.name = in.readString();
        this.url = in.readString();
        this.up = in.readString();
        this.concernType = in.readString();
        this.fileList = in.createStringArrayList();
        this.index = in.readString();
        this.media = in.readParcelable(Media.class.getClassLoader());
        this.title = in.readString();
        this.video = in.readParcelable(Video.class.getClassLoader());
        this.summary = in.readString();
        this.imgs = in.createStringArrayList();
        this.comment_count = in.readInt();
        this.up_count = in.readInt();
        this.view_count = in.readInt();
        this.id = in.readString();
        this.videoUrl = in.readString();
        this.videoTime = in.readString();
        this.videoImgUrl = in.readString();
        this.videoMsg = in.readString();
        this.videoCount = in.readString();
        this.showType = in.readString();
        this.contentType = in.readString();
        this.relatednewsType = in.readString();
        this.priority = in.readString();
        this.sourceType = (Integer) in.readValue(Integer.class.getClassLoader());
        this.status = in.readString();
        this.releaseTime = in.readString();
        this.countryCode = in.readString();
        this.describes = in.readString();
        this.siteId = in.readString();
        this.auditStatus = in.readString();
        this.user_is_up = in.readByte() != 0;
//        this.geolocation = in.readParcelable(GeolocationBean.class.getClassLoader());
    }

    public static final Creator<TopicsBean> CREATOR = new Creator<TopicsBean>() {
        @Override
        public TopicsBean createFromParcel(Parcel source) {
            return new TopicsBean(source);
        }

        @Override
        public TopicsBean[] newArray(int size) {
            return new TopicsBean[size];
        }
    };
}
