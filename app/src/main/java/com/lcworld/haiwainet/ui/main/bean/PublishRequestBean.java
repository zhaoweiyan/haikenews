package com.lcworld.haiwainet.ui.main.bean;

import android.location.Location;

import com.lcworld.haiwainet.ui.circle.bean.CircleBean;

import java.util.List;

public class PublishRequestBean {
    private static PublishRequestBean publishRequestBean;


//    public static PublishRequestBean getInstance() {
//        if (publishRequestBean == null) {
//            publishRequestBean = new PublishRequestBean();
//        }
//        return publishRequestBean;
//    }

    /**
     * 发布话题需要的参数
     * freshType        ;//0新鲜事 1爆料 2转发
     * atList           //@ 人集合
     * topicList        //#  话题集合
     * fileList;        //图片集合
     * location;         //经纬度
     * baseSearchBean;  //关联文章的id，title和cover
     * RelatedCircleBean circleBean;    //关联圈子的id,title,cover
     */

    private String content;
    private String summary;
    private String freshType;
    private List<TagUserVideo> atList;
    private List<TagTopicPublish> topicList;
    private List<String> fileList;
    private Location location;
    private CircleBean circleBean;

    private String relatedId;
    private String relatedTitle;
    private String relatedCover;
    private String relatedType;


    public static PublishRequestBean getPublishRequestBean() {
        return publishRequestBean;
    }

    public static void setPublishRequestBean(PublishRequestBean publishRequestBean) {
        PublishRequestBean.publishRequestBean = publishRequestBean;
    }

    public String getRelatedType() {
        return relatedType;
    }

    public void setRelatedType(String relatedType) {
        this.relatedType = relatedType;
    }

    public String getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(String relatedId) {
        this.relatedId = relatedId;
    }

    public String getRelatedTitle() {
        return relatedTitle;
    }

    public void setRelatedTitle(String relatedTitle) {
        this.relatedTitle = relatedTitle;
    }

    public String getRelatedCover() {
        return relatedCover;
    }

    public void setRelatedCover(String relatedCover) {
        this.relatedCover = relatedCover;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getFreshType() {
        return freshType;
    }

    public void setFreshType(String freshType) {
        this.freshType = freshType;
    }

    public List<TagUserVideo> getAtList() {
        return atList;
    }

    public void setAtList(List<TagUserVideo> atList) {
        this.atList = atList;
    }

    public List<TagTopicPublish> getTopicList() {
        return topicList;
    }

    public void setTopicList(List<TagTopicPublish> topicList) {
        this.topicList = topicList;
    }

    public List<String> getFileList() {
        return fileList;
    }

    public void setFileList(List<String> fileList) {
        this.fileList = fileList;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }


    public CircleBean getCircleBean() {
        return circleBean;
    }

    public void setCircleBean(CircleBean circleBean) {
        this.circleBean = circleBean;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
