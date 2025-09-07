package com.lcworld.haiwainet.ui.home.bean;

import com.google.gson.annotations.JsonAdapter;
import com.lcworld.haiwainet.framework.gson.CompareSelect;
import com.lcworld.haiwainet.framework.gson.IllegalJsonDeserializer;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.io.Serializable;

@JsonAdapter(IllegalJsonDeserializer.class)
public class ContentListBean implements Serializable {
    private String contentType;// 1
    @CompareSelect(value = {"newsInfo", "specialInfo"})
    private NewsInfoBean newsInfo;
    private TopicsBean freshnewsInfo;
    private BannerAndTopic bannerAndTopic;//侨70banner和话题
    private AdContentBean adBean;

    public int getItemType() {
        switch (contentType) {
            case "1"://新闻
            case "6"://专题
                return newsInfo.getItemType();
            case "3"://新鲜事
            case "9"://小视频
                return ContentType.UGC;
            default:
                return ContentType.COMMON;
        }
    }

    public AdContentBean getAdBean() {
        return adBean;
    }

    public void setAdBean(AdContentBean adBean) {
        this.adBean = adBean;
    }

    public ContentListBean() {

    }

    public ContentListBean(String contentType, NewsInfoBean newsInfo) {
        this.contentType = contentType;
        this.newsInfo = newsInfo;
    }

    public ContentListBean(String contentType) {
        this.contentType = contentType;
    }

    public ContentListBean(String contentType, TopicsBean freshnewsInfo) {
        this.contentType = contentType;
        this.freshnewsInfo = freshnewsInfo;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public NewsInfoBean getNewsInfo() {
        return newsInfo;
    }

    public void setNewsInfo(NewsInfoBean newsInfo) {
        this.newsInfo = newsInfo;
    }

    public TopicsBean getFreshnewsInfo() {
        return freshnewsInfo;
    }

    public void setFreshnewsInfo(TopicsBean freshnewsInfo) {
        this.freshnewsInfo = freshnewsInfo;
    }

    public BannerAndTopic getBannerAndTopic() {
        return bannerAndTopic;
    }

    public void setBannerAndTopic(BannerAndTopic bannerAndTopic) {
        this.bannerAndTopic = bannerAndTopic;
    }
}
