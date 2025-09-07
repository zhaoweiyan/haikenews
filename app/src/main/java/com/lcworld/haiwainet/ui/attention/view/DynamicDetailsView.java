package com.lcworld.haiwainet.ui.attention.view;

import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.home.view.CommentNoticeView;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 关注详情的的view层
 */

public interface DynamicDetailsView extends CommentNoticeView {

    /**
     * 获取评论
     */
    void setCommentData(List<CommentBean> lists,int length);

    /**
     * 获取新鲜事详情
     */
    void setDynamicDetailsData(TopicsBean bean);

    void stopRefresh();
}
