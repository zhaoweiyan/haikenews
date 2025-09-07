package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.NewsDetailBean;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 频道列表解析类
 */

public class NewsDetailsResponse extends BaseResponse{


    private NewsDetailBean data;

    public NewsDetailBean getData() {
        return data;
    }

    public void setData(NewsDetailBean data) {
        this.data = data;
    }

}
