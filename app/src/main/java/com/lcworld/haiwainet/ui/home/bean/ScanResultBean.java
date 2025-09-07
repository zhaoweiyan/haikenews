package com.lcworld.haiwainet.ui.home.bean;

public class ScanResultBean {

    /**
     * pgcId : 137439
     * mediaId : 137560
     * qrCode : fd629510-5d2c-4295-8b4b-aa91915d1aa7
     */

    private String pgcId;
    private String qrCode;
    private String qrType;
    private String mediaName;

    public String getPgcId() {
        return pgcId;
    }

    public void setPgcId(String pgcId) {
        this.pgcId = pgcId;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    public String getQrType() {
        return qrType;
    }

    public void setQrType(String qrType) {
        this.qrType = qrType;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }
}
