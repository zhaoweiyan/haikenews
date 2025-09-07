package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 新闻解析类
 */

public class NewsResponse extends BaseResponse{


    private List<NewsBean> data;

    public List<NewsBean> getData() {
        return data;
    }

    public void setData(List<NewsBean> data) {
        this.data = data;
    }

}
