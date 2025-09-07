package com.lcworld.haiwainet.ui.nearby.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 附件 的新鲜事解析类
 */

public class TopicsResponseNew extends BaseResponse {
    public List<TopicsBean> data;

    public List<TopicsBean> getData() {
        return data;
    }

    public void setData(List<TopicsBean> data) {
        this.data = data;
    }
}
