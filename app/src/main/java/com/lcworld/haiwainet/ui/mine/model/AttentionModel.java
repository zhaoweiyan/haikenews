package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface AttentionModel extends MvpModel {

    /**
     * //我的关注
     *
     * @return
     */
    Observable getAttention(String mediaId, String pgcId, String followedMediaType,int pageNo);
    Observable searchFans(String mediaId, String pgcId,int pageNo);
    /**
     * 媒体号搜索
     */
    Observable searchMedia(String searchType,String word, int pageNo) ;


}
