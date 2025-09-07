package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.attention.bean.CommentBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ReportCommentView extends MvpView {


    public void setData(List<CommentBean> list);

    /**
     * 评论成功回调
     */
    public void commentSucc();

    /**
     * 点赞成回调
     */
    public void liketSucc();

    /**
     * 取消点赞成回调
     */
    public void cancelSucc();

    public void stopRefresh();

    void updateFollowImg(boolean isFollow);

    void getCollectionFlag(int isCollection);

    void upPostSucc(int position);
    void deleteUpPostSucc(int position);
}
