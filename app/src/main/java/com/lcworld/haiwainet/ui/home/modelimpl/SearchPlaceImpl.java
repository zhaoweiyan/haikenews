package com.lcworld.haiwainet.ui.home.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.SearchPlaceModel;

import rx.Observable;

/**
 * Created by gaoj on 2018/2/12.
 */

public class SearchPlaceImpl implements SearchPlaceModel{

    @Override
    public Observable searchHotWordData() {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchHotWordData();
        return observer ;
    }

}
