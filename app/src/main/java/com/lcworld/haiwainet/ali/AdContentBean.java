package com.lcworld.haiwainet.ali;

import com.google.gson.annotations.SerializedName;

public class AdContentBean {

    private AdAuditTargetUrlBean audit_target_url;
    private String button_interaction_type;
    private String can_shake;
    private String close_text;
    private String create_time;
    private String dsp_bid_price;
    private String dsp_logo;
    private String dsp_name;
    private String dsp_priority;
    private String img_1;
    private String img_1_h;
    private String img_1_t;
    private String img_1_w;
    private String opportunity_cost;
    private String opportunity_gid;
    private String publish_time;
    private String scheme;
    private String scheme_url_ad;
    private String market_direct_url;

    private String mini_app_id;
    private String mini_app_path;

    private String ulk;
    private String show_time;
    private String source;
    private String style;

    @SerializedName("1_video_aliyun")
    private String oneVideoAliyun;

    public String getOneVideoAliyun() {
        return oneVideoAliyun;
    }

    public void setOneVideoAliyun(String oneVideoAliyun) {
        this.oneVideoAliyun = oneVideoAliyun;
    }

    public String getMini_app_id() {
        return mini_app_id;
    }

    public void setMini_app_id(String mini_app_id) {
        this.mini_app_id = mini_app_id;
    }

    public String getMini_app_path() {
        return mini_app_path;
    }

    public void setMini_app_path(String mini_app_path) {
        this.mini_app_path = mini_app_path;
    }

    public String getScheme_url_ad() {
        return scheme_url_ad;
    }

    public void setScheme_url_ad(String scheme_url_ad) {
        this.scheme_url_ad = scheme_url_ad;
    }

    public String getMarket_direct_url() {
        return market_direct_url;
    }

    public void setMarket_direct_url(String market_direct_url) {
        this.market_direct_url = market_direct_url;
    }

    public String getUlk() {
        return ulk;
    }

    public void setUlk(String ulk) {
        this.ulk = ulk;
    }

    public AdAuditTargetUrlBean getAudit_target_url() {
        return audit_target_url;
    }

    public void setAudit_target_url(AdAuditTargetUrlBean audit_target_url) {
        this.audit_target_url = audit_target_url;
    }

    public String getButton_interaction_type() {
        return button_interaction_type;
    }

    public void setButton_interaction_type(String button_interaction_type) {
        this.button_interaction_type = button_interaction_type;
    }

    public String getCan_shake() {
        return can_shake;
    }

    public void setCan_shake(String can_shake) {
        this.can_shake = can_shake;
    }

    public String getClose_text() {
        return close_text;
    }

    public void setClose_text(String close_text) {
        this.close_text = close_text;
    }

    public String getCreate_time() {
        return create_time;
    }

    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }

    public String getDsp_bid_price() {
        return dsp_bid_price;
    }

    public void setDsp_bid_price(String dsp_bid_price) {
        this.dsp_bid_price = dsp_bid_price;
    }

    public String getDsp_logo() {
        return dsp_logo;
    }

    public void setDsp_logo(String dsp_logo) {
        this.dsp_logo = dsp_logo;
    }

    public String getDsp_name() {
        return dsp_name;
    }

    public void setDsp_name(String dsp_name) {
        this.dsp_name = dsp_name;
    }

    public String getDsp_priority() {
        return dsp_priority;
    }

    public void setDsp_priority(String dsp_priority) {
        this.dsp_priority = dsp_priority;
    }

    public String getImg_1() {
        return img_1;
    }

    public void setImg_1(String img_1) {
        this.img_1 = img_1;
    }

    public String getImg_1_h() {
        return img_1_h;
    }

    public void setImg_1_h(String img_1_h) {
        this.img_1_h = img_1_h;
    }

    public String getImg_1_t() {
        return img_1_t;
    }

    public void setImg_1_t(String img_1_t) {
        this.img_1_t = img_1_t;
    }

    public String getImg_1_w() {
        return img_1_w;
    }

    public void setImg_1_w(String img_1_w) {
        this.img_1_w = img_1_w;
    }

    public String getOpportunity_cost() {
        return opportunity_cost;
    }

    public void setOpportunity_cost(String opportunity_cost) {
        this.opportunity_cost = opportunity_cost;
    }

    public String getOpportunity_gid() {
        return opportunity_gid;
    }

    public void setOpportunity_gid(String opportunity_gid) {
        this.opportunity_gid = opportunity_gid;
    }

    public String getPublish_time() {
        return publish_time;
    }

    public void setPublish_time(String publish_time) {
        this.publish_time = publish_time;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getShow_time() {
        return show_time;
    }

    public void setShow_time(String show_time) {
        this.show_time = show_time;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    @Override
    public String toString() {
        return "AdContentBean{" +
                "audit_target_url=" + audit_target_url +
                ", button_interaction_type='" + button_interaction_type + '\'' +
                ", can_shake='" + can_shake + '\'' +
                ", close_text='" + close_text + '\'' +
                ", create_time='" + create_time + '\'' +
                ", dsp_bid_price='" + dsp_bid_price + '\'' +
                ", dsp_logo='" + dsp_logo + '\'' +
                ", dsp_name='" + dsp_name + '\'' +
                ", dsp_priority='" + dsp_priority + '\'' +
                ", img_1='" + img_1 + '\'' +
                ", img_1_h='" + img_1_h + '\'' +
                ", img_1_t='" + img_1_t + '\'' +
                ", img_1_w='" + img_1_w + '\'' +
                ", opportunity_cost='" + opportunity_cost + '\'' +
                ", opportunity_gid='" + opportunity_gid + '\'' +
                ", publish_time='" + publish_time + '\'' +
                ", scheme='" + scheme + '\'' +
                ", scheme_url_ad='" + scheme_url_ad + '\'' +
                ", market_direct_url='" + market_direct_url + '\'' +
                ", mini_app_id='" + mini_app_id + '\'' +
                ", mini_app_path='" + mini_app_path + '\'' +
                ", ulk='" + ulk + '\'' +
                ", show_time='" + show_time + '\'' +
                ", source='" + source + '\'' +
                ", style='" + style + '\'' +
                ", oneVideoAliyun='" + oneVideoAliyun + '\'' +
                '}';
    }
}
