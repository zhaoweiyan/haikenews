package com.lcworld.haiwainet.framework.bean;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.CategoryBean;

import java.util.List;

public class LikeRequestBean {
    private static LikeRequestBean likeRequestBean;

    private LikeRequestBean() {

    }

    public static LikeRequestBean getInstance() {
        if (likeRequestBean == null) {
            likeRequestBean = new LikeRequestBean();
        }
        return likeRequestBean;
    }

    public static LikeRequestBean getInstance(BaseSearchBean baseSearchBean,int position) {

        if (likeRequestBean == null) {
            likeRequestBean = new LikeRequestBean();
        }
        if(baseSearchBean!=null){
            likeRequestBean.setChannel_id(baseSearchBean.getChannel());//新鲜事没有频道id
            likeRequestBean.setChannel_name(baseSearchBean.getChannelTitle());
            likeRequestBean.setContent(baseSearchBean.getContent());
            likeRequestBean.setCategory(baseSearchBean.getCategory()); //新鲜事没有关键词
            likeRequestBean.setContentType(Constants.TYPE_VIDEO);
            likeRequestBean.setRelationId(baseSearchBean.getId());//文章id
            likeRequestBean.setPosition(position);
            /**
             * 只点赞，不取消点赞
             */
            likeRequestBean.setType(1);
            likeRequestBean.setLikeType("icon");
            likeRequestBean.setRelatedMediaId(baseSearchBean.getMediaId());
            likeRequestBean.setRelatedMediaType(baseSearchBean.getMediaType());
            likeRequestBean.setRelatedPgcId(baseSearchBean.getPgcId());
            likeRequestBean.setContentTitle(baseSearchBean.getTitle());
            likeRequestBean.setPublishTime(Long.parseLong(StringUtil.setIntText(baseSearchBean.getReleaseTimeStamp())));
            likeRequestBean.setMediaId(baseSearchBean.getMediaId());
            likeRequestBean.setMediaType(baseSearchBean.getMediaType());
            likeRequestBean.setPgcId(baseSearchBean.getPgcId());
            likeRequestBean.setMediaNam(baseSearchBean.getMediaName());
        }
        return likeRequestBean;
    }



    /**
     * 点赞
     * 点赞评论不再关心是哪个文章的，详见海客新闻6.0文档内截图
     * @return
     */

    /**
     * 内容类型（CT001：图文，CT002：图集，CT003：视频，CT004：外链，CT005：专题，CT006：话题，CT007：新鲜事，CT008：小视频，CT009：活动，CT010：评论，CT011：事件，CT012：商品）
     */
    private String contentType;//": 0,
    private String relationId;//": "2"  点赞内容id或者评论id
    private String relatedId;//": "2"  点赞内容id或者评论id
    private String relatedMediaId;
    private String relatedMediaName;
    private long publishTime;
    private String relatedMediaType;
    private String relatedPgcId;
    private String contentTitle;
    private String likeType;
    private String contentId;
    private int type;//": 0, 0 取消 1 点赞
    private int position;
    private String content;
    private String mediaId;
    private String mediaType;
    private String mediaNam;
    private String pgcId;

    /**
     * 神策统计
     */
    private List<String> channel_id;
    private List<String> channel_name;
    private String sensorType;
    private String content_tag;
    private List<CategoryBean> category;
    private String operationType;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<String> getChannel_id() {
        return channel_id;
    }

    public void setChannel_id(List<String> channel_id) {
        this.channel_id = channel_id;
    }

    public List<String> getChannel_name() {
        return channel_name;
    }

    public void setChannel_name(List<String> channel_name) {
        this.channel_name = channel_name;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public String getContent_tag() {
        return content_tag;
    }

    public void setContent_tag(String content_tag) {
        this.content_tag = content_tag;
    }

    public List<CategoryBean> getCategory() {
        return category;
    }

    public void setCategory(List<CategoryBean> category) {
        this.category = category;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getContentTitle() {
        return contentTitle;
    }

    public void setContentTitle(String contentTitle) {
        this.contentTitle = contentTitle;
    }

    public String getContentId() {
        return contentId;
    }

    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getRelationId() {
        return relationId;
    }

    public void setRelationId(String relationId) {
        this.relationId = relationId;
    }

    public String getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(String relatedId) {
        this.relatedId = relatedId;
    }

    public String getRelatedMediaId() {
        return relatedMediaId;
    }

    public void setRelatedMediaId(String relatedMediaId) {
        this.relatedMediaId = relatedMediaId;
    }

    public String getRelatedMediaName() {
        return relatedMediaName;
    }

    public void setRelatedMediaName(String relatedMediaName) {
        this.relatedMediaName = relatedMediaName;
    }

    public long getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(long publishTime) {
        this.publishTime = publishTime;
    }

    public String getRelatedMediaType() {
        return relatedMediaType;
    }

    public void setRelatedMediaType(String relatedMediaType) {
        this.relatedMediaType = relatedMediaType;
    }

    public String getRelatedPgcId() {
        return relatedPgcId;
    }

    public void setRelatedPgcId(String relatedPgcId) {
        this.relatedPgcId = relatedPgcId;
    }

    public String getLikeType() {
        return likeType;
    }

    public void setLikeType(String likeType) {
        this.likeType = likeType;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getMediaNam() {
        return mediaNam;
    }

    public void setMediaNam(String mediaNam) {
        this.mediaNam = mediaNam;
    }

    public String getPgcId() {
        return pgcId;
    }

    public void setPgcId(String pgcId) {
        this.pgcId = pgcId;
    }
}
