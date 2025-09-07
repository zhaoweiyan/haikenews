package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;
import java.util.List;

public class ContentListResponse extends BaseResponse implements Serializable {
    private int recomLen;
    private List<ContentListBean> data;
    private String viewTitle;
    public int getRecomLen() {
        return recomLen;
    }

    public void setRecomLen(int recomLen) {
        this.recomLen = recomLen;
    }

    public List<ContentListBean> getData() {
        return data;
    }

    public void setData(List<ContentListBean> data) {
        this.data = data;
    }

    public String getViewTitle() {
        return viewTitle;
    }

    public void setViewTitle(String viewTitle) {
        this.viewTitle = viewTitle;
    }
}
