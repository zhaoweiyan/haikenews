package com.lcworld.haiwainet.ui.login.bean;


import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * Created by yangxeu on 18/1/12.
 */

public class VerificationCodeResponse extends BaseResponse {
    private Object data;

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
