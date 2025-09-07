package com.lcworld.haiwainet.ui.nearby.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.mine.bean.IndexMapBean;

import java.util.List;

/**
 * 作者 lugq
 * 日期 2018/6/7.
 * 描述 附近人解析类
 */

public class IndexMapResponse extends BaseResponse{

    private List<IndexMapBean> data;

    public List<IndexMapBean> getData() {
        return data;
    }

    public void setData(List<IndexMapBean> data) {
        this.data = data;
    }
}
