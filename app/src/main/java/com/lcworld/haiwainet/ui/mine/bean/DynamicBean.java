package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;

import java.io.Serializable;
import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 动态实体类（包括新鲜事）
 */

public class DynamicBean implements Serializable{
    /**
     * allIDCheck : null
     * pageNo : null
     * topicId : 2
     * memberId : null
     * forumId : null
     * title : null
     * firstPostId : null
     * lastPostId : null
     * upNum : 0
     * commentNum : 0
     * auditStatus : null
     * content : null
     * outLink : null
     * longitude : null
     * latitude : null
     * anonymous : null
     * publi : null
     * fileId : null
     * distance : 8551440.2
     * umemberId : null
     * sex : 女
     * avatar : null
     * nickName :
     * createTime : 1510727993000
     * address : 测试
     * sp : []
     */

    private String allIDCheck;
    private String pageNo;
    private String topicId;
    private String memberId;   //发动态人id
    private String forumId;
    private String title;
    private String firstPostId;
    private String lastPostId;
    private String upNum;
    private String commentNum;
    private String auditStatus;
    private String content;
    private String outLink;
    private double longitude;
    private double latitude;
    private String anonymous;
    private String publi;
    private String fileId;
    private String distance;
    private String umemberId;   //自己的id
    private String sex;
    private String avatar;
    private String nickName;
    private String createTime;
    private String address;
    private int topicType;  //0新鲜事   1爆料
    private List<CommentBean> sp;
    private boolean followFlag;   //cms是否点赞
    private String up;
    private String concernType;
    private String url;   //发布时图片
    private String type;  //1是新鲜事  2是爆料  3是新鲜事的评论  4是爆料的评论
    private MoreDataBean moreData;

    public MoreDataBean getMoreData() {
        return moreData;
    }

    public void setMoreData(MoreDataBean moreData) {
        this.moreData = moreData;
    }

    public static class MoreDataBean implements Serializable{
        private NewsBean cmsContentData;

        public NewsBean getCmsContentData() {
            return cmsContentData;
        }

        public void setCmsContentData(NewsBean cmsContentData) {
            this.cmsContentData = cmsContentData;
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getConcernType() {
        return concernType;
    }

    public void setConcernType(String concernType) {
        this.concernType = concernType;
    }

    public String getUp() {
        return up;
    }

    public void setUp(String up) {
        this.up = up;
    }

    public int getTopicType() {
        return topicType;
    }

    public void setTopicType(int topicType) {
        this.topicType = topicType;
    }

    public String getAllIDCheck() {
        return allIDCheck;
    }

    public void setAllIDCheck(String allIDCheck) {
        this.allIDCheck = allIDCheck;
    }

    public String getPageNo() {
        return pageNo;
    }

    public void setPageNo(String pageNo) {
        this.pageNo = pageNo;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getForumId() {
        return forumId;
    }

    public void setForumId(String forumId) {
        this.forumId = forumId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFirstPostId() {
        return firstPostId;
    }

    public void setFirstPostId(String firstPostId) {
        this.firstPostId = firstPostId;
    }

    public String getLastPostId() {
        return lastPostId;
    }

    public void setLastPostId(String lastPostId) {
        this.lastPostId = lastPostId;
    }

    public String getUpNum() {
        return upNum;
    }

    public void setUpNum(String upNum) {
        this.upNum = upNum;
    }

    public String getCommentNum() {
        return commentNum;
    }

    public void setCommentNum(String commentNum) {
        this.commentNum = commentNum;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getOutLink() {
        return outLink;
    }

    public void setOutLink(String outLink) {
        this.outLink = outLink;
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

    public String getAnonymous() {
        return anonymous;
    }

    public void setAnonymous(String anonymous) {
        this.anonymous = anonymous;
    }

    public String getPubli() {
        return publi;
    }

    public void setPubli(String publi) {
        this.publi = publi;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getUmemberId() {
        return umemberId;
    }

    public void setUmemberId(String umemberId) {
        this.umemberId = umemberId;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<CommentBean> getSp() {
        return sp;
    }

    public void setSp(List<CommentBean> sp) {
        this.sp = sp;
    }

    public boolean isFollowFlag() {
        return followFlag;
    }

    public void setFollowFlag(boolean followFlag) {
        this.followFlag = followFlag;
    }

    @Override
    public int hashCode() {
        return 1;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof DynamicBean)) {
            return false;
        }else {
            return this.memberId .equals(((DynamicBean) obj).memberId);
        }

    }
}
