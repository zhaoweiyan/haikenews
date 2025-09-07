package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.NewspapersDirectoryModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */


public class NewspapersDirectoryImpl implements NewspapersDirectoryModel {
    @Override
    public Observable getDirectorylist(String currentDate,String show_width,String show_height) {
        Observable observer = RetrofitUtils.getNewspapersInstance().getDirectorylist(currentDate, show_width,show_height);
        return observer ;
    }

    @Override
    public Observable getHWDirectorylist(String currentDate,String show_width,String show_height) {
        Observable observer = RetrofitUtils.getNewspapersInstance().getHWDirectorylist(currentDate, show_width,show_height);
        return observer ;
    }

}
