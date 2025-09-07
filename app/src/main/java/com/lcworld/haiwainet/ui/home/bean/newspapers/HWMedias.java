package com.lcworld.haiwainet.ui.home.bean.newspapers;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

/**
 * Created by cheng on 2018/3/13.
 */

public class HWMedias extends DataSupport implements Serializable {
    private String attach;
    private int encodeType;
    private String imgUrl;
    private String sourceUrl;
    private String summary;
    private String times;
    private String title;
    private String type;
    private HWPaperDetailBean detailBean;

    public HWPaperDetailBean getDetailBean() {
        return detailBean;
    }

    public void setDetailBean(HWPaperDetailBean detailBean) {
        this.detailBean = detailBean;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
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

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
