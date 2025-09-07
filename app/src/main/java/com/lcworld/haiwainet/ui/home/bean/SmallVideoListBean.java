package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.io.Serializable;
import java.util.List;

public class SmallVideoListBean extends BaseResponse implements Serializable {

    private List<BaseSearchBean> data;

    public List<BaseSearchBean> getData() {
        return data;
    }

    public void setData(List<BaseSearchBean> data) {
        this.data = data;
    }
}
