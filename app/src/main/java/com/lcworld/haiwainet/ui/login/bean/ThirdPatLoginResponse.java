package com.lcworld.haiwainet.ui.login.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * Created by yangxeu on 18/1/12.
 */

public class ThirdPatLoginResponse  extends BaseResponse{

    boolean goRegister;

    private UserBean data;

    public UserBean getData() {
        return data;
    }

    public void setData(UserBean data) {
        this.data = data;
    }

    public boolean isGoRegister() {
        return goRegister;
    }

    public void setGoRegister(boolean goRegister) {
        this.goRegister = goRegister;
    }
}
