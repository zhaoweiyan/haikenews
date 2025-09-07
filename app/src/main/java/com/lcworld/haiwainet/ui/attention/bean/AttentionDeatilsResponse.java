package com.lcworld.haiwainet.ui.attention.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.mine.bean.DynamicBean;

/**
 * 作者 Wang
 * 日期 2017/11/20.
 * 描述 关注详情解析类
 */

public class AttentionDeatilsResponse extends BaseResponse {

    /**
     * status : 200
     * message : success
     * data : [{"siteId":null,"status":null,"createTime":1509621744000,"lastModifyTime":1509621747000,"countryId":1,"countryName":"中国","id":1}]
     */

    private DynamicBean data;

    public DynamicBean getData() {
        return data;
    }

    public void setData(DynamicBean data) {
        this.data = data;
    }

}
