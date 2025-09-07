package com.lcworld.haiwainet.ui.video.bean;

import java.io.Serializable;

public class CategoryBean implements Serializable {

    private String id;
    private String name;//视频上传用这个，张威
    private String title;//展示用这个，付轩

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "CategoryListBean{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
