package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 专题的栏目
 */
public class SpecialNewsResponse extends BaseResponse{


    public List<NewsBean> data;

    public List<NewsBean> getData() {
        return data;
    }

    public void setData(List<NewsBean> data) {
        this.data = data;
    }
}

