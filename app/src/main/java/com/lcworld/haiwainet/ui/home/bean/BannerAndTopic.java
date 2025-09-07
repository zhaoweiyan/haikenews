package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.ui.main.bean.HuatiDetailBean;

import java.util.List;

public class BannerAndTopic implements WrapContent{
    private String banner;
    private List<HuatiDetailBean> topics;

    public String getBanner() {
        return banner;
    }

    public void setBanner(String banner) {
        this.banner = banner;
    }

    public List<HuatiDetailBean> getTopics() {
        return topics;
    }

    public void setTopics(List<HuatiDetailBean> topics) {
        this.topics = topics;
    }
}
