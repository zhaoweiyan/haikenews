package com.lcworld.haiwainet.ui.login.bean;

import java.io.Serializable;

public class AbroadStudyBean implements Serializable {

    private String schoolId;//学校id
    private String mediaId;// 媒体号id
    private String stageCode;//阶段编码   plansOfStudyAbroad计划留学  studingAbroad正在留学 workingAbroad海外工作  goHomeAfterGraduated毕业回国
    private String stageName;//阶段名称
    private String countryCode;//国家编码
    private String countryName;//国家名称
    private String schoolCode;//学校编码
    private String schoolName;//学校名称

    public String getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getStageCode() {
        return stageCode;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
    }

    public String getStageName() {
        return stageName;
    }

    public void setStageName(String stageName) {
        this.stageName = stageName;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getSchoolCode() {
        return schoolCode;
    }

    public void setSchoolCode(String schoolCode) {
        this.schoolCode = schoolCode;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }
}
