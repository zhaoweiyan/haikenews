package com.lcworld.haiwainet.ui.nearby.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.mine.bean.DynamicBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 附件 的新鲜事解析类
 */

public class TopicsResponse extends BaseResponse{


    private List<DynamicBean> data;

    public List<DynamicBean> getData() {
        return data;
    }

    public void setData(List<DynamicBean> data) {
        this.data = data;
    }

}
