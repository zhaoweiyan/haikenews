package com.lcworld.haiwainet.ui.home.bean;

public class Tag {
    private String data_id;
    private String data_type;
    private String data_mediaId;
    private String data_mediaType;

    public String getData_id() {
        return data_id;
    }

    public void setData_id(String data_id) {
        this.data_id = data_id;
    }

    public String getData_type() {
        return data_type;
    }

    public void setData_type(String data_type) {
        this.data_type = data_type;
    }

    public String getData_mediaId() {
        return data_mediaId;
    }

    public void setData_mediaId(String data_mediaId) {
        this.data_mediaId = data_mediaId;
    }

    public String getData_mediaType() {
        return data_mediaType;
    }

    public void setData_mediaType(String data_mediaType) {
        this.data_mediaType = data_mediaType;
    }

    @Override
    public String toString() {
        return "Tag{" +
                "data_id='" + data_id + '\'' +
                ", data_type='" + data_type + '\'' +
                ", data_mediaId='" + data_mediaId + '\'' +
                ", data_mediaType='" + data_mediaType + '\'' +
                '}';
    }
}