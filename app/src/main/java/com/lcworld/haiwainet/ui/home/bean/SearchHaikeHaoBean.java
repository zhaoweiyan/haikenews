package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

/**
 * Created by zhao
 * 作用：
 */
public class SearchHaikeHaoBean implements Serializable {

    private String name;//名字
    private String icon;//头像

    private String isIdentification;//": null,是否认证 (1是，0否)
    /**
     * pgc的情况：当是新闻源但是没有认证的情况下（不显示关注按钮）其他情况显示关注按钮
     * ugc的情况：必然显示关注按钮，但是不显示大V
     */
    private String isPartner;//": null,是否合作新闻源 (1是，0否)  -转载的文章来源-认证肯定是否
    private String gender;//": "m",性别
    private String signature;//": null,签名
    private String createTime;//": "2019-10-24 13:58:18",
    private String docType;//": "pgc",文档类型（pgc，ugc）
    private String updateTime;//": "2019-10-25 10:47:18",
    private String identificationType;//": null,认证分类
    private String mediaId;//": null媒体号
    private String mediaType;//": "pgc",
    private String followType;//": "pgc", 关注状态
    private Boolean isBlack=false;//": 拉黑

    public Boolean getBlack() {
        return isBlack;
    }

    public void setBlack(Boolean black) {
        isBlack = black;
    }

    public String getFollowType() {
        return followType;
    }

    public void setFollowType(String followType) {
        this.followType = followType;
    }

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


    public String getIsIdentification() {
        return isIdentification;
    }

    public void setIsIdentification(String isIdentification) {
        this.isIdentification = isIdentification;
    }

    public String getIsPartner() {
        return isPartner;
    }

    public void setIsPartner(String isPartner) {
        this.isPartner = isPartner;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getDocType() {
        return docType;
    }

    public void setDocType(String docType) {
        this.docType = docType;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getIdentificationType() {
        return identificationType;
    }

    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }
}
