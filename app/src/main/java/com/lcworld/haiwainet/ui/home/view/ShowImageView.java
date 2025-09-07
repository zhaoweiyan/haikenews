package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ShowImageView extends MvpView {

    void setData(BaseSearchBean baseSearchBean);

    void showImages(List<BaseSearchBean.ImageListBean> imgList);

    void setCommentListData(CommentListBean commentListBean);

    void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild, int position);

    public void deleteSucc(String newsId);
}
