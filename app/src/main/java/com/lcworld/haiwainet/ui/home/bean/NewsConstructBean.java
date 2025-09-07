package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.ui.home.holder.ContentType;

import java.io.Serializable;

public class NewsConstructBean implements Serializable {
    private int category; //1:新闻 2:刷新条目 3:banner 4:推荐横视频 5:banner和话题 6:第一时间  16 直播banner
    private ContentListBean bean;

    public int getItemType() {
        switch (category) {
            case 1:
                return bean.getItemType();
            case 2:
                return ContentType.HISTORY;
            case 3:
                return ContentType.BANNER_AND_HOT;
            case 4:
                return ContentType.RECOMMEND_VIDEO_TOP;
            case 5:
                return ContentType.BANNER_AND_TOPIC;
            case 6:
                return ContentType.FIRST_TIME;
            case 16:
                return ContentType.BANNER_LIVE;
            default:
                return ContentType.COMMON;
        }
    }

    public NewsConstructBean() {

    }

    public NewsConstructBean(int category, ContentListBean bean) {
        this.category = category;
        this.bean = bean;
    }

    public int getCategory() {
        return category;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public ContentListBean getBean() {
        return bean;
    }

    public void setBean(ContentListBean bean) {
        this.bean = bean;
    }
}
