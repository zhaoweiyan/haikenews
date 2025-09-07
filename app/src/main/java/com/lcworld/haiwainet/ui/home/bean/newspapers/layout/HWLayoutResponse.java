package com.lcworld.haiwainet.ui.home.bean.newspapers.layout;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/10.
 * 描述
 */

public class HWLayoutResponse {

    private String title;
    private List<HWLayoutBean> data;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<HWLayoutBean> getData() {
        return data;
    }

    public void setData(List<HWLayoutBean> data) {
        this.data = data;
    }
}
