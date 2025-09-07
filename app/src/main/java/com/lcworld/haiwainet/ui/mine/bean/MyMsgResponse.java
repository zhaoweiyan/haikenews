package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class MyMsgResponse extends BaseResponse {

    private List<MessageCountBean> data;

    public List<MessageCountBean> getData() {
        return data;
    }

    public void setData(List<MessageCountBean> data) {
        this.data = data;
    }
}
