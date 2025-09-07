package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

public class MessageAllCountBean extends BaseResponse {

    /**
     * code : 200
     * message : OK
     * data : 43
     */

    private int data;

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }
}
