package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.home.model.AtlasCommentModel;
import com.lcworld.haiwainet.ui.home.response.NewsPostResponse;
import com.lcworld.haiwainet.ui.home.view.AtlasCommentView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class AtlasCommentPresenter extends MvpRxPresenter<AtlasCommentModel, AtlasCommentView> {
    /**
     * 获取新闻评论
     */
    public void getNewsPost(String media_id, String content_id, String content_type, int page, int page_size) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }

        getModel().getNewsPost(media_id, content_id, content_type, page, page_size).subscribe(new Subscriber<NewsPostResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
            }

            @Override
            public void onError(Throwable e) {
                LogUtils.d("接口异常" + e);
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onNext(NewsPostResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null) {
                    return;
                }
                if (!mResponse.getCode().equals("0")) {
                    getView().showToast(mResponse.getMsg());
                    return;
                }
                getView().getCommentSucc(mResponse.getData().getComments());
            }
        });
    }
}
