package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.UGCDetailsModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class UGCDetailsImpl implements UGCDetailsModel {

    @Override
    public Observable queryAllType(int pageNum,String mediaType,String mediaId,String pgcId, String contentType, String word, String ids, BaseSwitch baseSwitch) {
        Observable observable = RetrofitUtils.getBaseAppInstance().queryUGCDetails(pageNum, mediaType, mediaId, pgcId, contentType, word, ids, baseSwitch);
        return observable;
    }
    @Override
    public Observable queryImageText(int pageNum,String mediaType,String mediaId,String pgcId, String contentType, String word, String ids, BaseSwitch baseSwitch) {
        Observable observable = RetrofitUtils.getBaseAppInstance().queryImageTextDetails(pageNum, mediaType, mediaId, pgcId, contentType, word, ids, baseSwitch);
        return observable;
    }
    @Override
    public Observable getRelateVideo(int current,String releaseTimeStamp,BaseSwitch baseSwitch) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getRelateVideo(current,releaseTimeStamp,baseSwitch);
        return observable;
    }

    @Override
    public Observable commentReplies(CommentRequestBean requestBean) {
        Observable observable = RetrofitUtils.getBaseAppInstance().commentReplies(requestBean);
        return observable;
    }

    @Override
    public Observable commentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids, String current, String size, String relatedId, String commentId, String relatedType) {
        Observable observable = RetrofitUtils.getBaseAppInstance().commentSearch(baseSwitch, contentType, sort, ids, current, size, relatedId, commentId, relatedType);
        return observable;
    }

    @Override
    public Observable deleteUgc(String id) {
        Observable observable = RetrofitUtils.getBaseAppInstance().deleteUgc(id);
        return observable;
    }

    @Override
    public Observable getRecommend(String contentType, String contentCode, int size) {
        return RetrofitUtils.getBaseAppInstance().getRecommendAtlasOrVideoData(contentType, contentCode,size);
    }
}
