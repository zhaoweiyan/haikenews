package com.lcworld.haiwainet.ui.attention.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

/**
 * Created by 李振强 on 2019/1/15.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class DynamicdetailsResponse extends BaseResponse {
    public TopicsBean getData() {
        return data;
    }

    public void setData(TopicsBean data) {
        this.data = data;
    }

    public TopicsBean data;
}
