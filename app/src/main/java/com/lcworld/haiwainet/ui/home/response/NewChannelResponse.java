package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.NewChannelData;

import java.io.Serializable;

/**
 * Created by Administrator on 2018/1/18.
 */

public class NewChannelResponse extends BaseResponse implements Serializable{

    private NewChannelData data;


    public NewChannelData getData() {
        return data;
    }

    public void setData(NewChannelData data) {
        this.data = data;
    }

}
