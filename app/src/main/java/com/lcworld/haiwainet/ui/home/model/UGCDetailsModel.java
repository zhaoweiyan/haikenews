package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */
public interface UGCDetailsModel extends MvpModel {

    /**
     * 获取详情
     */
    Observable queryAllType(int pageNum, String mediaType,String mediaId,String pgcId,String contentType, String word, String ids, BaseSwitch baseSwitch);
    Observable queryImageText(int pageNum, String mediaType,String mediaId,String pgcId,String contentType, String word, String ids, BaseSwitch baseSwitch);

    Observable getRelateVideo(int current,String releaseTimeStamp,BaseSwitch baseSwitch);

    /**
     * 回复评论
     * */
    Observable commentReplies(CommentRequestBean requestBean);

    /**
     * 获取评论
     * @param baseSwitch
     * @return
     */

    Observable commentSearch(BaseSwitch baseSwitch,String contentType,String sort,String ids,String current,String size,String relatedId,String commentId,String relatedType);
    /**
     * 点赞
     * @return
     */

    Observable deleteUgc(String id);

    Observable getRecommend(String contentType, String contentCode,  int size);
}
