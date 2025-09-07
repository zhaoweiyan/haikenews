package com.lcworld.haiwainet.ui.nearby.modelimpl;


import android.content.Context;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.nearby.model.DiscoverModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */

public class DiscoverImpl implements DiscoverModel {

    @Override
    public Observable queryAllType(Context context,int pageNum, String contentType, String columnId, String word, String circleId, String sort, String ids,String templateType, BaseSwitch baseSwitch) {
        Observable observable = RetrofitUtils.getBaseAppInstance().queryAllDiscoverType(context,pageNum,contentType,"",columnId,word,circleId,sort,ids,templateType,baseSwitch);
        return observable;
    }


    @Override
    public Observable ad(int advertCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().ad(advertCode);
        return observer;
    }
    @Override
    public Observable getAdVert(int id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getAdVert(id);
        return observer;
    }



}
