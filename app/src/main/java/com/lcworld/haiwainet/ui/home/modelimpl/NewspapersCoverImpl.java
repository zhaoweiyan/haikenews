package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.NewspapersCoverModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class NewspapersCoverImpl implements NewspapersCoverModel {

    @Override
    public Observable getNewsPaperCover(String date) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getNewsPaperCover(date);
        return observer ;
    }


}
