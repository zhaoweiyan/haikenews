package com.lcworld.haiwainet.ui.home.modelimpl;


import android.app.Activity;

import androidx.annotation.Nullable;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.model.RecommendModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.bean.TopCircleCardBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 推荐页
 */

public class RecommendImpl implements RecommendModel {
    @Override
    public Observable<BaseDataResponse<TopCircleCardBean>> getRecommendVideoTop() {
        Observable observer = RetrofitUtils.getBaseAppInstance().getRecommendVideoTop();
        return observer;
    }
    @Override
    public Observable<BaseSearchResponse> getSpecialVideo(int pageNo, int pageSize, String sort) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getSpecialVideo(pageNo,pageSize,sort);
        return observer;
    }

    /**
     * 推荐
     *
     * @return
     */
    @Override
    public Observable recommendVideo(int  current,  String lastTime, int recommendCode, int action) {
        Observable observer = RetrofitUtils.getBaseAppInstance().recommendVideo(  current,   lastTime,recommendCode, action);
        return observer;
    }

    @Override
    public Observable recommendList(Activity acitity, int current, int action, String lastTime, int recommendCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().recommendList(acitity, current, action, lastTime, recommendCode);
        return observer;
    }

    public Observable recommendTop(int recommendCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().recommendTop(recommendCode);
        return observer;
    }

    @Override
    public Observable ad(int advertCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().ad(advertCode);
        return observer;
    }

    @Override
    public Observable adRecommend() {
        Observable observer = RetrofitUtils.getBaseAppInstance().adRecommend();
        return observer;
    }
    @Override
    public Observable getAdVert(int id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getAdVert(id);
        return observer;
    }
    @Override
    public Observable queryOtherNews(int pageNum, String contentType, String channelId, String columnId, String word, String circleId, String sort, String mediaId, String mediaType, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryAllType(pageNum, contentType, channelId, columnId, word, circleId, sort, "", mediaId, mediaType, baseSwitch);
        return observer;
    }

    @Override
    public Observable adPaper(int advertCode,float ratio) {
        Observable observer = RetrofitUtils.getBaseAppInstance().splash(advertCode,ratio);
        return observer;
    }

}
