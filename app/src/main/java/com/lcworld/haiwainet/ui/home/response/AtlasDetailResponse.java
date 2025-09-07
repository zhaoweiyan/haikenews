package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 频道实体类
 */

public class AtlasDetailResponse extends BaseResponse{

    public NewsBean getData() {
        return data;
    }

    public void setData(NewsBean data) {
        this.data = data;
    }

    private NewsBean data;

}
