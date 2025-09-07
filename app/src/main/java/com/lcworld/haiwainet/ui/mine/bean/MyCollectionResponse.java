package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.NewsInfoBean;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class MyCollectionResponse extends BaseResponse implements Serializable {
    public List<NewsInfoBean> getData() {
        return data;
    }

    public void setData(List<NewsInfoBean> data) {
        this.data = data;
    }

    public List<NewsInfoBean> data;
}
