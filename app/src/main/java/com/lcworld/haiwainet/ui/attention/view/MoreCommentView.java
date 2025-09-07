package com.lcworld.haiwainet.ui.attention.view;

import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.view.CommentNoticeView;
import com.lcworld.haiwainet.ui.home.view.IconCountView;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 关注详情的的view层
 */

public interface MoreCommentView extends CommentNoticeView {

    void setCommentListData(CommentListBean commentListBean,String commentId);

    void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild, int position);

    void setLikeData(IconCountView icvPraise, LikeRequestBean likeOrCommentBean, BaseResponse baseResponse);

}
