package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class MyTracksResponse extends BaseResponse {

    private List<SignBean> data;

    public List<SignBean> getData() {
        return data;
    }

    public void setData(List<SignBean> data) {
        this.data = data;
    }

}
