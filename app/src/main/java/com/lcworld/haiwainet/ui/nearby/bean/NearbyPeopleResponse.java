package com.lcworld.haiwainet.ui.nearby.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.mine.bean.NearbyPeopleBean;

import java.util.List;

/**
 * 作者 lugq
 * 日期 2018/6/7.
 * 描述 附近人解析类
 */

public class NearbyPeopleResponse extends BaseResponse{

    private List<NearbyPeopleBean> data;

    public List<NearbyPeopleBean> getData() {
        return data;
    }

    public void setData(List<NearbyPeopleBean> data) {
        this.data = data;
    }
}
