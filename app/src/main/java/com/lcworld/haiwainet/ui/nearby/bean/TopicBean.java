package com.lcworld.haiwainet.ui.nearby.bean;

/**
 * Created by 李振强 on 2018/12/15.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：专题
 */
public class TopicBean {
    public String id;
    public String img;
    public String title;
    public void setId(String id){
        this.id = id;
    }
    public void setImg(String img){
        this.img = img;
    }
    public void setTitle(String title){
        this.title = title;
    }


    public String getId(){
       return this.id;
    }
    public String getImg(){
        return this.img;
    }

    public String getTitle(){
        return this.title;
    }
}
