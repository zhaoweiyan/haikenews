package com.lcworld.haiwainet.ui.attention.presenter;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.attention.model.MoreCommentModel;
import com.lcworld.haiwainet.ui.attention.view.MoreCommentView;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 关注详情的的评论
 */
public class MoreCommentPresenter extends MvpRxPresenter<MoreCommentModel, MoreCommentView> {
    /**
     * 获取评论
     */
    public void requstCommentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids, String current, String size, String relatedId,String commentId, String relatedType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().commentSearch(baseSwitch, contentType, sort, ids,current, size, relatedId,commentId, relatedType).subscribe(new RxSubscriberCallBack<CommentListBean>(getView()){
            @Override
            public void onFailed(String message) {
                if (getView() != null)
                getView().showToast(message);
            }

            @Override
            public void onSuccess(CommentListBean commentListBean) {
                if (getView() != null)
                getView().setCommentListData(commentListBean,commentId);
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
                if (getView() != null)
                getView().showToast(message);
            }

            @Override
            public void onSuccess(ReplyCommentBean replyCommentBean) {
                if (getView() != null)
                getView().setCommentRepliesData(replyCommentBean, isHasChild, position);
            }

        });
    }
}
