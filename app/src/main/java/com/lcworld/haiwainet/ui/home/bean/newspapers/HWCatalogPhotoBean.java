package com.lcworld.haiwainet.ui.home.bean.newspapers;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

/**
 * Created by cheng on 2018/3/13.
 */

public class HWCatalogPhotoBean extends DataSupport implements Serializable {
    private String attach;
    private int encodeType;
    private String summary;
    private String times;
    private String title;
    private int type;
    private String sourceUrl;
    private String imgUrl;
    private String canview;
    private HWPaperDetailBean detail;

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getAttach() {
        return attach;
    }

    public void setAttach(String attach) {
        this.attach = attach;
    }

    public int getEncodeType() {
        return encodeType;
    }

    public void setEncodeType(int encodeType) {
        this.encodeType = encodeType;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getTimes() {
        return times;
    }

    public void setTimes(String times) {
        this.times = times;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getCanview() {
        return canview;
    }

    public void setCanview(String canview) {
        this.canview = canview;
    }

    public HWPaperDetailBean getDetail() {
        return detail;
    }

    public void setDetail(HWPaperDetailBean detail) {
        this.detail = detail;
    }
}
