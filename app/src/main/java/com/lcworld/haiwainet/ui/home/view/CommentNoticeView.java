package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.attention.bean.CommentBean;

import mvp.cn.common.MvpView;

public interface CommentNoticeView extends MvpView {
    /**
     * 评论数量增加或删除 true:增加 false:减少
     */
    void commentAddOrDelete(CommentBean cBean, int position, boolean addOrDelete);
}
