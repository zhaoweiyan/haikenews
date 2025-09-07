package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.List;

/**
 * Created by 李振强 on 2018/12/11.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class HuatiFreshResponse  extends BaseResponse{
    public List<TopicsBean> getData() {
        return data;
    }

    public void setData(List<TopicsBean> data) {
        this.data = data;
    }

    public List<TopicsBean> data;
}
