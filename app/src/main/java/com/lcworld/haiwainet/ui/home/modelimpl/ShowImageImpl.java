package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.ShowImageModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 图集新闻详情
 */

public class ShowImageImpl implements ShowImageModel {

    /**
     * 图集新闻详情
     */
    @Override
    public Observable atlasDetail(String contentType, String mediaType, String mediaId, String pgcId, String newsId, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryDetail(contentType,  mediaType,  mediaId,  pgcId, newsId, baseSwitch);
        return observer;
    }


    @Override
    public Observable commentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids, String current, String size, String relatedId, String commentId, String relatedType) {
        Observable observable = RetrofitUtils.getBaseAppInstance().commentSearch(baseSwitch, contentType, sort, ids,current,size,relatedId,commentId,relatedType);
        return observable;
    }

    @Override
    public Observable commentReplies(CommentRequestBean requestBean) {
        Observable observable = RetrofitUtils.getBaseAppInstance().commentReplies(requestBean);
        return observable;
    }
}
