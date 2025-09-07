package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 新闻搜索解析类
 */

public class SearchNewsResponse extends BaseResponse{


    private List<BaseSearchBean> data;

    public List<BaseSearchBean> getData() {
        return data;
    }

    public void setData(List<BaseSearchBean> data) {
        this.data = data;
    }

}
