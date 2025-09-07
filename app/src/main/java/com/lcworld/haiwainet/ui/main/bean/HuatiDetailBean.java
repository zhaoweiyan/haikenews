package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.ui.home.bean.ImgBean;

import java.util.List;

/**
 * Created by 李振强 on 2018/12/11.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class HuatiDetailBean {
    private String id;
    private String title;
    private List<String> thumbUrlList;
    private int freshCount;
    private boolean map;
    private String cornerLabel;
    private String cornerLabelColor;
    private int contentType;//100外链
    private String outLink;
    private List<ImgBean> imgList;
    private String  description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOutLink() {
        return outLink;
    }

    public void setOutLink(String outLink) {
        this.outLink = outLink;
    }

    public List<ImgBean> getImgList() {
        return imgList;
    }

    public void setImgList(List<ImgBean> imgList) {
        this.imgList = imgList;
    }

    public int getContentType() {
        return contentType;
    }

    public void setContentType(int contentType) {
        this.contentType = contentType;
    }

    public String getCornerLabel() {
        return cornerLabel;
    }

    public void setCornerLabel(String cornerLabel) {
        this.cornerLabel = cornerLabel;
    }

    public String getCornerLabelColor() {
        return cornerLabelColor;
    }

    public void setCornerLabelColor(String cornerLabelColor) {
        this.cornerLabelColor = cornerLabelColor;
    }

    public boolean isMap() {
        if (title != null) {
            String[] split = title.split("@");
            if (split.length > 1) {
                return true;
            }
        }
        return map;
    }

    public void setMap(boolean map) {
        this.map = map;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTopicColumnId() {
        return topicColumnId;
    }

    public void setTopicColumnId(String topicColumnId) {
        this.topicColumnId = topicColumnId;
    }

    public String topicColumnId;

    public String getTitle() {
        if (title != null) {
            String[] split = title.split("@");
            return split[0];
        }
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getThumbUrlList() {
        return thumbUrlList;
    }

    public void setThumbUrlList(List<String> thumbUrlList) {
        this.thumbUrlList = thumbUrlList;
    }

    public int getFreshCount() {
        return freshCount;
    }

    public void setFreshCount(int freshCount) {
        this.freshCount = freshCount;
    }
}
