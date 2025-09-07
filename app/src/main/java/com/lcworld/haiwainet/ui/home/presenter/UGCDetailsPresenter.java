package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.model.UGCDetailsModel;
import com.lcworld.haiwainet.ui.home.view.UGCDetailsView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class UGCDetailsPresenter extends MvpRxPresenter<UGCDetailsModel, UGCDetailsView> {

    /**
     * 新闻详情
     */
    public void requstQueryAllType(int pageNum,String mediaType,String mediaId,String pgcId, String contentType, String word, String ids, BaseSwitch baseSwitch) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().queryAllType(pageNum, mediaType,mediaId,pgcId,contentType, word, ids, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if(getView()==null){
                    return;
                }
                getView().setDetailsData(baseSearchResponse);
            }

        });
    }

    /**
     * 获取评论
     */
    public void requstCommentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids,String current, String size, String relatedId,String commentId, String relatedType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().commentSearch(baseSwitch, contentType, sort, ids,current, size, relatedId,commentId, relatedType).subscribe(new RxSubscriberCallBack<CommentListBean>(getView()){
            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().showToast(message);
            }

            @Override
            public void onSuccess(CommentListBean commentListBean) {
                if(getView()==null){
                    return;
                }
                getView().setCommentListData(commentListBean);
            }

        });
    }

    /**
     * 回复评论
     */
    public void requstCommentReplies(CommentRequestBean commentRequestBean, boolean isHasChild, int position) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().commentReplies(commentRequestBean).subscribe(new RxSubscriberCallBack<ReplyCommentBean>(getView()){
            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().showToast(message);
            }

            @Override
            public void onSuccess(ReplyCommentBean replyCommentBean) {
                if(getView()==null){
                    return;
                }
                getView().setCommentRepliesData(replyCommentBean, isHasChild, position);
            }

        });
    }

    public void deleteUgc(String id) {
        getModel().deleteUgc(id).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if(getView()==null){
                    return;
                }
                getView().deleteUgcSucc();
            }
        });
    }
}