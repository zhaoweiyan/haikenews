package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.ChildSpecialVoCBean;

import java.io.Serializable;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 专题详情
 */

public class SpecialDetailResponse extends BaseResponse implements Serializable{
    private ChildSpecialVoCBean data;

    public ChildSpecialVoCBean getData() {
        return data;
    }

    public void setData(ChildSpecialVoCBean data) {
        this.data = data;
    }
}
