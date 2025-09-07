package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.NewsTagBean;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Administrator on 2018/1/18.
 */

public class NewsTagResponse extends BaseResponse implements Serializable {

    private List<NewsTagBean> data;

    public List<NewsTagBean> getData() {
        return data;
    }

    public void setData(List<NewsTagBean> data) {
        this.data = data;
    }
}
