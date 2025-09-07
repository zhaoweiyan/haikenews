package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/12/13.
 * 描述 搜索历史解析类
 */

public class SearchHotKeyResponse extends BaseResponse {

    private List<SearchWordBean> data;

    public List<SearchWordBean> getData() {
        return data;
    }

    public void setData(List<SearchWordBean> data) {
        this.data = data;
    }
}
