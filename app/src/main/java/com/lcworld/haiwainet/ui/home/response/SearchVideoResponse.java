package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.NewsInfoBean;

import java.util.List;

/**
 * Created by 李振强 on 2018/11/28.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class SearchVideoResponse extends BaseResponse {
    public List<NewsInfoBean> getData() {
        return data;
    }
    public void setData(List<NewsInfoBean> data) {
        this.data = data;
    }
    public List<NewsInfoBean> data;
}
