package com.lcworld.haiwainet.ui.login.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * 作者 Wang
 * 日期 2017/11/14.
 * 描述 登录返回数据
 */

public class UserResponse extends BaseResponse {

    private UserBean data;

    public UserBean getData() {
        return data;
    }

    public void setData(UserBean data) {
        this.data = data;
    }

}
