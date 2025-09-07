package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.NewspapersDetailsModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class NewspapersDetailsImpl implements NewspapersDetailsModel {

    @Override
    public Observable getdetail(String timestamp,String articleid) {
        Observable observer = RetrofitUtils.getNewspapersInstance().getdetail(timestamp,articleid);
        return observer ;
    }

    @Override
    public Observable getHwdetail(String timestamp,String articleid) {
        Observable observer = RetrofitUtils.getNewspapersInstance().getHwdetail(timestamp, articleid);
        return observer ;
    }

}
