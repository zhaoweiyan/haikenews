package com.lcworld.haiwainet.ui.home.modelimpl;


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

public class ConsulImpl implements ConsulModel {


    @Override
    public Observable consulChannel(String channelCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().consulChannel(channelCode);
        return observer ;
    }
    @Override
    public Observable securityReminder(String contentType, String columnId, String sort, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().securityReminder(contentType,columnId,sort,baseSwitch);
        return observer ;
    }
    @Override
    public Observable queryAllType(Context context,int pageNum, String contentType, String columnId, String word, String circleId, String sort, String ids,String templateType, BaseSwitch baseSwitch) {
        Observable observable = RetrofitUtils.getBaseAppInstance().queryAllDiscoverType(context,pageNum,contentType,"",columnId,word,circleId,sort,ids,templateType,baseSwitch);
        return observable;
    }

    @Override
    public Observable queryOtherNews(int pageNum, String contentType, String channelId, String columnId, String word, String circleId, String sort, String mediaId, String mediaType, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryAllType(pageNum, contentType, channelId,columnId, word, circleId, sort, "", mediaId, mediaType,baseSwitch);
        return observer;
    }

}
