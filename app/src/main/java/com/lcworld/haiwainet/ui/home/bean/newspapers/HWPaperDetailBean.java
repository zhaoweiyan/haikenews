package com.lcworld.haiwainet.ui.home.bean.newspapers;

import com.google.gson.annotations.SerializedName;

import org.litepal.crud.DataSupport;

import java.io.Serializable;
import java.util.List;

public class HWPaperDetailBean extends DataSupport implements Serializable {

    private String categoryId;
    @SerializedName("id")
    private String myId;
    private String sysCode;
    private String articleId;
    private String paperName;
    private String pjCode;
    private List<String> newsClassId;
    private String title;
    private String shortTitle;
    private String introTitle;
    private String subTitle;
    private String type;
    private String description;
    private String content;
    private String copyfrom;
    private String authors;
    private String newsTimestamp;
    private String newsDatetime;
    private String tags;
    private String introduction;
    private String newsLink;
    private String shareUrl;
    private String shareSlogan;
    private String cover;
    private List<HWCatalogPhotoBean> imgall;
    private List<HWMedias> medias;
    private String shareTitle;

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getMyId() {
        return myId;
    }

    public void setMyId(String myId) {
        this.myId = myId;
    }

    public String getSysCode() {
        return sysCode;
    }

    public void setSysCode(String sysCode) {
        this.sysCode = sysCode;
    }

    public String getArticleId() {
        return articleId;
    }

    public void setArticleId(String articleId) {
        this.articleId = articleId;
    }

    public String getPaperName() {
        return paperName;
    }

    public void setPaperName(String paperName) {
        this.paperName = paperName;
    }

    public String getPjCode() {
        return pjCode;
    }

    public void setPjCode(String pjCode) {
        this.pjCode = pjCode;
    }

    public List<String> getNewsClassId() {
        return newsClassId;
    }

    public void setNewsClassId(List<String> newsClassId) {
        this.newsClassId = newsClassId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getShortTitle() {
        return shortTitle;
    }

    public void setShortTitle(String shortTitle) {
        this.shortTitle = shortTitle;
    }

    public String getIntroTitle() {
        return introTitle;
    }

    public void setIntroTitle(String introTitle) {
        this.introTitle = introTitle;
    }

    public String getSubTitle() {
        return subTitle;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCopyfrom() {
        return copyfrom;
    }

    public void setCopyfrom(String copyfrom) {
        this.copyfrom = copyfrom;
    }

    public String getAuthors() {
        return authors;
    }

    public void setAuthors(String authors) {
        this.authors = authors;
    }

    public String getNewsTimestamp() {
        return newsTimestamp;
    }

    public void setNewsTimestamp(String newsTimestamp) {
        this.newsTimestamp = newsTimestamp;
    }

    public String getNewsDatetime() {
        return newsDatetime;
    }

    public void setNewsDatetime(String newsDatetime) {
        this.newsDatetime = newsDatetime;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getNewsLink() {
        return newsLink;
    }

    public void setNewsLink(String newsLink) {
        this.newsLink = newsLink;
    }

    public String getShareUrl() {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public String getShareSlogan() {
        return shareSlogan;
    }

    public void setShareSlogan(String shareSlogan) {
        this.shareSlogan = shareSlogan;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public List<HWCatalogPhotoBean> getImgall() {
        return imgall;
    }

    public void setImgall(List<HWCatalogPhotoBean> imgall) {
        this.imgall = imgall;
    }

    public List<HWMedias> getMedias() {
        return medias;
    }

    public void setMedias(List<HWMedias> medias) {
        this.medias = medias;
    }

    public String getShareTitle() {
        return shareTitle;
    }

    public void setShareTitle(String shareTitle) {
        this.shareTitle = shareTitle;
    }

}
