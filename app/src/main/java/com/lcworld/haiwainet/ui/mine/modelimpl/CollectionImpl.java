package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.CollectionModel;

import rx.Observable;

/**
 * 我的收藏
 */

public class CollectionImpl implements CollectionModel {

    /**
     * 我的收藏
     */
    @Override
    public Observable collection(int pageNo) {
        Observable observer = RetrofitUtils.getBaseAppInstance().myCollection(pageNo);
        return observer;
    }


    @Override
    public Observable deleteCollections(String ids) {
        return RetrofitUtils.getBaseAppInstance().deleteCollections(ids);
    }

}
