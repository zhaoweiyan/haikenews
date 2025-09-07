package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;

import java.util.List;

/**
 * Created by zhao
 * 作用：
 */
public class SearchHaikeHaoResponse extends BaseResponse {
    public List<SearchHaikeHaoBean> getData() {
        return data;
    }

    public void setData(List<SearchHaikeHaoBean> data) {
        this.data = data;
    }

    public List<SearchHaikeHaoBean> data;
}
