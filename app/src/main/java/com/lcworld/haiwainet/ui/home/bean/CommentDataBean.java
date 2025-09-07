package com.lcworld.haiwainet.ui.home.bean;

import com.google.gson.annotations.SerializedName;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;

import java.util.List;

public class CommentDataBean {
    private int length;
    @SerializedName(value = "comments", alternate = {"comment"})
    private List<CommentBean> comments;

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public List<CommentBean> getComments() {
        return comments;
    }

    public void setComments(List<CommentBean> comments) {
        this.comments = comments;
    }
}
