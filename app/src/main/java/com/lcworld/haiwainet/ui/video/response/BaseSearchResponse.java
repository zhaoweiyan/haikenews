package com.lcworld.haiwainet.ui.video.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class BaseSearchResponse extends BaseResponse {

    private List<BaseSearchBean> data;

    public List<BaseSearchBean> getData() {
        return data;
    }

    public void setData(List<BaseSearchBean> data) {
        this.data = data;
    }
}
