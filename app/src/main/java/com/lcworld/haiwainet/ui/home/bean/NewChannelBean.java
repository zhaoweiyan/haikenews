package com.lcworld.haiwainet.ui.home.bean;

import com.google.gson.Gson;
import com.lcworld.haiwainet.framework.util.StringUtil;

import java.io.Serializable;

/**
 * Created by Administrator on 2018/1/18.
 */

public class NewChannelBean implements Serializable {
    private String id;
    private String productCode;
    private String channelName;
    private String channelAlias;
    private String channelType;
    private String description;
    private String channelCode;
    private int display;
    private int sort;
    private String domain;
    private int isDefault;
    private String productVersion;
    private long releaseTime;
    private int status;
    private String templateType;//仅在内部使用
    private String linkUrl;
    private String img;

    private int isService;

    public NewChannelBean() {
    }

    public TemplateTypeBean getTemplateTypeBean() {
        Gson gson = new Gson();
        if (StringUtil.isNotNull(templateType)) {
            return gson.fromJson(templateType, TemplateTypeBean.class);
        } else {
            return null;
        }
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

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getChannelAlias() {
        return channelAlias;
    }

    public void setChannelAlias(String channelAlias) {
        this.channelAlias = channelAlias;
    }

    public String getChannelType() {
        return channelType;
    }

    public void setChannelType(String channelType) {
        this.channelType = channelType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getChannelCode() {
        return channelCode;
    }

    public void setChannelCode(String channelCode) {
        this.channelCode = channelCode;
    }

    public int getDisplay() {
        return display;
    }

    public void setDisplay(int display) {
        this.display = display;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public int getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(int isDefault) {
        this.isDefault = isDefault;
    }

    public String getProductVersion() {
        return productVersion;
    }

    public void setProductVersion(String productVersion) {
        this.productVersion = productVersion;
    }

    public long getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(long releaseTime) {
        this.releaseTime = releaseTime;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getTemplateType() {
        return templateType;
    }

    public void setTemplateType(String templateType) {
        this.templateType = templateType;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }


    public int getIsService() {
        return isService;
    }

    public void setIsService(int isService) {
        this.isService = isService;
    }
}
