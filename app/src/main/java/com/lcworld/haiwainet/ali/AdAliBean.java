package com.lcworld.haiwainet.ali;

import java.util.List;

public class AdAliBean {
    private AdActionBean ad_action;
    private AdContentBean ad_content;
    private String ad_id;
    private String ad_is_effect;
    private String ad_key;
    private int ad_source_type;
    private String click_area_report_url;
    private List<String> curl;
    private String end_timestamp;
    private String eurl;
    private int expired_time;
    private String furl;
    private int ind1;
    private int ind2;
    private int ind3;
    private String lnurl;
    private String preload_type;
    private String scheme_feedback_url;
    private String start_timestamp;
    private String style;
    private List<String> turl;
    private List<String> vurl;
    private String wnurl;




    public AdActionBean getAd_action() {
        return ad_action;
    }

    public void setAd_action(AdActionBean ad_action) {
        this.ad_action = ad_action;
    }

    public AdContentBean getAd_content() {
        return ad_content;
    }

    public void setAd_content(AdContentBean ad_content) {
        this.ad_content = ad_content;
    }

    public String getAd_id() {
        return ad_id;
    }

    public void setAd_id(String ad_id) {
        this.ad_id = ad_id;
    }

    public String getAd_is_effect() {
        return ad_is_effect;
    }

    public void setAd_is_effect(String ad_is_effect) {
        this.ad_is_effect = ad_is_effect;
    }

    public String getAd_key() {
        return ad_key;
    }

    public void setAd_key(String ad_key) {
        this.ad_key = ad_key;
    }

    public int getAd_source_type() {
        return ad_source_type;
    }

    public void setAd_source_type(int ad_source_type) {
        this.ad_source_type = ad_source_type;
    }

    public String getClick_area_report_url() {
        return click_area_report_url;
    }

    public void setClick_area_report_url(String click_area_report_url) {
        this.click_area_report_url = click_area_report_url;
    }

    public List<String> getCurl() {
        return curl;
    }

    public void setCurl(List<String> curl) {
        this.curl = curl;
    }

    public String getEnd_timestamp() {
        return end_timestamp;
    }

    public void setEnd_timestamp(String end_timestamp) {
        this.end_timestamp = end_timestamp;
    }

    public String getEurl() {
        return eurl;
    }

    public void setEurl(String eurl) {
        this.eurl = eurl;
    }

    public int getExpired_time() {
        return expired_time;
    }

    public void setExpired_time(int expired_time) {
        this.expired_time = expired_time;
    }

    public String getFurl() {
        return furl;
    }

    public void setFurl(String furl) {
        this.furl = furl;
    }

    public int getInd1() {
        return ind1;
    }

    public void setInd1(int ind1) {
        this.ind1 = ind1;
    }

    public int getInd2() {
        return ind2;
    }

    public void setInd2(int ind2) {
        this.ind2 = ind2;
    }

    public int getInd3() {
        return ind3;
    }

    public void setInd3(int ind3) {
        this.ind3 = ind3;
    }

    public String getLnurl() {
        return lnurl;
    }

    public void setLnurl(String lnurl) {
        this.lnurl = lnurl;
    }

    public String getPreload_type() {
        return preload_type;
    }

    public void setPreload_type(String preload_type) {
        this.preload_type = preload_type;
    }

    public String getScheme_feedback_url() {
        return scheme_feedback_url;
    }

    public void setScheme_feedback_url(String scheme_feedback_url) {
        this.scheme_feedback_url = scheme_feedback_url;
    }

    public String getStart_timestamp() {
        return start_timestamp;
    }

    public void setStart_timestamp(String start_timestamp) {
        this.start_timestamp = start_timestamp;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public List<String> getTurl() {
        return turl;
    }

    public void setTurl(List<String> turl) {
        this.turl = turl;
    }

    public List<String> getVurl() {
        return vurl;
    }

    public void setVurl(List<String> vurl) {
        this.vurl = vurl;
    }

    public String getWnurl() {
        return wnurl;
    }

    public void setWnurl(String wnurl) {
        this.wnurl = wnurl;
    }

    @Override
    public String toString() {
        return "AdAliBean{" +
                "ad_action=" + ad_action +
                ", ad_content=" + ad_content +
                ", ad_id='" + ad_id + '\'' +
                ", ad_is_effect='" + ad_is_effect + '\'' +
                ", ad_key='" + ad_key + '\'' +
                ", ad_source_type=" + ad_source_type +
                ", click_area_report_url='" + click_area_report_url + '\'' +
                ", curl=" + curl +
                ", end_timestamp='" + end_timestamp + '\'' +
                ", eurl='" + eurl + '\'' +
                ", expired_time=" + expired_time +
                ", furl='" + furl + '\'' +
                ", ind1=" + ind1 +
                ", ind2=" + ind2 +
                ", ind3=" + ind3 +
                ", lnurl='" + lnurl + '\'' +
                ", preload_type='" + preload_type + '\'' +
                ", scheme_feedback_url='" + scheme_feedback_url + '\'' +
                ", start_timestamp='" + start_timestamp + '\'' +
                ", style='" + style + '\'' +
                ", turl=" + turl +
                ", vurl=" + vurl +
                ", wnurl='" + wnurl + '\'' +
                '}';
    }
}
