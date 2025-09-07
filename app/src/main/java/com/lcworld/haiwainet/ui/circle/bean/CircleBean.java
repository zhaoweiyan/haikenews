package com.lcworld.haiwainet.ui.circle.bean;

import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.video.bean.AtBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CircleBean implements Serializable {
    private String id;//": 5,
    private String productCode;//": null,
    private String sourceType;//": null,
    private String mediaId;//": null,
    private String pgcId;//": null,
    private String mediaType;//": null,
    private String parentId;//": 1,
    private String circleName;//": "申请签证",
    private String cover;//": null,
    private String background;//": null,
    private String brief;//": null,
    private String district;//": null,
    private String priority;//": null,
    private String applyReason;//": null,
    private String joinCondition;//": null,
    private String joinCost;//": null,
    private String joinQuestion;//": null,
    private String joinAnswer;//": null,
    private String label;//": null,

    /**
     * 无关注功能
     * concernNum     关注数不再使用
     * isConcern=1   是否打卡
     * clockIn=80    打卡数
     * discussNum    动态数
     * isLike        是否喜欢
     * likeCount     喜欢数
     */

    private String isConcern;//": 是否已关注：0 否 1 是
    private String concernNum;//": 0,  关注数
    private String discussNum;//": 0,  动态数
    private String clockIn;//": 0, 打卡数
    private int isLike = 0;//": 0是不喜欢
    private String likeCount  ;//喜欢圈子的人数
    /**
     * 头像不可点击跳转，可能为了推流做假数据
     */
    private List<UserBean> likeUser=new ArrayList<>();//喜欢圈子的人的头像集合

    private String auditStatus;//": "AUDIT-01",
    private String status;//": "-1",
    private String createTime;//": null,
    private String updateTime;//": null,
    private String shareUrl;//": null,


    private String notice;//": null,
    private String noticeSwitch;//公告是否展示：1--是；0--否
    private String isIdentification;//pgc用户是否认证：1--是；0--否
    private String mediaName;//

    private List<HuatiBean> topics;//海客新闻合并的海客视频，圈子详情没有话题
    private List<BannerBean> banners;

    private List<BaseSearchBean> contents;  //全部圈子包含的内容

    /**
     * @return
     */
    private boolean isExpand;

    public List<BaseSearchBean> getContents() {
        return contents;
    }

    public void setContents(List<BaseSearchBean> contents) {
        this.contents = contents;
    }

    public int getIsLike() {
        return isLike;
    }

    public void setIsLike(int isLike) {
        this.isLike = isLike;
    }

    public String getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(String likeCount) {
        this.likeCount = likeCount;
    }

    public List<UserBean> getLikeUser() {
        return likeUser;
    }

    public void setLikeUser(List<UserBean> likeUser) {
        this.likeUser = likeUser;
    }

    public String getIsIdentification() {
        return isIdentification;
    }

    public void setIsIdentification(String isIdentification) {
        this.isIdentification = isIdentification;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }

    public String getClockIn() {
        return clockIn;
    }

    public void setClockIn(String clockIn) {
        this.clockIn = clockIn;
    }

    public List<HuatiBean> getTopics() {
        return topics;
    }

    public void setTopics(List<HuatiBean> topics) {
        this.topics = topics;
    }

    public List<BannerBean> getBanners() {
        return banners;
    }

    public void setBanners(List<BannerBean> banners) {
        this.banners = banners;
    }

    public String getNotice() {
        return notice;
    }

    public void setNotice(String notice) {
        this.notice = notice;
    }

    public String getNoticeSwitch() {
        return noticeSwitch;
    }

    public void setNoticeSwitch(String noticeSwitch) {
        this.noticeSwitch = noticeSwitch;
    }

    public boolean isExpand() {
        return isExpand;
    }

    public void setExpand(boolean expand) {
        isExpand = expand;
    }

    public String getShareUrl() {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public String getIsConcern() {
        return isConcern;
    }

    public void setIsConcern(String isConcern) {
        this.isConcern = isConcern;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getPgcId() {
        return pgcId;
    }

    public void setPgcId(String pgcId) {
        this.pgcId = pgcId;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getCircleName() {
        return circleName;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getBackground() {
        return background;
    }

    public void setBackground(String background) {
        this.background = background;
    }

    public String getBrief() {
        return brief;
    }

    public void setBrief(String brief) {
        this.brief = brief;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getApplyReason() {
        return applyReason;
    }

    public void setApplyReason(String applyReason) {
        this.applyReason = applyReason;
    }

    public String getJoinCondition() {
        return joinCondition;
    }

    public void setJoinCondition(String joinCondition) {
        this.joinCondition = joinCondition;
    }

    public String getJoinCost() {
        return joinCost;
    }

    public void setJoinCost(String joinCost) {
        this.joinCost = joinCost;
    }

    public String getJoinQuestion() {
        return joinQuestion;
    }

    public void setJoinQuestion(String joinQuestion) {
        this.joinQuestion = joinQuestion;
    }

    public String getJoinAnswer() {
        return joinAnswer;
    }

    public void setJoinAnswer(String joinAnswer) {
        this.joinAnswer = joinAnswer;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getConcernNum() {
        return concernNum;
    }

    public void setConcernNum(String concernNum) {
        this.concernNum = concernNum;
    }

    public String getDiscussNum() {
        return discussNum;
    }

    public void setDiscussNum(String discussNum) {
        this.discussNum = discussNum;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}
