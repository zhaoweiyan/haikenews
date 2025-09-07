package com.lcworld.haiwainet.ui.nearby.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 附近人解析类
 */

public class PersonResponse extends BaseResponse{

    private List<SearchHaikeHaoBean> data;

    public List<SearchHaikeHaoBean> getData() {
        return data;
    }

    public void setData(List<SearchHaikeHaoBean> data) {
        this.data = data;
    }

}
