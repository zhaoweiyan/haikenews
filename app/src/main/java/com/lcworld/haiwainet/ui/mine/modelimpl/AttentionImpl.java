package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.AttentionModel;

import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class AttentionImpl implements AttentionModel {
    @Override
    public Observable getAttention(String mediaId, String pgcId, String followedMediaType,int pageNo) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getAttention( mediaId,  pgcId,  followedMediaType,pageNo);
        return observable;
    }
    @Override
    public Observable searchFans(String mediaId, String pgcId, int pageNo) {
        Observable observable = RetrofitUtils.getBaseAppInstance().searchFans( mediaId,  pgcId,  pageNo);
        return observable;
    }

    @Override
    public Observable searchMedia(String searchType, String word, int pageNo) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMedia(searchType, word, pageNo);
        return observer;
    }
}
