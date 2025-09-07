package com.lcworld.haiwainet.ui.video.bean;

import com.google.gson.Gson;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.TemplateTypeBean;

public class ColumnBean {

    private String columnId;//": 135476125664284715,
    private String columnCode;//": 1196684153861636097,
    private String parentColumn;//": 0,
    private String englishDirectory;//": null,
    private String columnName;//": "小视频",
    private String productCode;//": "PRD001",
    private String pathIdentifier;//": "50_1196684153861636097_",
    private String keywords;//": null,
    private String templateType;//": null,
    private String linkUrl;//": null,
    private String isService;//": 1,
    private String sort;//": 200,
    private String creator;//": "0",
    private String description;//": null,
    private String createTime;//": 1574146710000,
    private String updateTime;//": 1574146710000,
    private String status;//": 1,
    private String channelCode;//": 50,
    private String display;//": 1,
    private String img;//": null,
    private String metaTitle;//": null,
    private String metaKeywords;//": null,
    private String metaDesc;//": null,
    private String approval;//": null,
    private String locked;//": null,
    private String level;//": 2,
    private String subColumnList;//": null,
    private Gson gson;


    public TemplateTypeBean getTemplateTypeBean() {
        if (gson == null) {
            gson = new Gson();
        }

        if (StringUtil.isNotNull(templateType)) {
            return gson.fromJson(templateType, TemplateTypeBean.class);
        } else {
            return null;
        }
    }

    public String getColumnId() {
        return columnId;
    }

    public void setColumnId(String columnId) {
        this.columnId = columnId;
    }

    public String getColumnCode() {
        return columnCode;
    }

    public void setColumnCode(String columnCode) {
        this.columnCode = columnCode;
    }

    public String getParentColumn() {
        return parentColumn;
    }

    public void setParentColumn(String parentColumn) {
        this.parentColumn = parentColumn;
    }

    public String getEnglishDirectory() {
        return englishDirectory;
    }

    public void setEnglishDirectory(String englishDirectory) {
        this.englishDirectory = englishDirectory;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getPathIdentifier() {
        return pathIdentifier;
    }

    public void setPathIdentifier(String pathIdentifier) {
        this.pathIdentifier = pathIdentifier;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }


    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getIsService() {
        return isService;
    }

    public void setIsService(String isService) {
        this.isService = isService;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public String getChannelCode() {
        return channelCode;
    }

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode;
    }

    public String getDisplay() {
        return display;
    }

    public void setDisplay(String display) {
        this.display = display;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getMetaTitle() {
        return metaTitle;
    }

    public void setMetaTitle(String metaTitle) {
        this.metaTitle = metaTitle;
    }

    public String getMetaKeywords() {
        return metaKeywords;
    }

    public void setMetaKeywords(String metaKeywords) {
        this.metaKeywords = metaKeywords;
    }

    public String getMetaDesc() {
        return metaDesc;
    }

    public void setMetaDesc(String metaDesc) {
        this.metaDesc = metaDesc;
    }

    public String getApproval() {
        return approval;
    }

    public void setApproval(String approval) {
        this.approval = approval;
    }

    public String getLocked() {
        return locked;
    }

    public void setLocked(String locked) {
        this.locked = locked;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getSubColumnList() {
        return subColumnList;
    }

    public void setSubColumnList(String subColumnList) {
        this.subColumnList = subColumnList;
    }
}
