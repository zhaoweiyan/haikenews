package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.model.NewsDetailModel;
import com.lcworld.haiwainet.ui.home.model.NewsDetailsModel;
import com.lcworld.haiwainet.ui.home.view.NewsDetailView;
import com.lcworld.haiwainet.ui.home.view.NewsDetailsView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class NewsDetailPresenter extends MvpRxPresenter<NewsDetailModel, NewsDetailView> {
    /**
     * 新闻详情
     */
    public void recommendVideoList(int current, int size, String contentCode, String contentType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().recommendVideoList(current, size, contentCode, contentType).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                getView().setVideoDetailsFail();
            }

            @Override
            public void onSuccess(BaseSearchResponse response) {
                if (getView() == null) {
                    return;
                }
                List<BaseSearchBean> videoList = response.getData();
                getView().setVideoDetails(videoList);
            }

        });
    }
}
