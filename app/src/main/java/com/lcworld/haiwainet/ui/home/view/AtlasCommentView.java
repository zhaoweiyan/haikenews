package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface AtlasCommentView extends MvpView {

    public void setData(NewsBean bean);

    public void getCommentSucc(List<CommentBean> list);


    /**
     * 评论成功
     */
    public void commentSucc();

    /**
     * 跟帖点赞成功
     */
    public void postSucc(int position);

    /**
     * 取消点赞成功
     */
    public void cancelLikeSucc(int position);

    public void stopRefresh();
}
