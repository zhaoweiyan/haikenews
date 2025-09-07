package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ShowImageModel extends MvpModel {

    Observable atlasDetail(String contentType, String mediaType, String mediaId, String pgcId, String newsId, BaseSwitch baseSwitch);



    Observable commentSearch(BaseSwitch baseSwitch,String contentType,String sort,String ids,String current,String size,String relatedId,String commentId,String relatedType);
    /**
     * 回复评论
     * */
    Observable commentReplies(CommentRequestBean requestBean);
}
