package com.lcworld.haiwainet.ui.attention.modelimpl;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.attention.model.MoreCommentModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class MoreCommentImpl implements MoreCommentModel {

    @Override
    public Observable commentReplies(CommentRequestBean commentRequestBean) {
        Observable observable = RetrofitUtils.getBaseAppInstance().commentReplies(commentRequestBean);
        return observable;
    }

    @Override
    public Observable commentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids, String current, String size, String relatedId,String commentId, String relatedType) {
        Observable observable = RetrofitUtils.getBaseAppInstance().commentSearch(baseSwitch, contentType, sort, ids,current,size,relatedId,commentId,relatedType);
        return observable;
    }

}
