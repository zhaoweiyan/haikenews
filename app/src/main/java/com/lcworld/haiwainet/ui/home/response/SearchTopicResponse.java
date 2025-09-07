package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 搜索新鲜事解析类
 */

public class SearchTopicResponse extends BaseResponse{


    private List<TopicsBean> data;

    public List<TopicsBean> getData() {
        return data;
    }

    public void setData(List<TopicsBean> data) {
        this.data = data;
    }

}
