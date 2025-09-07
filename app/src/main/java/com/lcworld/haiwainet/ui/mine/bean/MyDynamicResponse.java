package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.List;

/**
 *
 * Created by Administrator on 2017/11/14 0014.
 */

public class MyDynamicResponse extends BaseResponse {

    /**
     * status : 200
     * message : success
     * data : [{"allIDCheck":null,"pageNo":null,"concernId":null,"memberId":null,"tomemberId":2,"nickName":"闫","avatar":null,"sex":"男","nowLon":"5274.6854","nowLat":"23.5458","distance":23.2}]
     */

    private List<TopicsBean> data;

    public List<TopicsBean> getData() {
        return data;
    }

    public void setData(List<TopicsBean> data) {
        this.data = data;
    }


}
