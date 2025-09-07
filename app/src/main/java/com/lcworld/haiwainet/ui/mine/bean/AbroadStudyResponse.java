package com.lcworld.haiwainet.ui.mine.bean;

import java.util.List;

public class AbroadStudyResponse {

    private String id;//": 18,
    private String indexCode;//": "studyStage",
    private String dicName;//": "留学阶段",
    private String dicDesc;//": null,
    private String dicType;//": "1",
    private String moduleCode;//": "dictionary",
    private String moduleName;//": "字典",
    private String createTime;//": 1575397041000,
    private String updateTime;//": 1575397041000,
    private String status;//": 1,
    private List<AbroadStudyBean> dicInfoList;//": 1,

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIndexCode() {
        return indexCode;
    }

    public void setIndexCode(String indexCode) {
        this.indexCode = indexCode;
    }

    public String getDicName() {
        return dicName;
    }

    public void setDicName(String dicName) {
        this.dicName = dicName;
    }

    public String getDicDesc() {
        return dicDesc;
    }

    public void setDicDesc(String dicDesc) {
        this.dicDesc = dicDesc;
    }

    public String getDicType() {
        return dicType;
    }

    public void setDicType(String dicType) {
        this.dicType = dicType;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<AbroadStudyBean> getDicInfoList() {
        return dicInfoList;
    }

    public void setDicInfoList(List<AbroadStudyBean> dicInfoList) {
        this.dicInfoList = dicInfoList;
    }
}
