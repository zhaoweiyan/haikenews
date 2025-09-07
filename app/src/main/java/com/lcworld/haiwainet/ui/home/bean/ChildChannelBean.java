package com.lcworld.haiwainet.ui.home.bean;

import com.google.gson.Gson;
import com.lcworld.haiwainet.framework.util.StringUtil;

import java.io.Serializable;
import java.util.List;

public class ChildChannelBean implements WrapContent  , Serializable {

    private String columnId;
    private long columnCode;
    private int parentColumn;
    private Object englishDirectory;
    private String columnName;
    private String productCode;
    private String pathIdentifier;
    private Object keywords;

    private String templateType;


    private Object linkUrl;
    private int isService;
    private int sort;
    private String creator;
    private Object description;
    private long createTime;
    private long updateTime;
    private int status;
    private long channelCode;
    private int display;
    private String img;
    private Object metaTitle;
    private Object metaKeywords;
    private Object metaDesc;
    private Object approval;
    private Object locked;
    private int level;
    private Object subColumnList;
    private List<?> relationPcColumns;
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

    public long getColumnCode() {
        return columnCode;
    }

    public void setColumnCode(long columnCode) {
        this.columnCode = columnCode;
    }

    public int getParentColumn() {
        return parentColumn;
    }

    public void setParentColumn(int parentColumn) {
        this.parentColumn = parentColumn;
    }

    public Object getEnglishDirectory() {
        return englishDirectory;
    }

    public void setEnglishDirectory(Object englishDirectory) {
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

    public Object getKeywords() {
        return keywords;
    }

    public void setKeywords(Object keywords) {
        this.keywords = keywords;
    }

    public String getTemplateType() {
        return templateType;
    }

    public void setTemplateType(String templateType) {
        this.templateType = templateType;
    }

    public Object getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(Object linkUrl) {
        this.linkUrl = linkUrl;
    }

    public int getIsService() {
        return isService;
    }

    public void setIsService(int isService) {
        this.isService = isService;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public Object getDescription() {
        return description;
    }

    public void setDescription(Object description) {
        this.description = description;
    }

    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public long getChannelCode() {
        return channelCode;
    }

    public void setChannelCode(long channelCode) {
        this.channelCode = channelCode;
    }

    public int getDisplay() {
        return display;
    }

    public void setDisplay(int display) {
        this.display = display;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public Object getMetaTitle() {
        return metaTitle;
    }

    public void setMetaTitle(Object metaTitle) {
        this.metaTitle = metaTitle;
    }

    public Object getMetaKeywords() {
        return metaKeywords;
    }

    public void setMetaKeywords(Object metaKeywords) {
        this.metaKeywords = metaKeywords;
    }

    public Object getMetaDesc() {
        return metaDesc;
    }

    public void setMetaDesc(Object metaDesc) {
        this.metaDesc = metaDesc;
    }

    public Object getApproval() {
        return approval;
    }

    public void setApproval(Object approval) {
        this.approval = approval;
    }

    public Object getLocked() {
        return locked;
    }

    public void setLocked(Object locked) {
        this.locked = locked;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public Object getSubColumnList() {
        return subColumnList;
    }

    public void setSubColumnList(Object subColumnList) {
        this.subColumnList = subColumnList;
    }

    public List<?> getRelationPcColumns() {
        return relationPcColumns;
    }

    public void setRelationPcColumns(List<?> relationPcColumns) {
        this.relationPcColumns = relationPcColumns;
    }
}
