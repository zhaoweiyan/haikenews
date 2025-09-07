package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.BehaviorBean;

public class BehaviorCommentResponse extends BaseResponse {
    private BehaviorBean data;

    public BehaviorBean getData() {
        return data;
    }

    public void setData(BehaviorBean data) {
        this.data = data;
    }
}
