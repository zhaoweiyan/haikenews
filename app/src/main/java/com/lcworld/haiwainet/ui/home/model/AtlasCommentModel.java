package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface AtlasCommentModel extends MvpModel {

    /**
     * 获取新闻评论
     * */
    Observable getNewsPost(String media_id, String uid,String contentType, int page, int page_size);
}
