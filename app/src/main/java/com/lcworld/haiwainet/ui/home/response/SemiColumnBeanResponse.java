package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.SemiColumnBean;

/**
 * Created by Lenovo on 2017/11/23.
 */

public class SemiColumnBeanResponse extends BaseResponse {

    private SemiColumnBean data;

    public SemiColumnBean getData() {
        return data;
    }

    public void setData(SemiColumnBean data) {
        this.data = data;
    }
}
