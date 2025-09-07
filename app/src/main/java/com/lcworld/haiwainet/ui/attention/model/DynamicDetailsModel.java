package com.lcworld.haiwainet.ui.attention.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface DynamicDetailsModel extends MvpModel {

    //获取评论
    Observable getNewsPost(String media_id, String contentId, String content_type, int page, int page_size);

}
