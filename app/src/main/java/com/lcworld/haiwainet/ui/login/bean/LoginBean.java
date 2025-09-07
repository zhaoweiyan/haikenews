package com.lcworld.haiwainet.ui.login.bean;

import java.io.Serializable;

/**
 * 日期 2018/11/20
 */

public class LoginBean implements Serializable {

    /**
     * 登录注册返回的信息
     */
    private String mediaId;//": 6,
    private String pgcId;//": 6,
    private String mediaType;//": ugc,pgc  游客sgc
    private String phone;//": "12324",
    private String email;//": "",
    private String mediaName;//": "",
    private String password;//": "25d55ad283aa400af464c76d713c07ad",
    private String gender;//": "",性别(m：代表男，f：代表女,n：未知)
    private String sourceType;//": -100,
    private String icon;//": "http://haikenews.static.haiwainet.cn/images/2019/7/4/1702a7f2-a185-446e-be77-f1bffb9ca600.png",头像
    private String cover;//": "",
    private String address;//": "",
    private String birthday;//": "",
    private String latitude;//": -100,
    private String longitude;//": -100,
    private String state;//": 0,
    private String countryCode;//": -100,
    private String createTime;//": 1568959775000,
    private String updateTime;//": 1568959775000,
    private String aboutAuthor;//"简介

    private String status;//0:正常，1:禁言，2:禁用，-1:删除
    private String auditStatus;//审核状态
    private String isModIcon;//是否修改头像，0:否，1:是，空表示否
    private String auditReason;//0:正常，1:禁言，2:禁用，-1:删除
    private String prohibitReason;//被禁原因=小夏pgc测试

    private TokenBean tokenInfo;

    /**
     * 返回的学校信息
     */
    private AbroadStudyBean school;
    /**
     * 第三方首次授权返回的信息
     */
    private String openId;//":"of74esyXJU3cd-tLA2TPDtAwp_Z8",
    private String unionId;//":"or9jxt5pos_aui1MTdzlwcdGe68o",
    private String loginType;//":"login-002",
    private String isGrant;//":0   0是未绑定，需要跳转注册手机号。其他情况，包括为空时候已绑定

    /**
     * 游客新增字段
     */
    private String deviceNo;
    private String registerSource;
    private String productCode;
    /**
     * 下面是预留的可能后期会需要增加的字段
     */
    private int attention_type;

    public String getProhibitReason() {
        return prohibitReason;
    }

    public void setProhibitReason(String prohibitReason) {
        this.prohibitReason = prohibitReason;
    }

    public String getAboutAuthor() {
        return aboutAuthor;
    }

    public void setAboutAuthor(String aboutAuthor) {
        this.aboutAuthor = aboutAuthor;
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

    public AbroadStudyBean getSchool() {
        return school;
    }

    public void setSchool(AbroadStudyBean school) {
        this.school = school;
    }

    public int getAttention_type() {
        return attention_type;
    }

    public void setAttention_type(int attention_type) {
        this.attention_type = attention_type;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getIsModIcon() {
        return isModIcon;
    }

    public void setIsModIcon(String isModIcon) {
        this.isModIcon = isModIcon;
    }

    public String getAuditReason() {
        return auditReason;
    }

    public void setAuditReason(String auditReason) {
        this.auditReason = auditReason;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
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

    public TokenBean getTokenInfo() {
        return tokenInfo;
    }

    public void setTokenInfo(TokenBean tokenInfo) {
        this.tokenInfo = tokenInfo;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public String getUnionId() {
        return unionId;
    }

    public void setUnionId(String unionId) {
        this.unionId = unionId;
    }

    public String getLoginType() {
        return loginType;
    }

    public void setLoginType(String loginType) {
        this.loginType = loginType;
    }

    public String getIsGrant() {
        return isGrant;
    }

    public void setIsGrant(String isGrant) {
        this.isGrant = isGrant;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}