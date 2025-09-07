package com.lcworld.haiwainet.ui.video.response;

/**
 * 需要什么字段，写什么字段
 */
public class AttentionBean {

    private String mediaId;//": 0,
    private String pgcId;//": null,
    private String attentionType;//    0 未关注 1已关注  2互相关注  3被关注（type是关注取消关注的唯一标识，客户端不用）
    private String name;//
    private String icon;//
    private String signature;//
    private String isIdentification;//  是否认证  (1是，0否)
    private String mediaType;//  ugc pgc
    private String type;

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getPgcId() {
        return pgcId;
    }

    public void setPgcId(String pgcId) {
        this.pgcId = pgcId;
    }

    public String getAttentionType() {
        return attentionType;
    }

    public void setAttentionType(String attentionType) {
        this.attentionType = attentionType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getIsIdentification() {
        return isIdentification;
    }

    public void setIsIdentification(String isIdentification) {
        this.isIdentification = isIdentification;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
