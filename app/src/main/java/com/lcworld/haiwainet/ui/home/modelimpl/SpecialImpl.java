package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.SpecialModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 专题
 */

public class SpecialImpl implements SpecialModel {

    /**
     * 专题详情
     */
    @Override
    public Observable categoryDetail(String specialId) {
        Observable observable = RetrofitUtils.getBaseAppInstance().categoryDetail(specialId);
        return observable;
    }

    @Override
    public Observable moreNews(String specialCode, int pageNo, int size) {
        Observable observable = RetrofitUtils.getBaseAppInstance().specialMoreNews(specialCode, pageNo, size);
        return observable;
    }
}
