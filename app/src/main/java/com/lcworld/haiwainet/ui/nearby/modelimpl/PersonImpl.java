package com.lcworld.haiwainet.ui.nearby.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.nearby.model.PersonModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */

public class PersonImpl implements PersonModel {

    @Override
    public Observable nearPeoplesNew(String memberId, Double locLon, Double locLat, String topLeftLon, String topLeftLat,
                                     String bottomRightLon, String bottomRightLat, String scale, int days,
                                     int pageNo) {
        Observable observer = RetrofitUtils.getBaseAppInstance().nearPeoplesNew(memberId, locLon,locLat,topLeftLon,topLeftLat, bottomRightLon,
                bottomRightLat, scale, days, pageNo);
        return observer;
    }
}
