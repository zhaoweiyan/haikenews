package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.mine.bean.MyMsgResponse;

import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface MessageView extends MvpView {

    /**
     * 我的消息
     */
    void getMsgSucc(MyMsgResponse myMsgResponse);
    void readMsgSucc(MyMsgResponse myMsgResponse);
    void deleteMsgSucc(MyMsgResponse myMsgResponse);
    void deleteAllMsgSucc(MyMsgResponse myMsgResponse);

    /**
     * 新闻评论的评论成功
     */
    void newsCommentSucc();

    /**
     * 评论成功
     */
    void commentSucc();

    /**
     * 新闻评论的点赞成功
     */
    void newsCommentLikeSucc();

    /**
     * 新鲜事评论的点赞成功
     */
    void postSucc(int position);

    /**
     * 新鲜事评论的取消点赞成功
     */
    void cancelLikeSucc(int position);

    void stopRefresh();


}
