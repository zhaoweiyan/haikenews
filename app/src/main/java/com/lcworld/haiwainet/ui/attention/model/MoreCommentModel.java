package com.lcworld.haiwainet.ui.attention.model;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface MoreCommentModel extends MvpModel {

    /**
     * 回复评论
     * */
    Observable commentReplies(CommentRequestBean commentRequestBean);

    /**
     * 获取评论
     * @param baseSwitch
     * @return
     */

    Observable commentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids, String current, String size, String relatedId,String commentId, String relatedType);

}
