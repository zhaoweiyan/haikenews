package com.lcworld.haiwainet.ui.circle.model;

import androidx.annotation.Nullable;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;

import java.util.List;

import rx.Observable;

/**
 * @author 86156
 */
public class FindCircleImpl implements FindCircleModel {

    @Nullable
    @Override
    public Observable<BaseDataResponse<List<CircleBean>>> getMyCircle(int pageNo, int pageSize) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getMyCircle(pageNo, pageSize);
        return observer;
    }

    @Override
    public Observable getCircle(int pageNo, int pageSize, String parentId) {
        Observable observer = RetrofitUtils.getCircle(pageNo, pageSize, parentId);
        return observer;
    }

    @Override
    public Observable getAllCircle(String searchName, int current) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getAllCircle(searchName, current, 20);
        return observer;
    }

    @Override
    public Observable newsCollection(String contentCode, String contentType, int behaviorValue, String relatedMediaId, String relatedMediaType, String relatedPgcId) {
        Observable observer = RetrofitUtils.getBaseAppInstance().newsCollection(contentCode, contentType, behaviorValue, relatedMediaId, relatedMediaType, relatedPgcId);
        return observer;
    }


}
