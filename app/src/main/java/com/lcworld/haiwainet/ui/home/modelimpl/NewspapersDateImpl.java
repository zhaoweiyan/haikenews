package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.NewspapersDateModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class NewspapersDateImpl implements NewspapersDateModel {

    @Override
    public Observable getDate(Boolean isHw) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getDate( isHw);
        return observer ;
    }

    @Override
    public Observable getNewsPaper(String currentDate, Boolean isHw, String show_width, String show_height) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getNewsPaper(currentDate,  isHw ,  show_width,  show_height);
        return observer ;
    }

}
