package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.ui.main.bean.HuatiDetailBean;

import java.io.Serializable;
import java.util.List;

public class AbordListBean implements Serializable {
    private String banner;
    private String code;
    private String message;
    private List<HuatiDetailBean> topics;
    private List<ContentListBean> infos;
    private String pages;

    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public String getBanner() {
        return banner;
    }

    public void setBanner(String banner) {
        this.banner = banner;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<HuatiDetailBean> getTopics() {
        return topics;
    }

    public void setTopics(List<HuatiDetailBean> topics) {
        this.topics = topics;
    }

    public List<ContentListBean> getInfos() {
        return infos;
    }

    public void setInfos(List<ContentListBean> infos) {
        this.infos = infos;
    }

}
